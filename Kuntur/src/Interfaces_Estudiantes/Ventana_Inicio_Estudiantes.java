package Interfaces_Estudiantes;

import controlador.VideoPlayerCRUD;
import Interfaces_Inicio.Ventana_Inicio;
import modelo.Estudiante;
import modelo.Sesion_Usuario;
import javax.swing.JLabel;
import java.awt.BorderLayout;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javafx.embed.swing.JFXPanel;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.media.MediaPlayer;
import javax.swing.SwingConstants;

public class Ventana_Inicio_Estudiantes extends javax.swing.JFrame {

    private Estudiante estudianteActual;
    private VideoPlayerCRUD videoPlayer;
    private JFXPanel fxPanel;
    private boolean isPlaying = false; // Añadir bandera para controlar la reproducción

    public Ventana_Inicio_Estudiantes() {
        estudianteActual = Sesion_Usuario.getEstudianteActual();
        System.out.println("Estudiante actual: " + estudianteActual);
        initComponents();
        setResizable(false);
        this.setSize(1100, 600);
        this.setLocationRelativeTo(null);
        lblBienvenido.setText(estudianteActual.getNombre1().toUpperCase() + " " + estudianteActual.getApellido1().toUpperCase());
        cargarImagenAlInicio(jLabel3);

        panelblanco.setLayout(new BorderLayout());
        this.add(panelblanco, BorderLayout.CENTER);
        initFXPanel();
        lblBienvenido.setHorizontalAlignment(SwingConstants.CENTER); // Centra horizontalmente
        lblBienvenido.setVerticalAlignment(SwingConstants.CENTER);   // Centra verticalmente
        lblBienvenido1.setHorizontalAlignment(SwingConstants.CENTER); // Centra horizontalmente
        lblBienvenido1.setVerticalAlignment(SwingConstants.CENTER);   // Centra verticalmente
        
        
    }

    // Misma mayúscula que la carpeta src/Videos (dentro de un .jar la ruta distingue mayúsculas)
    private static final String RUTA_VIDEO = "Videos/Tutorias.mp4";

    private void initFXPanel() {
        // El video es de terceros y no se incluye en el repositorio: si falta, se muestra un aviso
        // y, si VIDEO_URL está configurado, un botón para verlo en YouTube.
        if (getClass().getClassLoader().getResource(RUTA_VIDEO) == null) {
            panelblanco.setBackground(java.awt.Color.WHITE);
            panelblanco.add(crearPanelSinVideo(modelo.Configuracion.get("VIDEO_URL")), BorderLayout.CENTER);
            // Sin el reproductor (que se dibuja encima), el panel quedaba detrás del fondo
            panelblanco.getParent().setComponentZOrder(panelblanco, 0);
            return;
        }

        JFXPanel fxPanel = new JFXPanel();
        panelblanco.add(fxPanel, BorderLayout.CENTER);

        Platform.runLater(() -> {
            videoPlayer = new VideoPlayerCRUD(RUTA_VIDEO);
            StackPane root = videoPlayer.getVista();
            MediaPlayer mediaPlayer = videoPlayer.getMediaPlayer();
            mediaPlayer.setOnReady(() -> {
                System.out.println("El video está listo para ser reproducido.");
            });

            Button playButton = new Button("Play");
            playButton.setOnAction(e -> videoPlayer.play());
            Button pauseButton = new Button("Pause");
            pauseButton.setOnAction(e -> videoPlayer.pause());
            Button stopButton = new Button("Stop");
            stopButton.setOnAction(e -> videoPlayer.stop());

            HBox controls = new HBox(10, playButton, pauseButton, stopButton);
            controls.setAlignment(javafx.geometry.Pos.CENTER);

            // Usar BorderPane para una disposición más precisa
            BorderPane layout = new BorderPane();
            layout.setCenter(root);
            layout.setBottom(controls);

            // Ajustar tamaños para asegurarse de que no haya espacio en blanco
            BorderPane.setAlignment(controls, javafx.geometry.Pos.BOTTOM_CENTER);
            BorderPane.setAlignment(root, javafx.geometry.Pos.CENTER);

            Scene scene = new Scene(layout);
            fxPanel.setScene(scene);
        });
    }

