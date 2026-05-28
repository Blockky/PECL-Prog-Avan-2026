package controller;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.Map;
import java.util.List;

/**
 * @author Pablo
 * @author Álvaro
 */
public interface GestorRemoto extends Remote {

    int getNinosHawkins() throws RemoteException;

    Map<String, Integer> getNinosUpsideDown() throws RemoteException;

    Map<String, Integer> getNinosPortalesIda() throws RemoteException;

    Map<String, Integer> getNinosPortalesVuelta() throws RemoteException;

    Map<String, Integer> getDemogorgonsZona() throws RemoteException;

    List<String> getRankingDemogorgons() throws RemoteException;

    String getEventoActual() throws RemoteException;

    long getTiempoRestanteEvento() throws RemoteException;
    
    void pausar() throws RemoteException;

    void reanudar() throws RemoteException;

    boolean estaPausado() throws RemoteException;
}