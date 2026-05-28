package view;

import controller.GestorRemoto;

import java.rmi.*;
import java.util.*;
import javax.swing.*;

/**
 * @author Álvaro
 * @author Pablo
 */
public class ModuloRemoto extends javax.swing.JFrame {
    
    // Interfaz remota compartida
    GestorRemoto gestor;
    
    // Constructor
    public ModuloRemoto() {
        initComponents();
        this.setResizable(false);
        this.setLocationRelativeTo(null);
        this.setTitle("STRANGER THINGS - MODULO REMOTO");  
        
        conectar();
        iniciarActualizacion();
    }
    
    // Conectar el modulo (cliente) con el gestor instanciado (servidor)
    public void conectar() {
        try {
            gestor = (GestorRemoto) Naming.lookup("//localhost/GestorRemoto");
        } catch (Exception e) {
            System.err.println("Error al conectarse con el servidor:" + e.getMessage());
        }
    }

    private void actualizarDatos() {
        if (gestor == null) return; 
        SwingUtilities.invokeLater(() -> {
            try {
                // Actualizar datos sobre Hawkins
                int totalHawkins = gestor.getNinosHawkins();
                jNinosHawkins.setText(String.valueOf(totalHawkins));

                // Actualizar datos sobre el UpsideDown
                Map<String, Integer> upside = gestor.getNinosUpsideDown();
                Map<String, Integer> demos = gestor.getDemogorgonsZona();
                jNinosBosque.setText(String.valueOf(upside.get("BOSQUE")));
                jNinosLab.setText(String.valueOf(upside.get("LABORATORIO")));
                jNinosCentro.setText(String.valueOf(upside.get("CENTRO COMERCIAL")));
                jNinosAlcan.setText(String.valueOf(upside.get("ALCANTARILLADO")));
                jColmena.setText(String.valueOf(upside.get("COLMENA")));
                jDemosBosque.setText(String.valueOf(demos.get("BOSQUE")));
                jDemosLab.setText(String.valueOf(demos.get("LABORATORIO")));
                jDemosCentro.setText(String.valueOf(demos.get("CENTRO COMERCIAL")));
                jDemosAlcan.setText(String.valueOf(demos.get("ALCANTARILLADO")));

                // Actualizar portales
                Map<String, Integer> ida = gestor.getNinosPortalesIda();
                Map<String, Integer> vuelta = gestor.getNinosPortalesVuelta();
                jNinosPortal1.setText(String.valueOf(ida.get("BOSQUE") + vuelta.get("BOSQUE")));
                jNinosPortal2.setText(String.valueOf(ida.get("LABORATORIO") + vuelta.get("LABORATORIO")));
                jNinosPortal3.setText(String.valueOf(ida.get("CENTRO COMERCIAL") + vuelta.get("CENTRO COMERCIAL")));
                jNinosPortal4.setText(String.valueOf(ida.get("ALCANTARILLADO") + vuelta.get("ALCANTARILLADO")));

                // Actualizar ranking de capturas por demogorgon
                List<String> ranking = gestor.getRankingDemogorgons();
                jRanking.setListData(ranking.toArray(new String[0]));

                // Actualizar información sobre el evento actual
                jEventoActual.setText(gestor.getEventoActual());
                long tiempo = gestor.getTiempoRestanteEvento();
                if (tiempo == 0) jTiempoRestante.setText("");
                else jTiempoRestante.setText(tiempo / 1000 + " s");   

            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
    
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new ModuloRemoto().setVisible(true));
    }
    
    private void iniciarActualizacion() {
        // Actualizar los datos mostrados cada segundo
        new Thread(() -> {
            while (true) {
                try {
                    actualizarDatos();
                    Thread.sleep(1000);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }).start();
    }
    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel8 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jNinosHawkins = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jNinosPortal4 = new javax.swing.JTextField();
        jNinosPortal1 = new javax.swing.JTextField();
        jNinosPortal2 = new javax.swing.JTextField();
        jNinosPortal3 = new javax.swing.JTextField();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        jNinosAlcan = new javax.swing.JTextField();
        jLabel26 = new javax.swing.JLabel();
        jNinosBosque = new javax.swing.JTextField();
        jLabel27 = new javax.swing.JLabel();
        jNinosLab = new javax.swing.JTextField();
        jNinosCentro = new javax.swing.JTextField();
        jLabel29 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jEventoActual = new javax.swing.JTextField();
        jTiempoRestante = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jColmena = new javax.swing.JTextField();
        jLabel28 = new javax.swing.JLabel();
        jDemosBosque = new javax.swing.JTextField();
        jDemosLab = new javax.swing.JTextField();
        jDemosCentro = new javax.swing.JTextField();
        jDemosAlcan = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        jRanking = new javax.swing.JList<>();
        jLabel1 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel8.setText("PORTAL 2");
        getContentPane().add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 290, 80, -1));

        jLabel19.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel19.setForeground(new java.awt.Color(255, 255, 255));
        jLabel19.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel19.setText("ESTADO DEL UPSIDE DOWN");
        jLabel19.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        getContentPane().add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 20, 450, -1));

