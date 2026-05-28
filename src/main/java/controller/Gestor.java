package controller;

import model.Nino;
import model.Demogorgon;
import view.VentanaPrincipal;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;

/**
 * @author Pablo
 * @author Álvaro
 */
public class Gestor extends UnicastRemoteObject implements GestorRemoto {

    private VentanaPrincipal ventana;
    private final String LOG_FICHERO = "hawkins.txt";
    
    private final ControlZonas zonas = new ControlZonas();
    private final Logger logger = new Logger(LOG_FICHERO);

    // ─── Estado de la colmena y demogorgons ───────────────────────────────────────────

    private final List<Nino> colmena = new CopyOnWriteArrayList<>();
    private final List<Demogorgon> demogorgons = new CopyOnWriteArrayList<>();

    // ─── Contadores ─────────────────────────────────────────────────────────────────────────

    private final AtomicInteger sangreAlmacenada = new AtomicInteger(0);
    private final AtomicInteger totalCapturas = new AtomicInteger(0);
    private final AtomicInteger ninosEnColmena = new AtomicInteger(0);
    private int contadorDemogorgons = 1;

    // ─── Indicadores de eventos globales ──────────────────────────────────────────────

    private final AtomicBoolean apagonActivo = new AtomicBoolean(false);
    private final AtomicBoolean tormentaActiva = new AtomicBoolean(false);
    private final AtomicBoolean elevenActiva = new AtomicBoolean(false);
    private final AtomicBoolean redActiva = new AtomicBoolean(false);
    private final AtomicBoolean pausado = new AtomicBoolean(false);

    private String eventoActual = "";
    private long finEvento = 0;

    
    // ─── Constructor ───────────────────────────────────────────────────────────────────────

    public Gestor() throws RemoteException {
        super();
    }
    
    // Asocia la vista con el controlador
    public void conectarVentana(VentanaPrincipal ventana) {
        this.ventana = ventana;
        zonas.conectarVentana(ventana);
    }
    
    // Devuelve un entero aleatorio dentro de un rango
    public int rand(int min, int max) {
        return (int) (Math.random() * (max - min + 1) + min);
    }

    // Escribir en el fichero de log
    public void escribirLog(String mensaje) { logger.escribir(mensaje); }
    
    
    // ─── Gestión del control de zonas ──────────────────────────────────────────────────

    public void moverNino(Nino n, String origen, String destino) { zonas.moverNino(n, origen, destino); }
    public void sacarNino(Nino n, String zona) { zonas.sacarNino(n, zona); }
    public void meterNino(Nino n, String zona) { zonas.meterNino(n, zona); }
    public void ponerNinoEsperandoIda(Nino n, String zona) { zonas.ponerNinoEsperandoIda(n, zona); }
    public void sacarNinoEsperandoIda(Nino n, String zona) { zonas.sacarNinoEsperandoIda(n, zona); }
    public void ponerNinoEsperandoVuelta(Nino n, String zona) { zonas.ponerNinoEsperandoVuelta(n, zona); }
    public void sacarNinoEsperandoVuelta(Nino n, String zona) { zonas.sacarNinoEsperandoVuelta(n, zona); }
    public void moverDemogorgon(Demogorgon d, String o, String t) { zonas.moverDemogorgon(d, o, t); }

    public List<Nino> getNinosEnZona(String zona) { return zonas.getNinosEnZona(zona); }
    public List<Nino> getNinosEsperandoIda(String zona) { return zonas.getNinosEsperandoIda(zona); }
    public List<Nino> getNinosEsperandoVuelta(String zona) { return zonas.getNinosEsperandoVuelta(zona); }
    public List<Demogorgon> getDemogorgonsEnZona(String zona) { return zonas.getDemogorgonsEnZona(zona); }
    public String grupoMayorZona() { return zonas.grupoMayorZona(); }
    public int getNinosEnColmena() { return ninosEnColmena.get(); }


    // ─── Simulación de las acciones ─────────────────────────────────────────────────────
    
    // Simular y mostrar al niño que usa un portal
    public void cruzarPortal(String zona, String prefijo, String sufijo) {
        try {
            ventana.actualizarPortal(prefijo + sufijo, zona);
            Thread.sleep(1000);
            ventana.actualizarPortal("", zona);
        } catch (InterruptedException e) {
            System.err.println("Error cruzando el portal " + zona + ": " + e);
        }
    }

