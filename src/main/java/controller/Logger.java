package controller;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * @author Pablo
 * @author Álvaro
 */
public class Logger {

    private final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private PrintWriter writer = null;

    public Logger(String fichero) {
        try {
            this.writer = new PrintWriter(new FileWriter(fichero));
        } catch (IOException e) {
            System.err.println("Error al iniciar el logger: " + e);
        }
        escribir("============== INICIO DE LA SIMULACIÓN ==============");
    }

    // Escribe una línea en el fichero de log, indicando la fecha y hora
    public synchronized void escribir(String mensaje) {
        if (writer == null) return;
        String fechaHora = LocalDateTime.now().format(FORMATO);
        writer.println("[" + fechaHora + "] " + mensaje);
        writer.flush();
    }
}