    /** Aviso de video no disponible y, si hay enlace, botón "Ver en YouTube". */
    private javax.swing.JPanel crearPanelSinVideo(String urlVideo) {
        javax.swing.JPanel panel = new javax.swing.JPanel(new java.awt.GridBagLayout());
        panel.setBackground(java.awt.Color.WHITE);
        java.awt.GridBagConstraints c = new java.awt.GridBagConstraints();
        c.gridx = 0;
        c.insets = new java.awt.Insets(8, 8, 8, 8);

        JLabel aviso = new JLabel("Video de presentación no disponible.", SwingConstants.CENTER);
        aviso.setFont(aviso.getFont().deriveFont(16f));
        panel.add(aviso, c);

        if (urlVideo != null && !urlVideo.isBlank()) {
            javax.swing.JButton verEnYoutube = new javax.swing.JButton("Ver en YouTube");
            verEnYoutube.setName("btnVerEnYoutube");
            verEnYoutube.setFont(verEnYoutube.getFont().deriveFont(java.awt.Font.BOLD, 14f));
            verEnYoutube.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
            verEnYoutube.addActionListener(e -> abrirEnNavegador(urlVideo.trim()));
            c.gridy = 1;
            panel.add(verEnYoutube, c);
        }
        return panel;
    }

    private void abrirEnNavegador(String url) {
        try {
            if (!url.startsWith("https://") && !url.startsWith("http://")) {
                throw new IllegalArgumentException("VIDEO_URL debe empezar por http:// o https://");
            }
            java.awt.Desktop.getDesktop().browse(new java.net.URI(url));
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "No se pudo abrir el enlace del video: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void detenerVideo() {
        if (videoPlayer != null) {
            videoPlayer.dispose();
            videoPlayer = null;
        }
    }

    @Override
    public void setVisible(boolean visible) {
        super.setVisible(visible);
        if (visible) {
            panelblanco.removeAll();
            detenerVideo();
            initFXPanel();
            panelblanco.revalidate();
            panelblanco.repaint();
            super.setVisible(visible);
    if (visible) {
        cargarImagenAlInicio(jLabel3);
    }
        } else {
            detenerVideo();
        }
    }
    private void cargarImagen(byte[] imageBytes, JLabel label) {
    if (imageBytes != null && imageBytes.length > 0) {
        try {
            ImageIcon imageIcon = new ImageIcon(imageBytes);
            if (label.getWidth() > 0 && label.getHeight() > 0) {
                Image image = imageIcon.getImage().getScaledInstance(label.getWidth(), label.getHeight(), Image.SCALE_SMOOTH);
                label.setIcon(new ImageIcon(image));
            } else {
                label.setIcon(imageIcon); // Usar tamaño original si el label no está listo
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar la imagen: " + e.getMessage());
        }
    } else {
        label.setIcon(null);
    }
}

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        fondoazul = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        panelblanco = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        btnsalir = new javax.swing.JButton();
        lblBienvenido = new javax.swing.JLabel();
        lblBienvenido1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        Home = new javax.swing.JButton();
        Home1 = new javax.swing.JButton();
        Home2 = new javax.swing.JButton();
        Home3 = new javax.swing.JButton();
        Home4 = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMaximumSize(new java.awt.Dimension(1100, 600));
        setMinimumSize(new java.awt.Dimension(1100, 600));
        setSize(new java.awt.Dimension(1100, 600));

        fondoazul.setBackground(new java.awt.Color(0, 153, 204));
        fondoazul.setMaximumSize(new java.awt.Dimension(1100, 600));
        fondoazul.setMinimumSize(new java.awt.Dimension(1100, 600));
        fondoazul.setPreferredSize(new java.awt.Dimension(1100, 600));
        fondoazul.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        fondoazul.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(166, 11, -1, -1));

        jLabel3.addAncestorListener(new javax.swing.event.AncestorListener() {
            public void ancestorAdded(javax.swing.event.AncestorEvent evt) {
                jLabel3AncestorAdded(evt);
            }
            public void ancestorMoved(javax.swing.event.AncestorEvent evt) {
            }
            public void ancestorRemoved(javax.swing.event.AncestorEvent evt) {
            }
        });
        fondoazul.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(55, 40, 100, 100));