        jLabel20.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel20.setForeground(new java.awt.Color(255, 255, 255));
        jLabel20.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel20.setText("ESTADO PORTALES");
        jLabel20.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        getContentPane().add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 190, 180, -1));

        jNinosHawkins.setEditable(false);
        jNinosHawkins.setBackground(new java.awt.Color(0, 51, 51));
        jNinosHawkins.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        jNinosHawkins.setForeground(new java.awt.Color(255, 255, 255));
        jNinosHawkins.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        getContentPane().add(jNinosHawkins, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 110, 120, 50));

        jLabel11.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(255, 255, 255));
        jLabel11.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel11.setText("HAWKINS");
        getContentPane().add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 80, 180, -1));

        jLabel12.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(255, 255, 255));
        jLabel12.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel12.setText("niños");
        getContentPane().add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 390, 50, -1));

        jLabel13.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(255, 255, 255));
        jLabel13.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel13.setText("PORTAL 4");
        getContentPane().add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 390, 80, -1));

        jLabel14.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(255, 255, 255));
        jLabel14.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel14.setText("PORTAL 3");
        getContentPane().add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 340, 80, -1));

        jNinosPortal4.setEditable(false);
        jNinosPortal4.setBackground(new java.awt.Color(0, 51, 51));
        jNinosPortal4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jNinosPortal4.setForeground(new java.awt.Color(255, 255, 255));
        jNinosPortal4.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        getContentPane().add(jNinosPortal4, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 390, 50, -1));

        jNinosPortal1.setEditable(false);
        jNinosPortal1.setBackground(new java.awt.Color(0, 51, 51));
        jNinosPortal1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jNinosPortal1.setForeground(new java.awt.Color(255, 255, 255));
        jNinosPortal1.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        getContentPane().add(jNinosPortal1, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 240, 50, -1));

        jNinosPortal2.setEditable(false);
        jNinosPortal2.setBackground(new java.awt.Color(0, 51, 51));
        jNinosPortal2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jNinosPortal2.setForeground(new java.awt.Color(255, 255, 255));
        jNinosPortal2.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        getContentPane().add(jNinosPortal2, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 290, 50, -1));

        jNinosPortal3.setEditable(false);
        jNinosPortal3.setBackground(new java.awt.Color(0, 51, 51));
        jNinosPortal3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jNinosPortal3.setForeground(new java.awt.Color(255, 255, 255));
        jNinosPortal3.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        getContentPane().add(jNinosPortal3, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 340, 50, -1));

        jLabel15.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(255, 255, 255));
        jLabel15.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel15.setText("TOTAL NIÑOS EN");
        getContentPane().add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 60, 180, -1));

        jLabel16.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel16.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel16.setText("TOTAL NIÑOS EN");
        getContentPane().add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 60, 180, -1));

        jLabel17.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel17.setForeground(new java.awt.Color(255, 255, 255));
        jLabel17.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel17.setText("PORTAL 1");
        getContentPane().add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 240, 80, -1));

        jLabel18.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel18.setForeground(new java.awt.Color(255, 255, 255));
        jLabel18.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel18.setText("niños");
        getContentPane().add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 240, 50, -1));

        jLabel21.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel21.setForeground(new java.awt.Color(255, 255, 255));
        jLabel21.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel21.setText("niños");
        getContentPane().add(jLabel21, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 290, 50, -1));

        jLabel22.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel22.setForeground(new java.awt.Color(255, 255, 255));
        jLabel22.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel22.setText("niños");
        getContentPane().add(jLabel22, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 340, 50, -1));

        jLabel23.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel23.setForeground(new java.awt.Color(255, 255, 255));
        jLabel23.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel23.setText("ESTADO HAWKINS");
        jLabel23.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        getContentPane().add(jLabel23, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 180, -1));

        jLabel25.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel25.setForeground(new java.awt.Color(255, 255, 255));
        jLabel25.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel25.setText("BOSQUE");
        getContentPane().add(jLabel25, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 110, 150, -1));

        jNinosAlcan.setEditable(false);
        jNinosAlcan.setBackground(new java.awt.Color(0, 51, 51));
        jNinosAlcan.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jNinosAlcan.setForeground(new java.awt.Color(255, 255, 255));
        jNinosAlcan.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        getContentPane().add(jNinosAlcan, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 230, 50, -1));

        jLabel26.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel26.setForeground(new java.awt.Color(255, 255, 255));
        jLabel26.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel26.setText("LABORATORIO");
        getContentPane().add(jLabel26, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 150, 150, -1));

        jNinosBosque.setEditable(false);
        jNinosBosque.setBackground(new java.awt.Color(0, 51, 51));
        jNinosBosque.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jNinosBosque.setForeground(new java.awt.Color(255, 255, 255));
        jNinosBosque.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        getContentPane().add(jNinosBosque, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 110, 50, -1));

        jLabel27.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel27.setForeground(new java.awt.Color(255, 255, 255));
        jLabel27.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel27.setText("CENTRO COMERCIAL");
        getContentPane().add(jLabel27, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 190, 150, -1));

        jNinosLab.setEditable(false);
        jNinosLab.setBackground(new java.awt.Color(0, 51, 51));
        jNinosLab.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jNinosLab.setForeground(new java.awt.Color(255, 255, 255));
        jNinosLab.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        getContentPane().add(jNinosLab, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 150, 50, -1));

        jNinosCentro.setEditable(false);
        jNinosCentro.setBackground(new java.awt.Color(0, 51, 51));
        jNinosCentro.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jNinosCentro.setForeground(new java.awt.Color(255, 255, 255));
        jNinosCentro.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        getContentPane().add(jNinosCentro, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 190, 50, -1));

        jLabel29.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel29.setForeground(new java.awt.Color(255, 255, 255));
        jLabel29.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel29.setText("ALCANTARILLADO");
        getContentPane().add(jLabel29, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 230, 150, -1));

        jPanel1.setBackground(new java.awt.Color(0, 80, 80));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jButton1.setBackground(new java.awt.Color(0, 0, 102));
        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("DETENER/REANUDAR PROGRAMA PRINCIPAL");
        jButton1.addActionListener(this::jButton1ActionPerformed);
        jPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 380, 318, 40));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("ACTIVO");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 260, 130, 30));

        jEventoActual.setEditable(false);
        jEventoActual.setBackground(new java.awt.Color(0, 51, 51));
        jEventoActual.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jEventoActual.setForeground(new java.awt.Color(255, 255, 255));
        jEventoActual.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jPanel1.add(jEventoActual, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 290, 110, 50));

        jTiempoRestante.setEditable(false);
        jTiempoRestante.setBackground(new java.awt.Color(0, 51, 51));
        jTiempoRestante.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jTiempoRestante.setForeground(new java.awt.Color(255, 255, 255));
        jTiempoRestante.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jPanel1.add(jTiempoRestante, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 370, 110, 50));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setText("EVENTO GLOBAL");
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 240, 130, 40));

        jLabel24.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel24.setForeground(new java.awt.Color(255, 255, 255));
        jLabel24.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel24.setText("Tiempo restante");
        jPanel1.add(jLabel24, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 350, 110, -1));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 3, 12)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel5.setText("DEMOGORGONS");
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 70, 100, 20));

        jLabel9.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel9.setText("NIÑOS");
        jPanel1.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 70, 50, -1));

        jColmena.setEditable(false);
        jColmena.setBackground(new java.awt.Color(0, 51, 51));
        jColmena.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jColmena.setForeground(new java.awt.Color(255, 255, 255));
        jColmena.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jPanel1.add(jColmena, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 310, 60, 40));

        jLabel28.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel28.setForeground(new java.awt.Color(255, 255, 255));
        jLabel28.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel28.setText("COLMENA (CAPTURADOS)");
        jPanel1.add(jLabel28, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 320, 190, -1));

        jDemosBosque.setEditable(false);
        jDemosBosque.setBackground(new java.awt.Color(0, 51, 51));
        jDemosBosque.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jDemosBosque.setForeground(new java.awt.Color(255, 255, 255));
        jDemosBosque.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jPanel1.add(jDemosBosque, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 110, 80, -1));

        jDemosLab.setEditable(false);
        jDemosLab.setBackground(new java.awt.Color(0, 51, 51));
        jDemosLab.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jDemosLab.setForeground(new java.awt.Color(255, 255, 255));
        jDemosLab.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jPanel1.add(jDemosLab, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 150, 80, -1));

        jDemosCentro.setEditable(false);
        jDemosCentro.setBackground(new java.awt.Color(0, 51, 51));
        jDemosCentro.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jDemosCentro.setForeground(new java.awt.Color(255, 255, 255));
        jDemosCentro.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jPanel1.add(jDemosCentro, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 190, 80, -1));

        jDemosAlcan.setEditable(false);
        jDemosAlcan.setBackground(new java.awt.Color(0, 51, 51));
        jDemosAlcan.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jDemosAlcan.setForeground(new java.awt.Color(255, 255, 255));
        jDemosAlcan.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jPanel1.add(jDemosAlcan, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 230, 80, -1));

        jRanking.setBackground(new java.awt.Color(0, 51, 51));
        jRanking.setForeground(new java.awt.Color(255, 255, 255));
        jScrollPane1.setViewportView(jRanking);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 140, 100, 70));

        jLabel1.setBackground(new java.awt.Color(255, 255, 255));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("(CAPTURAS)");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 110, 130, 30));

        jLabel4.setBackground(new java.awt.Color(255, 255, 255));
        jLabel4.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setText("DEMOGORGONS");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 90, 130, 30));

        jLabel2.setBackground(new java.awt.Color(255, 255, 255));
        jLabel2.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("RANKING");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 70, 130, 40));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 720, 450));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        try {
            if (gestor.estaPausado()) {
                gestor.reanudar();
            } else {
                gestor.pausar();
            }
        } catch (RemoteException e) {
            System.err.println("Error al intentar detener la ejecución" + e);
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JTextField jColmena;
    private javax.swing.JTextField jDemosAlcan;
    private javax.swing.JTextField jDemosBosque;
    private javax.swing.JTextField jDemosCentro;
    private javax.swing.JTextField jDemosLab;
    private javax.swing.JTextField jEventoActual;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JTextField jNinosAlcan;
    private javax.swing.JTextField jNinosBosque;
    private javax.swing.JTextField jNinosCentro;
    private javax.swing.JTextField jNinosHawkins;
    private javax.swing.JTextField jNinosLab;
    private javax.swing.JTextField jNinosPortal1;
    private javax.swing.JTextField jNinosPortal2;
    private javax.swing.JTextField jNinosPortal3;
    private javax.swing.JTextField jNinosPortal4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JList<String> jRanking;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField jTiempoRestante;
    // End of variables declaration//GEN-END:variables
}
