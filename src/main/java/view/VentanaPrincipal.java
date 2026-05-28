package view;
 
import model.Nino;
import model.Portal;
import model.Demogorgon;
import controller.Gestor;
import controller.IniciarEventos;

import java.rmi.*;
import java.rmi.registry.*;
import java.util.*;
import javax.swing.*;
 
/**
 * @author Pablo
 * @author Álvaro
 */
public class VentanaPrincipal extends javax.swing.JFrame {
 
    private final Gestor gestor;
    private final Portal[] portales;
 
    private final Map<String, JList<String>> listasNinos = new HashMap<>();
    private final Map<String, JList<String>> listasDemogorgons = new HashMap<>();
    private final Map<String, JList<String>> listasEsperaIda = new HashMap<>();
    private final Map<String, JList<String>> listasEsperaVuelta = new HashMap<>();
    private final Map<String, JTextField> camposPortales = new HashMap<>();
 
    // ─── Constructor ─────────────────────────────────────────────────────────────
 
    public VentanaPrincipal(Gestor gestor, Portal[] portales) {
        this.gestor   = gestor;
        this.portales = portales;
 
        initComponents();
        vincularListas();
 
        gestor.conectarVentana(this);
        setResizable(false);
        setLocationRelativeTo(null);
        setTitle("STRANGER THINGS");
    }
 
    // ─── Vincular cada elemento de la interfaz con las zonas ─────────────────────
 
    private void vincularListas() {
        listasNinos.put("CALLE PRINCIPAL", jListCalle);
        listasNinos.put("SOTANO BYERS", jListSotano);
        listasNinos.put("RADIO WSQK", jListRadio);
        listasNinos.put("BOSQUE", jListBosque);
        listasNinos.put("LABORATORIO", jListLab);
        listasNinos.put("CENTRO COMERCIAL", jListCentro);
        listasNinos.put("ALCANTARILLADO", jListAlcan);
 
        listasDemogorgons.put("BOSQUE", jListDemoBosque);
        listasDemogorgons.put("LABORATORIO", jListDemoLab);
        listasDemogorgons.put("CENTRO COMERCIAL", jListDemoCentro);
        listasDemogorgons.put("ALCANTARILLADO", jListDemoAlcan);
 
        listasEsperaIda.put("BOSQUE", jIdaBosque);
        listasEsperaIda.put("LABORATORIO", jIdaLab);
        listasEsperaIda.put("CENTRO COMERCIAL", jIdaCentro);
        listasEsperaIda.put("ALCANTARILLADO", jIdaAlcan);
 
        listasEsperaVuelta.put("BOSQUE", jVueltaBosque);
        listasEsperaVuelta.put("LABORATORIO", jVueltaLab);
        listasEsperaVuelta.put("CENTRO COMERCIAL", jVueltaCentro);
        listasEsperaVuelta.put("ALCANTARILLADO", jVueltaAlcan);
        
        camposPortales.put("BOSQUE", jPortalBosque);
        camposPortales.put("LABORATORIO", jPortalLab);
        camposPortales.put("CENTRO COMERCIAL", jPortalCentro);
        camposPortales.put("ALCANTARILLADO", jPortalAlcan);
    }
 
    // ─── Actualizar los elementos de la vista ────────────────────────────────────────
 
    public void actualizarZonasNinos() {
        SwingUtilities.invokeLater(() ->
            listasNinos.forEach((zona, lista) -> {
                List<String> datos = new ArrayList<>();
                gestor.getNinosEnZona(zona).forEach(n -> datos.add(n.getNinoId()));
                lista.setListData(datos.toArray(new String[0]));
            })
        );
    }
 
    public void actualizarNinosEsperando() {
        SwingUtilities.invokeLater(() -> {
            listasEsperaIda.forEach((zona, lista) -> {
                List<String> ida = new ArrayList<>();
                gestor.getNinosEsperandoIda(zona).forEach(n -> ida.add(n.getNinoId()));
                lista.setListData(ida.toArray(new String[0]));
            });

            listasEsperaVuelta.forEach((zona, lista) -> {
                List<String> vuelta = new ArrayList<>();
                gestor.getNinosEsperandoVuelta(zona).forEach(n -> vuelta.add(n.getNinoId()));
                lista.setListData(vuelta.toArray(new String[0]));
            });
        });
    }
 