        panelblanco.setBackground(new java.awt.Color(51, 255, 51));
        panelblanco.setForeground(new java.awt.Color(240, 240, 240));
        panelblanco.setDoubleBuffered(false);
        panelblanco.setEnabled(false);
        panelblanco.setFocusable(false);
        panelblanco.setMaximumSize(new java.awt.Dimension(850, 480));
        panelblanco.setMinimumSize(new java.awt.Dimension(850, 480));
        panelblanco.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        fondoazul.add(panelblanco, new org.netbeans.lib.awtextra.AbsoluteConstraints(215, 60, 850, 480));

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        fondoazul.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 90, -1, -1));

        btnsalir.setBackground(new java.awt.Color(0, 153, 204));
        btnsalir.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnsalir.setForeground(new java.awt.Color(255, 255, 255));
        btnsalir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/cerrar_sesion.png"))); // NOI18N
        btnsalir.setText("CERRAR SESIÓN");
        btnsalir.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 1, 0, 1, new java.awt.Color(0, 0, 0)));
        btnsalir.setBorderPainted(false);
        btnsalir.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnsalir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnsalirActionPerformed(evt);
            }
        });
        fondoazul.add(btnsalir, new org.netbeans.lib.awtextra.AbsoluteConstraints(2, 500, 210, 40));

        lblBienvenido.setBackground(new java.awt.Color(0, 153, 204));
        lblBienvenido.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
        lblBienvenido.setForeground(new java.awt.Color(255, 255, 255));
        lblBienvenido.setText("Bienvenido/USER");
        fondoazul.add(lblBienvenido, new org.netbeans.lib.awtextra.AbsoluteConstraints(2, 140, 210, 40));

        lblBienvenido1.setBackground(new java.awt.Color(0, 153, 204));
        lblBienvenido1.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
        lblBienvenido1.setForeground(new java.awt.Color(255, 255, 255));
        lblBienvenido1.setText("Bienvenido");
        fondoazul.add(lblBienvenido1, new org.netbeans.lib.awtextra.AbsoluteConstraints(2, 0, 210, 40));

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 32)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("INICIO");
        fondoazul.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 10, -1, -1));

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/LogoKUn60x60.png"))); // NOI18N
        fondoazul.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(1000, 0, -1, -1));

        Home.setBackground(new java.awt.Color(0, 153, 204));
        Home.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        Home.setForeground(new java.awt.Color(255, 255, 255));
        Home.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/hogar (1).png"))); // NOI18N
        Home.setText("    INICIO");
        Home.setBorderPainted(false);
        Home.setFocusPainted(false);
        Home.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        Home.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        Home.setMaximumSize(new java.awt.Dimension(200, 40));
        Home.setMinimumSize(new java.awt.Dimension(200, 40));
        Home.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                HomeActionPerformed(evt);
            }
        });
        fondoazul.add(Home, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 230, 210, 40));

        Home1.setBackground(new java.awt.Color(0, 153, 204));
        Home1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        Home1.setForeground(new java.awt.Color(255, 255, 255));
        Home1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Perfil_TuT.png"))); // NOI18N
        Home1.setText("    PERFIL");
        Home1.setBorderPainted(false);
        Home1.setFocusPainted(false);
        Home1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        Home1.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        Home1.setMaximumSize(new java.awt.Dimension(200, 40));
        Home1.setMinimumSize(new java.awt.Dimension(200, 40));
        Home1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Home1ActionPerformed(evt);
            }
        });
        fondoazul.add(Home1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 270, 210, 40));

        Home2.setBackground(new java.awt.Color(0, 153, 204));
        Home2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        Home2.setForeground(new java.awt.Color(255, 255, 255));
        Home2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Solicitudes_1.png"))); // NOI18N
        Home2.setText("    SOLICITAR");
        Home2.setBorderPainted(false);
        Home2.setFocusPainted(false);
        Home2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        Home2.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        Home2.setMaximumSize(new java.awt.Dimension(200, 40));
        Home2.setMinimumSize(new java.awt.Dimension(200, 40));
        Home2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Home2ActionPerformed(evt);
            }
        });
        fondoazul.add(Home2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 310, 210, 40));

        Home3.setBackground(new java.awt.Color(0, 153, 204));
        Home3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        Home3.setForeground(new java.awt.Color(255, 255, 255));
        Home3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Mis_Tutoria.png"))); // NOI18N
        Home3.setText("   MIS TUTORÍAS");
        Home3.setBorderPainted(false);
        Home3.setFocusPainted(false);
        Home3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        Home3.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        Home3.setMaximumSize(new java.awt.Dimension(200, 40));
        Home3.setMinimumSize(new java.awt.Dimension(200, 40));
        Home3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Home3ActionPerformed(evt);
            }
        });
        fondoazul.add(Home3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 350, 210, 40));

        Home4.setBackground(new java.awt.Color(0, 153, 204));
        Home4.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        Home4.setForeground(new java.awt.Color(255, 255, 255));
        Home4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Calificaciones.png"))); // NOI18N
        Home4.setText("    REAGENDAR");
        Home4.setBorderPainted(false);
        Home4.setFocusPainted(false);
        Home4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        Home4.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        Home4.setMaximumSize(new java.awt.Dimension(200, 40));
        Home4.setMinimumSize(new java.awt.Dimension(200, 40));
        Home4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Home4ActionPerformed(evt);
            }
        });
        fondoazul.add(Home4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 390, 210, 40));

        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("© KUNTUR @Desarrollo de Software @ TEC Azuay @A, B, J.");
        fondoazul.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 542, -1, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(fondoazul, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(fondoazul, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jLabel3AncestorAdded(javax.swing.event.AncestorEvent evt) {//GEN-FIRST:event_jLabel3AncestorAdded
        cargarImagenAlInicio(jLabel3);
    }//GEN-LAST:event_jLabel3AncestorAdded

    private void btnsalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnsalirActionPerformed
        // TODO add your handling code here:
        Ventana_Inicio ventana = new Ventana_Inicio();
        this.setVisible(false);
        ventana.setVisible(true);
    }//GEN-LAST:event_btnsalirActionPerformed

    private void HomeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_HomeActionPerformed
        // TODO add your handling code here:
        Ventana_Inicio_Estudiantes ventana = new Ventana_Inicio_Estudiantes();
        this.setVisible(false);
        ventana.setSize(1100,600);
        ventana.setVisible(true);
    }//GEN-LAST:event_HomeActionPerformed

    private void Home1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Home1ActionPerformed
        Ventana_Perfil_Estudiante ventana = new Ventana_Perfil_Estudiante();
        this.dispose();
        ventana.setSize(1100, 600);
        ventana.setVisible(true);
    }//GEN-LAST:event_Home1ActionPerformed

    private void Home2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Home2ActionPerformed
        // TODO add your handling code here:
        Ventana_Tutorias_Estudiante ventana = new Ventana_Tutorias_Estudiante();
        this.dispose();
        ventana.setSize(1100, 600);
        ventana.setVisible(true);
    }//GEN-LAST:event_Home2ActionPerformed

    private void Home3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Home3ActionPerformed
        // TODO add your handling code here:
        Vista_Mis_Tutorias_Estudiante ventana = new Vista_Mis_Tutorias_Estudiante();
        this.dispose();
        ventana.setSize(1100, 600);
        ventana.setVisible(true);
    }//GEN-LAST:event_Home3ActionPerformed

    private void Home4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Home4ActionPerformed
        // TODO add your handling code here:
        Ventana_Tutorias_Rechazadas ventana = new Ventana_Tutorias_Rechazadas();
        this.dispose();
        ventana.setSize(1100, 600);
        ventana.setVisible(true);
    }//GEN-LAST:event_Home4ActionPerformed

    private void cargarImagenAlInicio(JLabel label) {
        if (estudianteActual != null && estudianteActual.getImagenBytes() != null) {
            cargarImagen(estudianteActual.getImagenBytes(), label);
        } else {
            label.setIcon(null);
        }
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                // No necesitamos pasar el Estudiante aquí, ya que se obtiene desde la sesión
                new Ventana_Inicio_Estudiantes().setVisible(true);
            }
        });
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Home;
    private javax.swing.JButton Home1;
    private javax.swing.JButton Home2;
    private javax.swing.JButton Home3;
    private javax.swing.JButton Home4;
    private javax.swing.JButton btnsalir;
    private javax.swing.JPanel fondoazul;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblBienvenido;
    private javax.swing.JLabel lblBienvenido1;
    private javax.swing.JPanel panelblanco;
    // End of variables declaration//GEN-END:variables
}
