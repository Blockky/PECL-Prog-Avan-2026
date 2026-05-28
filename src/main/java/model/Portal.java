package model;

import controller.Gestor;

import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * @author Pablo
 * @author Álvaro
 */
public class Portal {

    private String nombre; // Zona insegura a la que lleva el portal
    private int capacidad; // Tamaño del grupo necesario para empezar a cruzar
    private CyclicBarrier barreraGrupo;
    private Gestor gestor;
    
    private Semaphore enUso = new Semaphore(1, true);
    private Semaphore turnoIda = new Semaphore(1, true); 
    private Semaphore turnoVuelta = new Semaphore(1, true);
    
    private AtomicInteger ninosEsperandoVuelta = new AtomicInteger(0);


    public Portal(String nombre, int capacidad, Gestor gestor) {
        this.nombre = nombre;
        this.capacidad = capacidad;
        this.barreraGrupo = new CyclicBarrier(capacidad);
        this.gestor = gestor;
    }
    
    public String getNombre() { return nombre; }
    
    // Agrupar a los niños y hacerlos cruzar hacia la zona insegura
    public void cruzarIda(Nino nino){
        gestor.ponerNinoEsperandoIda(nino, nombre);
        try { barreraGrupo.await(); }  // Esperar a que el grupo esté completo
        catch (Exception e) {
            System.err.println("Error en la barrera del portal " + nombre + ": " + e);
        }
        try {
            turnoIda.acquire();

            // Dar prioridad a los niños que quieren regresar
            synchronized (this) {
                while (ninosEsperandoVuelta.get() != 0) {
                    wait();
                }
            }
            
            enUso.acquire();
            gestor.esperarFinApagon();
            gestor.bloquearPorPausa();
            
            gestor.sacarNinoEsperandoIda(nino, nombre);
            gestor.cruzarPortal(nombre, nino.getNinoId(), " >>>");
            
            enUso.release();
            turnoIda.release();
            
        } catch (InterruptedException e) {
            System.err.println("Error en cruzarIda del portal " + nombre + ": " + e);
        }
    }
    
    // Intentar que el niño regrese desde la zona insegura. Retorna true si cruzó con éxito
    public boolean cruzarVuelta(Nino nino) {
        gestor.sacarNino(nino, nombre);
        ninosEsperandoVuelta.getAndIncrement(); // Indicar que un niño quiere regresar
        gestor.ponerNinoEsperandoVuelta(nino, nombre);
        boolean cruzaConExito = false;
        
        try {
            turnoVuelta.acquire();
            enUso.acquire();
            gestor.esperarFinApagon();
            gestor.bloquearPorPausa();
            
            gestor.sacarNinoEsperandoVuelta(nino, nombre);
            if (!nino.esCapturado()) { // Cruzar si no fue capturado durante la espera
                gestor.cruzarPortal(nombre, "<<< ", nino.getNinoId());
                cruzaConExito = true;
            }
            
            enUso.release();
            turnoVuelta.release();
            
            synchronized (this) {
                if (ninosEsperandoVuelta.decrementAndGet() == 0) {
                    notifyAll(); // Avisar a los que esperaban para cruzar en ida
                }
            }
        } catch (InterruptedException e) {
            System.out.println("Error en cruzarVuelta del portal " + nombre + ": " + e);
        }
        return cruzaConExito;
    }
}