    public void actualizarZonasDemogorgons() {
        SwingUtilities.invokeLater(() ->
            listasDemogorgons.forEach((zona, lista) -> {
               List<String> datos = new ArrayList<>();
               gestor.getDemogorgonsEnZona(zona).forEach(d -> datos.add(d.getDemoId()));
               lista.setListData(datos.toArray(new String[0]));
            })
        );
    }
 
    public void actualizarPortal(String texto, String zona) {
        SwingUtilities.invokeLater(() -> {
            JTextField campo = camposPortales.get(zona);
            if (campo != null) campo.setText(texto);
        });
    }
 
    public void actualizarSangre(int cuenta) {
        SwingUtilities.invokeLater(() -> 
                jTextSangre.setText(String.valueOf(cuenta)));
    }

    public void actualizarColmena(int cuenta) {
        SwingUtilities.invokeLater(() -> 
                jTextColmena.setText(String.valueOf(cuenta)));
    }
    
    
    public static void main(String[] args) {
        try {
            Gestor gestor = new Gestor();
 
            Portal[] portales = {
                new Portal("BOSQUE", 2, gestor),
                new Portal("LABORATORIO", 3, gestor),
                new Portal("CENTRO COMERCIAL", 4, gestor),
                new Portal("ALCANTARILLADO", 2, gestor)
            };
            
            Registry registry = LocateRegistry.createRegistry(1099);
            Naming.rebind("//localhost/GestorRemoto", gestor);
            
            java.awt.EventQueue.invokeLater(() -> new VentanaPrincipal(gestor, portales).setVisible(true));        
            
            Demogorgon alpha = new model.Demogorgon(0, gestor);
            gestor.registrarDemogorgon(alpha);
            alpha.start();
            
            new IniciarEventos(gestor).start();
 
            for (int i = 1; i <= 1500; i++) {
                new Nino(i, gestor, portales).start();
                try {
                    int delay = (int)(Math.random() * 1500) + 500;
                    Thread.sleep(delay);
                    gestor.bloquearPorPausa();
                } catch (InterruptedException e) {}
            }

        } catch (Exception e) {
            System.err.println("Error al iniciar la simulación: " + e.getMessage());
        }
    }
    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollBar1 = new javax.swing.JScrollBar();
        jScrollPane7 = new javax.swing.JScrollPane();
        jList1 = new javax.swing.JList<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        jListCalle = new javax.swing.JList<>();
        jLabelCalle = new javax.swing.JLabel();
        jLabelSotano = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jListSotano = new javax.swing.JList<>();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jScrollPane14 = new javax.swing.JScrollPane();
        jListDemoBosque = new javax.swing.JList<>();
        jScrollPane4 = new javax.swing.JScrollPane();
        jListBosque = new javax.swing.JList<>();
        jScrollPane20 = new javax.swing.JScrollPane();
        jVueltaBosque = new javax.swing.JList<>();
        jPortalBosque = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane18 = new javax.swing.JScrollPane();
        jVueltaAlcan = new javax.swing.JList<>();
        jScrollPane5 = new javax.swing.JScrollPane();
        jListAlcan = new javax.swing.JList<>();
        jScrollPane15 = new javax.swing.JScrollPane();
        jListDemoAlcan = new javax.swing.JList<>();
        jPortalAlcan = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jScrollPane9 = new javax.swing.JScrollPane();
        jIdaBosque = new javax.swing.JList<>();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jScrollPane8 = new javax.swing.JScrollPane();
        jIdaLab = new javax.swing.JList<>();
        jLabel12 = new javax.swing.JLabel();
        jScrollPane10 = new javax.swing.JScrollPane();
        jIdaCentro = new javax.swing.JList<>();
        jLabel13 = new javax.swing.JLabel();
        jScrollPane11 = new javax.swing.JScrollPane();
        jIdaAlcan = new javax.swing.JList<>();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane16 = new javax.swing.JScrollPane();
        jListDemoCentro = new javax.swing.JList<>();
        jScrollPane6 = new javax.swing.JScrollPane();
        jListCentro = new javax.swing.JList<>();
        jScrollPane17 = new javax.swing.JScrollPane();
        jVueltaCentro = new javax.swing.JList<>();
        jPortalCentro = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        jScrollPane13 = new javax.swing.JScrollPane();
        jListDemoLab = new javax.swing.JList<>();
        jScrollPane3 = new javax.swing.JScrollPane();
        jListLab = new javax.swing.JList<>();
        jScrollPane19 = new javax.swing.JScrollPane();
        jVueltaLab = new javax.swing.JList<>();
        jPortalLab = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane12 = new javax.swing.JScrollPane();
        jListRadio = new javax.swing.JList<>();
        jLabel5 = new javax.swing.JLabel();
        jTextSangre = new javax.swing.JTextField();
        jLabel17 = new javax.swing.JLabel();
        jTextColmena = new javax.swing.JTextField();
        jLabel18 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();