    // Simular la recolección de sangre
    public boolean recolectarSangre(Nino nino) {
        try {
            int duracion = rand(3000, 5000);
            if (tormentaActiva.get()) duracion *= 2;
            Thread.sleep(duracion);
        } catch (InterruptedException e) {
            System.err.println("Error al recolectar sangre: " + nino.getNinoId() + e);
        }
        return nino.esCapturado();
    }

    /* Simular que un demogorgon ataque e intente capturar a un niño
       Retorna true si el demogorgon realiza un ataque con éxito */
    public boolean atacar(String zona, Demogorgon demogorgon) throws InterruptedException {
        List<Nino> posibles = new ArrayList<>();
        posibles.addAll(zonas.getNinosEnZona(zona));
        posibles.addAll(zonas.getNinosEsperandoVuelta(zona));

        if (posibles.isEmpty()) return false;

        Thread.sleep(rand(500, 1500));
        Nino objetivo = posibles.get(rand(0, posibles.size() - 1));

        escribirLog("El demogorgon " + demogorgon.getDemoId() + " ataca al niño " 
            + objetivo.getNinoId());
        
        if (objetivo.esCapturado() || Math.random() < 2.0 / 3.0) return false;

        paralizar(); // Bloquear si Eleven está activa
        bloquearPorPausa();
        
        // Comprobar si se captura con éxito al niño de la zona insegura
        boolean eliminado = false;
        if (zonas.getNinosEnZona(zona).remove(objetivo)) {
            eliminado = true;
            if (ventana != null) ventana.actualizarZonasNinos();
        } else if (zonas.getNinosEsperandoVuelta(zona).remove(objetivo)) {
            eliminado = true;
            if (ventana != null) ventana.actualizarNinosEsperando();
        }

        if (!eliminado) return false;

        // Llevar al niño a la colmena
        colmena.add(objetivo);
        objetivo.setCapturado(true);
        Thread.sleep(rand(500, 1000));
        demogorgon.incCapturas();
        incNinosEnColmena();
        escribirLog("El niño " + objetivo.getNinoId() + " ha sido capturado por "
                + demogorgon.getDemoId() + " (capturas: " + demogorgon.getCapturas() + ")");

        if (totalCapturas.get() % 8 == 0) {
            Demogorgon nuevo = new Demogorgon(contadorDemogorgons++, this);
            registrarDemogorgon(nuevo);
            nuevo.start();
            escribirLog("Vecna genera un nuevo demogorgon: " + nuevo.getDemoId()
                    + " (total capturas: " + totalCapturas.get() + ")");
        }
        return true;
    }

    // Registra un nuevo demogorgon en el listado global
    public void registrarDemogorgon(Demogorgon d) { demogorgons.add(d); }
    
    // Incrementa el contador de la colmena y actualiza la vista
    public void incNinosEnColmena() {
        totalCapturas.incrementAndGet();
        if (ventana != null) ventana.actualizarColmena(ninosEnColmena.incrementAndGet());
    }

    // Incrementa la sangre almacenada y actualiza la vista
    public void almacenarSangre() {
        if (ventana != null) ventana.actualizarSangre(sangreAlmacenada.incrementAndGet());
    }

    
    // ─── Eventos globales ─────────────────────────────────────────────────────────────────

    // Bloquear el uso de portales y no mover a los demogorgons
    public void apagon() throws InterruptedException {
        finEvento = System.currentTimeMillis() + rand(5000, 10000);
        apagonActivo.set(true);
        eventoActual = "APAGÓN";
        escribirLog("EVENTO GLOBAL: Apagón del Laboratorio iniciado");

        Thread.sleep(finEvento - System.currentTimeMillis());

        apagonActivo.set(false);
        eventoActual = "";
        escribirLog("EVENTO GLOBAL: Apagón finalizado");
        synchronized (this) { notifyAll(); }
    }

    // Bloquea a los niños que quieren usar un portal hasta que el apagón termine
    public synchronized void esperarFinApagon() throws InterruptedException {
        while (apagonActivo.get()) wait();
    }

    public boolean hayApagon() { return apagonActivo.get(); }

