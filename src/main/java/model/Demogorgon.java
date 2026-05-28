package model;

import controller.Gestor;

/**
 * @author Álvaro
 * @author Pablo
 */
public class Demogorgon extends Thread {
    
    private String id;
    private Gestor gestor;
    private String zonaActual;
    private int capturas = 0;
    
    public Demogorgon(int i, Gestor g) {
        this.id = String.format("D%04d", i);
        this.gestor = g;
    }
    
    public String getDemoId() { return id; }
    
    public void incCapturas() { capturas++; }

    public int getCapturas() { return capturas; }
    
    // Devolver un entero aleatorio dentro de un rango
    public int rand(int min, int max) {
        return (int)(Math.random()*(max - min + 1) + min);
    }

    @Override
    public void run() {
        
        // Aparacer en una zona aleatoria del Upside Down
        String[] zonas = {"BOSQUE", "LABORATORIO", "CENTRO COMERCIAL", "ALCANTARILLADO"};
        zonaActual = zonas[rand(0,3)];
        try { sleep(2000); } catch (InterruptedException e) {}
        gestor.moverDemogorgon(this, null, zonaActual);

        while (true) {
            try {
                gestor.paralizar();
                gestor.bloquearPorPausa();
                // Comprobar si hay niños en la zona actual, e intetar atacarlos
                if (!gestor.getNinosEnZona(zonaActual).isEmpty() ||
                        !gestor.getNinosEsperandoVuelta(zonaActual).isEmpty()) {
                    gestor.atacar(zonaActual, this);
                } else {
                    //Si no hay niños en la zona, esperar durante 4-5 segundos
                    int tiempoEspera = rand(4000,5000);
                    if(gestor.hayTormenta()) tiempoEspera /= 2;
                    if(!gestor.hayRed()) sleep(tiempoEspera);
                }
                
                // Mientras haya apagón, no moverse pero seguir atacando
                while(gestor.hayApagon()) {
                    gestor.bloquearPorPausa();
                    if (!gestor.getNinosEnZona(zonaActual).isEmpty() ||
                            !gestor.getNinosEsperandoVuelta(zonaActual).isEmpty())
                        gestor.atacar(zonaActual, this);
                }
                
                gestor.paralizar();
                gestor.bloquearPorPausa();
                
                // Mover demogorgon a la siguiente zona
                String siguiente;
                if (gestor.hayRed()) {
                    siguiente = gestor.grupoMayorZona();
                } else {
                    siguiente = zonas[rand(0,3)];
                }
                if (!siguiente.equals(zonaActual)){
                    gestor.moverDemogorgon(this, zonaActual, siguiente);
                    zonaActual = siguiente;
                }
                
            } catch (InterruptedException e) {
                System.err.println("Hilo " + id + " interrumpido: " + e);
            }
        }
    }
}
