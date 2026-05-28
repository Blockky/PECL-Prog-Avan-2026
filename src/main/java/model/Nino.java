package model;

import controller.Gestor;

import java.util.concurrent.atomic.AtomicBoolean;

/**
 * @author Pablo
 * @author Álvaro
 */
public class Nino extends Thread{

    private String id;
    private AtomicBoolean capturado = new AtomicBoolean(false);
    private Portal[] portales;
    private Gestor gestor;
    
    public Nino(int i, Gestor g, Portal[] p) {
        this.id = String.format("N%04d", i);
        this.gestor = g;
        this.portales = p;
    }
    
    public String getNinoId() { return id; }
    
    public void setCapturado(boolean estado) { this.capturado.set(estado); }
    
    public boolean esCapturado() { return this.capturado.get(); }
    
    // Devolver un entero aleatorio dentro de un rango
    public int rand(int min, int max) {
        return (int)(Math.random()*(max - min + 1) + min);
    }
    
    // Bloquear el hilo del niño si fue capturado
    public void bloquearPorCaptura() throws InterruptedException {
        if (!capturado.get()) return;
        synchronized (this) {
            while (capturado.get()) wait();
        }
        gestor.meterNino(this, "CALLE PRINCIPAL");
        sleep(rand(3000, 5000));
    }
    
    @Override
    public void run() {
        gestor.meterNino(this, "CALLE PRINCIPAL");
        
        try { sleep(1000); } 
        catch (InterruptedException e) { System.err.println(e.getMessage()); }
        
        while (true) {
            try {
                gestor.bloquearPorPausa();
                
                // Ir al sotano Byers
                gestor.moverNino(this, "CALLE PRINCIPAL", "SOTANO BYERS");
                sleep(rand(1000,2000));
                
                // Elegir un portal y cruzar hacia la zona insegura
                Portal portal = portales[rand(0,3)];
                gestor.bloquearPorPausa();
                gestor.sacarNino(this, "SOTANO BYERS");
                portal.cruzarIda(this);
                gestor.escribirLog("El niño " + id + " cruza al " + portal.getNombre());
                
                // Recolectar una unidad de sangre en la zona insegura
                gestor.meterNino(this, portal.getNombre());
                boolean capturadoRecolectando = gestor.recolectarSangre(this);
                if (capturadoRecolectando) {
                    bloquearPorCaptura();
                    continue;
                }
                gestor.bloquearPorPausa();
                
                // Intentar regresar a Hawkins
                boolean cruzaConExito = portal.cruzarVuelta(this);
                if (!cruzaConExito) {
                    bloquearPorCaptura();
                    continue;
                }
                gestor.bloquearPorPausa();
                gestor.escribirLog("El niño " + id + " regresa a Hawkins desde " + portal.getNombre());
                
                // Depositar sangre en radio WSQK
                gestor.meterNino(this, "RADIO WSQK");
                gestor.almacenarSangre();
                gestor.escribirLog("El niño " + id + " deposita sangre en Radio WSQK");
                sleep(rand(2000,4000));
                gestor.bloquearPorPausa();
                
                // Deambular por la calle principal
                gestor.moverNino(this, "RADIO WSQK", "CALLE PRINCIPAL");
                sleep(rand(3000,5000));
                
            } catch (InterruptedException e) {
                System.err.println("Hilo " + id + " interrumpido: " + e);
            }
        }
    }
}
