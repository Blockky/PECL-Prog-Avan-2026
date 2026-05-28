package controller;

/**
 * @author Álvaro
 * @author Pablo
 */
public class IniciarEventos extends Thread {
    private final Gestor gestor;
    
    public IniciarEventos(Gestor gestor) {
        this.gestor = gestor;
    }   

    // Devolver un entero aleatorio dentro de un rango
    public int rand(int min, int max) {
        return (int)(Math.random()*(max - min + 1) + min);
    }
    
    @Override
    public void run() {
        while (true) {
            try {
                gestor.bloquearPorPausa();
                sleep(rand(30000,60000));
                gestor.bloquearPorPausa();
                int eventoActual = rand(0,3);
                
                switch (eventoActual) {
                    case 0 -> gestor.apagon();
                    case 1 -> gestor.tormenta();
                    case 2 -> gestor.eleven();
                    case 3 -> gestor.redMental();
                }
            } catch (InterruptedException e) {
                System.err.println("Hilo IniciarEventos interrumpido");
            }
        }
    }
}