        jList1.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane7.setViewportView(jList1);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jListCalle.setBackground(new java.awt.Color(0, 0, 0));
        jListCalle.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 255, 153), 2), "", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 12), new java.awt.Color(51, 153, 0))); // NOI18N
        jListCalle.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jListCalle.setForeground(new java.awt.Color(102, 255, 153));
        jScrollPane1.setViewportView(jListCalle);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 100, 80, 280));

        jLabelCalle.setBackground(new java.awt.Color(255, 255, 255));
        jLabelCalle.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jLabelCalle.setForeground(new java.awt.Color(102, 255, 153));
        jLabelCalle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabelCalle.setText("CALLE");
        getContentPane().add(jLabelCalle, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 60, 80, -1));

        jLabelSotano.setBackground(new java.awt.Color(255, 255, 255));
        jLabelSotano.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jLabelSotano.setForeground(new java.awt.Color(102, 255, 153));
        jLabelSotano.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabelSotano.setText("SOTANO");
        getContentPane().add(jLabelSotano, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 60, 80, -1));

        jListSotano.setBackground(new java.awt.Color(0, 0, 0));
        jListSotano.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 255, 153), 2), "", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 12), new java.awt.Color(51, 153, 0))); // NOI18N
        jListSotano.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jListSotano.setForeground(new java.awt.Color(102, 255, 153));
        jScrollPane2.setViewportView(jListSotano);

        getContentPane().add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 100, 80, 280));

        jLabel7.setBackground(new java.awt.Color(255, 255, 255));
        jLabel7.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(102, 255, 153));
        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel7.setText("PRINCIPAL");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 70, 80, 30));

        jLabel8.setBackground(new java.awt.Color(255, 255, 255));
        jLabel8.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(102, 255, 153));
        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel8.setText("BYERS");
        getContentPane().add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 70, 80, 30));

        jLabel19.setBackground(new java.awt.Color(153, 255, 153));
        jLabel19.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel19.setForeground(new java.awt.Color(153, 255, 153));
        jLabel19.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel19.setText("PORTALES");
        jLabel19.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED, null, new java.awt.Color(102, 255, 153), null, null));
        getContentPane().add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 20, 280, -1));

        jLabel20.setBackground(new java.awt.Color(153, 255, 153));
        jLabel20.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel20.setForeground(new java.awt.Color(153, 255, 153));
        jLabel20.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel20.setText("UPSIDE DOWN");
        jLabel20.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED, null, new java.awt.Color(102, 255, 153), null, null));
        getContentPane().add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 20, 260, -1));

        jLabel21.setBackground(new java.awt.Color(153, 255, 153));
        jLabel21.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel21.setForeground(new java.awt.Color(153, 255, 153));
        jLabel21.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel21.setText("HAWKINS");
        jLabel21.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED, null, new java.awt.Color(102, 255, 153), null, null));
        getContentPane().add(jLabel21, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, 200, -1));

        jPanel6.setBackground(new java.awt.Color(51, 0, 0));

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 260, Short.MAX_VALUE)
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 30, Short.MAX_VALUE)
        );

        getContentPane().add(jPanel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 20, 260, 30));

        jPanel4.setBackground(new java.awt.Color(51, 0, 0));
        jPanel4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 255, 153), 2));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jListDemoBosque.setBackground(new java.awt.Color(0, 0, 0));
        jListDemoBosque.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 255, 153), 2), "", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 12), new java.awt.Color(51, 153, 0))); // NOI18N
        jListDemoBosque.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jListDemoBosque.setForeground(new java.awt.Color(102, 255, 153));
        jScrollPane14.setViewportView(jListDemoBosque);

        jPanel4.add(jScrollPane14, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 10, 70, 110));

        jListBosque.setBackground(new java.awt.Color(0, 0, 0));
        jListBosque.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 255, 153), 2), "", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 12), new java.awt.Color(51, 153, 0))); // NOI18N
        jListBosque.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jListBosque.setForeground(new java.awt.Color(102, 255, 153));
        jScrollPane4.setViewportView(jListBosque);

        jPanel4.add(jScrollPane4, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 10, 70, 110));

        jVueltaBosque.setBackground(new java.awt.Color(0, 0, 0));
        jVueltaBosque.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 255, 153), 2), "", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 12), new java.awt.Color(51, 153, 0))); // NOI18N
        jVueltaBosque.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jVueltaBosque.setForeground(new java.awt.Color(102, 255, 153));
        jScrollPane20.setViewportView(jVueltaBosque);

        jPanel4.add(jScrollPane20, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 10, 70, 110));

        jPortalBosque.setEditable(false);
        jPortalBosque.setBackground(new java.awt.Color(0, 0, 0));
        jPortalBosque.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jPortalBosque.setForeground(new java.awt.Color(102, 255, 153));
        jPortalBosque.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jPortalBosque.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 255, 153), 2));
        jPanel4.add(jPortalBosque, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 50, 90, 30));

        jLabel2.setBackground(new java.awt.Color(255, 255, 255));
        jLabel2.setFont(new java.awt.Font("Segoe UI", 3, 15)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(102, 255, 153));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("BOSQUE");
        jPanel4.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 20, 130, 30));

        getContentPane().add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 60, 370, 130));

        jPanel1.setBackground(new java.awt.Color(0, 51, 0));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel3.setBackground(new java.awt.Color(51, 0, 0));
        jPanel3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 255, 153), 2));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jVueltaAlcan.setBackground(new java.awt.Color(0, 0, 0));
        jVueltaAlcan.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 255, 153), 2), "", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 12), new java.awt.Color(51, 153, 0))); // NOI18N
        jVueltaAlcan.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jVueltaAlcan.setForeground(new java.awt.Color(102, 255, 153));
        jScrollPane18.setViewportView(jVueltaAlcan);

        jPanel3.add(jScrollPane18, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 10, 70, 110));

        jListAlcan.setBackground(new java.awt.Color(0, 0, 0));
        jListAlcan.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 255, 153), 2), "", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 12), new java.awt.Color(51, 153, 0))); // NOI18N
        jListAlcan.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jListAlcan.setForeground(new java.awt.Color(102, 255, 153));
        jScrollPane5.setViewportView(jListAlcan);

        jPanel3.add(jScrollPane5, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 10, 70, 110));

        jListDemoAlcan.setBackground(new java.awt.Color(0, 0, 0));
        jListDemoAlcan.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 255, 153), 2), "", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 12), new java.awt.Color(51, 153, 0))); // NOI18N
        jListDemoAlcan.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jListDemoAlcan.setForeground(new java.awt.Color(102, 255, 153));
        jScrollPane15.setViewportView(jListDemoAlcan);

        jPanel3.add(jScrollPane15, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 10, 70, 110));

        jPortalAlcan.setEditable(false);
        jPortalAlcan.setBackground(new java.awt.Color(0, 0, 0));
        jPortalAlcan.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jPortalAlcan.setForeground(new java.awt.Color(102, 255, 153));
        jPortalAlcan.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jPortalAlcan.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 255, 153), 2));
        jPanel3.add(jPortalAlcan, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 60, 90, 30));

        jLabel3.setBackground(new java.awt.Color(255, 255, 255));
        jLabel3.setFont(new java.awt.Font("Segoe UI", 3, 13)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(102, 255, 153));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("ALCANTARILLADO");
        jPanel3.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 30, 130, 30));

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 480, 370, 130));

        jIdaBosque.setBackground(new java.awt.Color(0, 0, 0));
        jIdaBosque.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 255, 153), 2), "", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 12), new java.awt.Color(51, 153, 0))); // NOI18N
        jIdaBosque.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jIdaBosque.setForeground(new java.awt.Color(102, 255, 153));
        jScrollPane9.setViewportView(jIdaBosque);

        jPanel1.add(jScrollPane9, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 70, 70, 110));

        jLabel10.setBackground(new java.awt.Color(255, 255, 255));
        jLabel10.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel10.setText("2");
        jPanel1.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 70, 20, 110));

        jLabel11.setBackground(new java.awt.Color(255, 255, 255));
        jLabel11.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(255, 255, 255));
        jLabel11.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel11.setText("3");
        jPanel1.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 210, 20, 110));

        jIdaLab.setBackground(new java.awt.Color(0, 0, 0));
        jIdaLab.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 255, 153), 2), "", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 12), new java.awt.Color(51, 153, 0))); // NOI18N
        jIdaLab.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jIdaLab.setForeground(new java.awt.Color(102, 255, 153));
        jScrollPane8.setViewportView(jIdaLab);

        jPanel1.add(jScrollPane8, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 210, 70, 110));

        jLabel12.setBackground(new java.awt.Color(255, 255, 255));
        jLabel12.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(255, 255, 255));
        jLabel12.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel12.setText("4");
        jPanel1.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 350, 20, 110));

        jIdaCentro.setBackground(new java.awt.Color(0, 0, 0));
        jIdaCentro.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 255, 153), 2), "", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 12), new java.awt.Color(51, 153, 0))); // NOI18N
        jIdaCentro.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jIdaCentro.setForeground(new java.awt.Color(102, 255, 153));
        jScrollPane10.setViewportView(jIdaCentro);

        jPanel1.add(jScrollPane10, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 350, 70, 110));

        jLabel13.setBackground(new java.awt.Color(255, 255, 255));
        jLabel13.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(255, 255, 255));
        jLabel13.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel13.setText("2");
        jPanel1.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 490, 20, 110));

        jIdaAlcan.setBackground(new java.awt.Color(0, 0, 0));
        jIdaAlcan.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 255, 153), 2), "", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 12), new java.awt.Color(51, 153, 0))); // NOI18N
        jIdaAlcan.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jIdaAlcan.setForeground(new java.awt.Color(102, 255, 153));
        jScrollPane11.setViewportView(jIdaAlcan);

        jPanel1.add(jScrollPane11, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 490, 70, 110));

        jPanel2.setBackground(new java.awt.Color(51, 0, 0));
        jPanel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 255, 153), 2));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jListDemoCentro.setBackground(new java.awt.Color(0, 0, 0));
        jListDemoCentro.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 255, 153), 2), "", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 12), new java.awt.Color(51, 153, 0))); // NOI18N
        jListDemoCentro.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jListDemoCentro.setForeground(new java.awt.Color(102, 255, 153));
        jScrollPane16.setViewportView(jListDemoCentro);

        jPanel2.add(jScrollPane16, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 10, 70, 110));

        jListCentro.setBackground(new java.awt.Color(0, 0, 0));
        jListCentro.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 255, 153), 2), "", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 12), new java.awt.Color(51, 153, 0))); // NOI18N
        jListCentro.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jListCentro.setForeground(new java.awt.Color(102, 255, 153));
        jScrollPane6.setViewportView(jListCentro);

        jPanel2.add(jScrollPane6, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 10, 70, 110));

        jVueltaCentro.setBackground(new java.awt.Color(0, 0, 0));
        jVueltaCentro.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 255, 153), 2), "", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 12), new java.awt.Color(51, 153, 0))); // NOI18N
        jVueltaCentro.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jVueltaCentro.setForeground(new java.awt.Color(102, 255, 153));
        jScrollPane17.setViewportView(jVueltaCentro);

        jPanel2.add(jScrollPane17, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 10, 70, 110));

        jPortalCentro.setEditable(false);
        jPortalCentro.setBackground(new java.awt.Color(0, 0, 0));
        jPortalCentro.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jPortalCentro.setForeground(new java.awt.Color(102, 255, 153));
        jPortalCentro.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jPortalCentro.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 255, 153), 2));
        jPanel2.add(jPortalCentro, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 60, 90, 30));

        jLabel6.setBackground(new java.awt.Color(255, 255, 255));
        jLabel6.setFont(new java.awt.Font("Segoe UI", 3, 15)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(102, 255, 153));
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setText("COMERCIAL");
        jPanel2.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 30, 130, 30));

        jLabel4.setBackground(new java.awt.Color(255, 255, 255));
        jLabel4.setFont(new java.awt.Font("Segoe UI", 3, 15)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(102, 255, 153));
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setText("CENTRO");
        jPanel2.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 10, 130, 40));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 340, 370, 130));

        jPanel5.setBackground(new java.awt.Color(51, 0, 0));
        jPanel5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 255, 153), 2));
        jPanel5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jListDemoLab.setBackground(new java.awt.Color(0, 0, 0));
        jListDemoLab.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 255, 153), 2), "", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 12), new java.awt.Color(51, 153, 0))); // NOI18N
        jListDemoLab.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jListDemoLab.setForeground(new java.awt.Color(102, 255, 153));
        jScrollPane13.setViewportView(jListDemoLab);

        jPanel5.add(jScrollPane13, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 10, 70, 110));

        jListLab.setBackground(new java.awt.Color(0, 0, 0));
        jListLab.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 255, 153), 2), "", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 12), new java.awt.Color(51, 153, 0))); // NOI18N
        jListLab.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jListLab.setForeground(new java.awt.Color(102, 255, 153));
        jScrollPane3.setViewportView(jListLab);

        jPanel5.add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 10, 70, 110));

        jVueltaLab.setBackground(new java.awt.Color(0, 0, 0));
        jVueltaLab.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 255, 153), 2), "", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 12), new java.awt.Color(51, 153, 0))); // NOI18N
        jVueltaLab.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jVueltaLab.setForeground(new java.awt.Color(102, 255, 153));
        jScrollPane19.setViewportView(jVueltaLab);

        jPanel5.add(jScrollPane19, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 10, 70, 110));

        jPortalLab.setEditable(false);
        jPortalLab.setBackground(new java.awt.Color(0, 0, 0));
        jPortalLab.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jPortalLab.setForeground(new java.awt.Color(102, 255, 153));
        jPortalLab.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jPortalLab.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 255, 153), 2));
        jPanel5.add(jPortalLab, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 50, 90, 30));

        jLabel1.setBackground(new java.awt.Color(255, 255, 255));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 3, 15)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(102, 255, 153));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("LABORATORIO");
        jPanel5.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 20, 130, 30));

        jPanel1.add(jPanel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 200, 370, 130));

        jListRadio.setBackground(new java.awt.Color(0, 0, 0));
        jListRadio.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 255, 153), 2), "", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 12), new java.awt.Color(51, 153, 0))); // NOI18N
        jListRadio.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jListRadio.setForeground(new java.awt.Color(102, 255, 153));
        jScrollPane12.setViewportView(jListRadio);

        jPanel1.add(jScrollPane12, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 430, 80, 170));

        jLabel5.setBackground(new java.awt.Color(255, 255, 255));
        jLabel5.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(102, 255, 153));
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("RADIO WSQK");
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 400, 100, 30));

        jTextSangre.setEditable(false);
        jTextSangre.setBackground(new java.awt.Color(51, 0, 0));
        jTextSangre.setFont(new java.awt.Font("Segoe UI", 0, 30)); // NOI18N
        jTextSangre.setForeground(new java.awt.Color(255, 153, 153));
        jTextSangre.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jTextSangre.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 102, 102), 2));
        jPanel1.add(jTextSangre, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 550, 80, 49));

        jLabel17.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel17.setForeground(new java.awt.Color(255, 51, 51));
        jLabel17.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel17.setText("SANGRE");
        jPanel1.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 520, 80, -1));

        jTextColmena.setEditable(false);
        jTextColmena.setBackground(new java.awt.Color(51, 0, 0));
        jTextColmena.setFont(new java.awt.Font("Segoe UI", 0, 30)); // NOI18N
        jTextColmena.setForeground(new java.awt.Color(102, 255, 153));
        jTextColmena.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jTextColmena.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 255, 153), 2));
        jPanel1.add(jTextColmena, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 130, 90, 50));

        jLabel18.setBackground(new java.awt.Color(255, 255, 255));
        jLabel18.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel18.setForeground(new java.awt.Color(102, 255, 153));
        jLabel18.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel18.setText("COLMENA");
        jPanel1.add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 100, 90, -1));

        jLabel16.setBackground(new java.awt.Color(255, 255, 255));
        jLabel16.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(102, 255, 153));
        jLabel16.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel16.setText("NIÑOS");
        jPanel1.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 80, 90, -1));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 810, 630));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JList<String> jIdaAlcan;
    private javax.swing.JList<String> jIdaBosque;
    private javax.swing.JList<String> jIdaCentro;
    private javax.swing.JList<String> jIdaLab;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabelCalle;
    private javax.swing.JLabel jLabelSotano;
    private javax.swing.JList<String> jList1;
    private javax.swing.JList<String> jListAlcan;
    private javax.swing.JList<String> jListBosque;
    private javax.swing.JList<String> jListCalle;
    private javax.swing.JList<String> jListCentro;
    private javax.swing.JList<String> jListDemoAlcan;
    private javax.swing.JList<String> jListDemoBosque;
    private javax.swing.JList<String> jListDemoCentro;
    private javax.swing.JList<String> jListDemoLab;
    private javax.swing.JList<String> jListLab;
    private javax.swing.JList<String> jListRadio;
    private javax.swing.JList<String> jListSotano;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JTextField jPortalAlcan;
    private javax.swing.JTextField jPortalBosque;
    private javax.swing.JTextField jPortalCentro;
    private javax.swing.JTextField jPortalLab;
    private javax.swing.JScrollBar jScrollBar1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane10;
    private javax.swing.JScrollPane jScrollPane11;
    private javax.swing.JScrollPane jScrollPane12;
    private javax.swing.JScrollPane jScrollPane13;
    private javax.swing.JScrollPane jScrollPane14;
    private javax.swing.JScrollPane jScrollPane15;
    private javax.swing.JScrollPane jScrollPane16;
    private javax.swing.JScrollPane jScrollPane17;
    private javax.swing.JScrollPane jScrollPane18;
    private javax.swing.JScrollPane jScrollPane19;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane20;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JScrollPane jScrollPane6;
    private javax.swing.JScrollPane jScrollPane7;
    private javax.swing.JScrollPane jScrollPane8;
    private javax.swing.JScrollPane jScrollPane9;
    private javax.swing.JTextField jTextColmena;
    private javax.swing.JTextField jTextSangre;
    private javax.swing.JList<String> jVueltaAlcan;
    private javax.swing.JList<String> jVueltaBosque;
    private javax.swing.JList<String> jVueltaCentro;
    private javax.swing.JList<String> jVueltaLab;
    // End of variables declaration//GEN-END:variables
}