    // Duplica el tiempo de recolección y reduce el tiempo de espera de los demogorgons
    public void tormenta() throws InterruptedException {
        finEvento = System.currentTimeMillis() + rand(5000, 10000);
        tormentaActiva.set(true);
        eventoActual = "TORMENTA";
        escribirLog("EVENTO GLOBAL: Tormenta del Upside Down iniciada");

        Thread.sleep(finEvento - System.currentTimeMillis());

        tormentaActiva.set(false);
        eventoActual = "";
        escribirLog("EVENTO GLOBAL: Tormenta finalizada");
    }

    public boolean hayTormenta() { return tormentaActiva.get(); }

    // Libera tantos niños como unidades de sangre haya y paraliza a los demogorgons
    public void eleven() throws InterruptedException {
        finEvento = System.currentTimeMillis() + rand(5000, 10000);
        elevenActiva.set(true);
        eventoActual = "ELEVEN";
        escribirLog("EVENTO GLOBAL: Intervención de Eleven iniciada");

        int ninosALiberar = sangreAlmacenada.get();
        int liberados = 0;
        for (Nino nino : colmena) {
            if (liberados >= ninosALiberar) break;
            nino.setCapturado(false);
            synchronized (nino) { nino.notify(); }
            colmena.remove(nino);
            if (ventana != null) {
                ventana.actualizarColmena(ninosEnColmena.decrementAndGet());
                ventana.actualizarSangre(sangreAlmacenada.decrementAndGet());
            }
            liberados++;
            escribirLog("El niño " + nino.getNinoId() + " es liberado por Eleven");
        }

        Thread.sleep(finEvento - System.currentTimeMillis());

        elevenActiva.set(false);
        eventoActual = "";
        escribirLog("EVENTO GLOBAL: Eleven descansa");
        synchronized (this) { notifyAll(); }
    }

    // Bloquea a los demogorgons mientras Eleven esté activa
    public synchronized void paralizar() {
        try {
            while (elevenActiva.get()) wait();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Error al paralizar un demogorgon.");
        }
    }

    // Dirige a los demogorgons a la zona con más niños
    public void redMental() throws InterruptedException {
        finEvento = System.currentTimeMillis() + rand(5000, 10000);
        redActiva.set(true);
        eventoActual = "RED MENTAL";
        escribirLog("EVENTO GLOBAL: Red Mental activada");

        Thread.sleep(finEvento - System.currentTimeMillis());

        redActiva.set(false);
        eventoActual = "";
        escribirLog("EVENTO GLOBAL: Red Mental desactivada");
    }

    public boolean hayRed() { return redActiva.get(); }

    
    // ─── Métodos de la interfaz remota ─────────────────────────────────────────────────

    @Override
    public int getNinosHawkins() { return zonas.getTotalNinosHawkins(); }
    
    @Override
    public Map<String, Integer> getNinosPortalesIda() { return zonas.getNinosPortalesIda(); }
    
    @Override
    public Map<String, Integer> getNinosPortalesVuelta(){ return zonas.getNinosPortalesVuelta(); }
    
    @Override
    public Map<String, Integer> getDemogorgonsZona() { return zonas.getDemogorgonsZona(); }

    @Override
    public Map<String, Integer> getNinosUpsideDown() {
        Map<String, Integer> obj = zonas.getNinosUpsideDown();
        obj.put("COLMENA", colmena.size());
        return obj;
    }

    @Override
    public List<String> getRankingDemogorgons() {
        List<Demogorgon> copia = new ArrayList<>(demogorgons);
        copia.sort((a, b) -> Integer.compare(b.getCapturas(), a.getCapturas()));
        List<String> ranking = new ArrayList<>();
        for (int i = 0; i < Math.min(3, copia.size()); i++) {
            Demogorgon d = copia.get(i);
            ranking.add(d.getDemoId() + " (" + d.getCapturas() + ")");
        }
        return ranking;
    }

    @Override
    public String getEventoActual() { return eventoActual; }
    
    @Override
    public long getTiempoRestanteEvento() { 
        return Math.max(0, finEvento - System.currentTimeMillis());
    }
    
    @Override
    public synchronized void pausar() {
        pausado.set(true);
        escribirLog("SIMULACIÓN PAUSADA");
    }

    @Override
    public synchronized void reanudar() {
        pausado.set(false);
        escribirLog("SIMULACIÓN REANUDADA");
        notifyAll();
    }

    @Override
    public boolean estaPausado() { return pausado.get(); }
    
    // Bloquea a todos los hilos
    public synchronized void bloquearPorPausa() {
        try {
            while (pausado.get()) wait();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Hilo interrumpido durante la pausa.");
        }
    }
}