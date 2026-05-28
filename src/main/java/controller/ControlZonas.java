package controller;

import model.Nino;
import model.Demogorgon;
import view.VentanaPrincipal;

import java.util.*;
import java.util.concurrent.*;
import model.Demogorgon;
import model.Nino;

/**
 * @author Pablo
 * @author Álvaro
 */
public class ControlZonas {

    // Zonas de ambos mundos
    private final String[] ZONAS_HAWKINS = {"CALLE PRINCIPAL", "SOTANO BYERS", "RADIO WSQK"};
    private final String[] ZONAS_UPSIDE_DOWN = {"BOSQUE", "LABORATORIO", "CENTRO COMERCIAL", "ALCANTARILLADO"};

    // ─── Mapas que registran quien está en cada zona ───────────────────────────────

    // Niños presentes en cada zona, ya sea segura o insegura
    private final Map<String, CopyOnWriteArrayList<Nino>> zonasNinos = new ConcurrentHashMap<>();
    
    // Demogorgons presentes en cada zona del Upside Down
    private final Map<String, CopyOnWriteArrayList<Demogorgon>> zonasDemogorgons = new ConcurrentHashMap<>();
    
    // Niños esperando que se forme un grupo para cruzar al Upside Down
    private final Map<String, CopyOnWriteArrayList<Nino>> ninosEsperandoIda = new ConcurrentHashMap<>();
    
    // Niños esperando su turno para volver a Hawkins
    private final Map<String, CopyOnWriteArrayList<Nino>> ninosEsperandoVuelta = new ConcurrentHashMap<>();

    
    // ─── Constructor ──────────────────────────────────────────────────────────────────────

    public ControlZonas() {
        for (String zona : ZONAS_HAWKINS) {
            zonasNinos.put(zona, new CopyOnWriteArrayList<>());
        }
        for (String zona : ZONAS_UPSIDE_DOWN) {
            zonasNinos.put(zona, new CopyOnWriteArrayList<>());
            zonasDemogorgons.put(zona, new CopyOnWriteArrayList<>());
            ninosEsperandoIda.put(zona, new CopyOnWriteArrayList<>());
            ninosEsperandoVuelta.put(zona, new CopyOnWriteArrayList<>());
        }
    }

    // ─── Vista ───────────────────────────────────────────────────────────────────────────

    private VentanaPrincipal ventana;
    
    public void conectarVentana(VentanaPrincipal ventana) {
        this.ventana = ventana;
    }

    private void refrescarNinos() {
        if (ventana != null) ventana.actualizarZonasNinos();
    }

    private void refrescarEspera() {
        if (ventana != null) ventana.actualizarNinosEsperando();
    }

    private void refrescarDemogorgons() {
        if (ventana != null) ventana.actualizarZonasDemogorgons();
    }

    // ─── Gestión de niños ────────────────────────────────────────────────────────────────

    public void moverNino(Nino nino, String origen, String destino) {
        sacarNino(nino, origen);
        meterNino(nino, destino);
    }

    public void sacarNino(Nino nino, String zona) {
        if (zona != null) {
            zonasNinos.get(zona).remove(nino);
            refrescarNinos();
        }
    }

    public void meterNino(Nino nino, String zona) {
        zonasNinos.get(zona).add(nino);
        refrescarNinos();
    }

    public void ponerNinoEsperandoIda(Nino nino, String zona) {
        ninosEsperandoIda.get(zona).add(nino);
        refrescarEspera();
    }

    public void sacarNinoEsperandoIda(Nino nino, String zona) {
        ninosEsperandoIda.get(zona).remove(nino);
        refrescarEspera();
    }

    public void ponerNinoEsperandoVuelta(Nino nino, String zona) {
        ninosEsperandoVuelta.get(zona).add(nino);
        refrescarEspera();
    }

    public void sacarNinoEsperandoVuelta(Nino nino, String zona) {
        ninosEsperandoVuelta.get(zona).remove(nino);
        refrescarEspera();
    }

    // ─── Gestión de demogorgons ────────────────────────────────────────────────────

    public void moverDemogorgon(Demogorgon d, String origen, String destino) {
        if (origen != null) zonasDemogorgons.get(origen).remove(d);
        zonasDemogorgons.get(destino).add(d);
        refrescarDemogorgons();
    }

    // ─── Consultas ─────────────────────────────────────────────────────────────────────────

    public List<Nino> getNinosEnZona(String zona) { return zonasNinos.get(zona); }
    public List<Nino> getNinosEsperandoIda(String zona) { return ninosEsperandoIda.get(zona); }
    public List<Nino> getNinosEsperandoVuelta(String zona) { return ninosEsperandoVuelta.get(zona); }
    public List<Demogorgon> getDemogorgonsEnZona(String zona) { return zonasDemogorgons.get(zona); }

    public int getTotalNinosHawkins() {
        int total = 0;
        for (String zona : ZONAS_HAWKINS) total += zonasNinos.get(zona).size();
        return total;
    }

    public Map<String, Integer> getNinosUpsideDown() {
        Map<String, Integer> res = new HashMap<>();
        for (String zona : ZONAS_UPSIDE_DOWN) res.put(zona, zonasNinos.get(zona).size());
        return res;
    }

    public Map<String, Integer> getNinosPortalesIda() {
        Map<String, Integer> res = new HashMap<>();
        for (String zona : ZONAS_UPSIDE_DOWN) res.put(zona, ninosEsperandoIda.get(zona).size());
        return res;
    }

    public Map<String, Integer> getNinosPortalesVuelta() {
        Map<String, Integer> res = new HashMap<>();
        for (String zona : ZONAS_UPSIDE_DOWN) res.put(zona, ninosEsperandoVuelta.get(zona).size());
        return res;
    }

    public Map<String, Integer> getDemogorgonsZona() {
        Map<String, Integer> res = new HashMap<>();
        for (String zona : ZONAS_UPSIDE_DOWN) res.put(zona, zonasDemogorgons.get(zona).size());
        return res;
    }

    public String grupoMayorZona() {
        String objetivo = ZONAS_UPSIDE_DOWN[0];
        int max = -1;
        for (String zona : ZONAS_UPSIDE_DOWN) {
            int n = zonasNinos.get(zona).size();
            if (n > max) { max = n; objetivo = zona; }
        }
        return objetivo;
    }
}
