package Interfaces_Estudiantes;

import Interfaces_Inicio.Ventana_Inicio;
import controlador.TutoriaCRUD;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import modelo.Estudiante;
import modelo.Sesion_Usuario;
import javax.swing.JLabel;
import java.awt.Image;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableRowSorter;
import modelo.Tutoria;
import modelo.Sesion_Usuario;

public class Vista_Mis_Tutorias_Estudiante extends javax.swing.JFrame {

    private Estudiante estudianteActual;
    private List<Tutoria> listaTutorias;

    /**
     * Creates new form Vista_Estudiante
     */
    public Vista_Mis_Tutorias_Estudiante() {
        estudianteActual = Sesion_Usuario.getEstudianteActual();
        System.out.println("Estudiante actual: " + estudianteActual); // Para verificar si el objeto es nulo
        this.estudianteActual = Sesion_Usuario.getEstudianteActual();  // Se obtiene el Estudiante desde la sesión

        initComponents();
        lblBienvenido.setText(estudianteActual.getNombre1().toUpperCase() + " " + estudianteActual.getApellido1().toUpperCase());
        setResizable(false);
        this.setSize(1100, 600);
        this.setLocationRelativeTo(null);
        cargarImagenAlInicio(jLabel4);
        llenarTablaSolicitudes();
        lblBienvenido.setHorizontalAlignment(SwingConstants.CENTER); // Centra horizontalmente
        lblBienvenido.setVerticalAlignment(SwingConstants.CENTER);   // Centra verticalmente
        lblBienvenido1.setHorizontalAlignment(SwingConstants.CENTER); // Centra horizontalmente
        lblBienvenido1.setVerticalAlignment(SwingConstants.CENTER);
        jTable2.setDefaultEditor(Object.class, null);  // Deshabilitar la edición
        jTable2.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        jTable2.getTableHeader().setReorderingAllowed(false);
        JTableHeader header = jTable2.getTableHeader();
        header.setPreferredSize(new Dimension(header.getWidth(), 25));

    }

    private void llenarTablaSolicitudes() {
        TutoriaCRUD controlador = new TutoriaCRUD();
        listaTutorias = controlador.listarTutorias();

        String[] columnas = {"TUTOR", "MATERIA", "TEMA", "FECHA", "HORARIO", "NIVEL EDUCATIVO"};
        DefaultTableModel modelo = new DefaultTableModel(null, columnas) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }

            @Override
            public Class<?> getColumnClass(int columnIndex) {
                if (columnIndex == 3) { // Columna "FECHA"
                    return Date.class; // Guardar fecha como Date para ordenar correctamente
                }
                return String.class;
            }
        };

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        for (Tutoria t : listaTutorias) {
            if ("ACEPTADA".equals(t.getEstado())) {  // Filtrar solo las tutorías aceptadas
                Object[] fila = {
                    t.getNombretutor().toUpperCase(),
                    t.getNombreMateria(),
                    t.getTemaTuto(),
                    t.getHorario().getFecha(), // Guardar como Date para ordenar correctamente
                    (t.getHorario().getHoraInicio() + " - " + t.getHorario().getHoraFin()),
                    t.getNivelEducativo()
                };
                modelo.addRow(fila);
            }
        }

        jTable2.setModel(modelo);
        jTable2.setAutoCreateRowSorter(true); // Habilitar ordenamiento automático
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(modelo);
        jTable2.setRowSorter(sorter);

        // Renderizador para mostrar fechas en formato dd/MM/yyyy
        DefaultTableCellRenderer dateRenderer = new DefaultTableCellRenderer() {
            private final SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

            @Override
            public void setValue(Object value) {
                if (value instanceof Date) {
                    setText(sdf.format((Date) value));
                } else {
                    setText(value != null ? value.toString() : "");
                }
            }
        };
        jTable2.getColumnModel().getColumn(3).setCellRenderer(dateRenderer); // Aplicar renderizador a la columna "FECHA"

        // Alinear todas las columnas al centro excepto "FECHA" (para no sobreescribir el renderizador)
        // Ajustar el ancho de las columnas
        jTable2.getColumnModel().getColumn(0).setPreferredWidth(129); // Tutor
        jTable2.getColumnModel().getColumn(1).setPreferredWidth(159); // Materia
        jTable2.getColumnModel().getColumn(2).setPreferredWidth(180); // Tema
        jTable2.getColumnModel().getColumn(3).setPreferredWidth(80);  // Fecha
        jTable2.getColumnModel().getColumn(4).setPreferredWidth(100); // Horario
        jTable2.getColumnModel().getColumn(5).setPreferredWidth(199); // Nivel Educativo

        JTableHeader header = jTable2.getTableHeader();
        header.setPreferredSize(new Dimension(header.getWidth(), 25)); // Aumenta la altura

        // Evitar que las columnas cambien de tamaño manualmente
        jTable2.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        for (int i = 0; i < jTable2.getColumnCount(); i++) {
            if (i != 3) {
                jTable2.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
            }
        }
    }

    private class MiRenderizador extends DefaultTableCellRenderer {

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
            Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

            if (isSelected) {
                c.setBackground(Color.green);
            } else {
                c.setBackground(Color.WHITE);
            }

            return c;
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        fondoazul = new javax.swing.JPanel();
        panelblanco = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        jLabel3 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        lblBienvenido = new javax.swing.JLabel();
        lblBienvenido1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        btnsalir = new javax.swing.JButton();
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
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        fondoazul.setBackground(new java.awt.Color(0, 153, 204));
        fondoazul.setMaximumSize(new java.awt.Dimension(1100, 600));
        fondoazul.setMinimumSize(new java.awt.Dimension(1100, 600));
        fondoazul.setPreferredSize(new java.awt.Dimension(1100, 600));
        fondoazul.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        panelblanco.setBackground(new java.awt.Color(255, 255, 255));
        panelblanco.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        panelblanco.setMaximumSize(new java.awt.Dimension(850, 480));
        panelblanco.setMinimumSize(new java.awt.Dimension(850, 480));
        panelblanco.setPreferredSize(new java.awt.Dimension(850, 480));
        panelblanco.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jButton1.setBackground(new java.awt.Color(0, 153, 204));
        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("Ver Finalizadas");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        panelblanco.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 410, 200, 50));

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jTable2.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_NEXT_COLUMN);
        jTable2.setRowHeight(25);
        jTable2.setShowHorizontalLines(true);
        jScrollPane1.setViewportView(jTable2);

        panelblanco.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 850, 390));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setText("Recuerde asistir a sus clases a tiempo.");
        panelblanco.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 420, -1, -1));

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/icons8-carpeta.gif"))); // NOI18N
        panelblanco.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 410, -1, -1));

        fondoazul.add(panelblanco, new org.netbeans.lib.awtextra.AbsoluteConstraints(215, 60, 850, 480));
        fondoazul.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        jLabel4.addAncestorListener(new javax.swing.event.AncestorListener() {
            public void ancestorAdded(javax.swing.event.AncestorEvent evt) {
                jLabel4AncestorAdded(evt);
            }
            public void ancestorMoved(javax.swing.event.AncestorEvent evt) {
            }
            public void ancestorRemoved(javax.swing.event.AncestorEvent evt) {
            }
        });
        fondoazul.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(55, 40, 100, 100));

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

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 32)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Tutorias Aceptadas");
        fondoazul.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 20, 301, 40));

        jLabel11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/LogoKUn60x60.png"))); // NOI18N
        fondoazul.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(1000, 0, -1, -1));

        btnsalir.setBackground(new java.awt.Color(0, 153, 204));
        btnsalir.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnsalir.setForeground(new java.awt.Color(255, 255, 255));
        btnsalir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/cerrar_sesion.png"))); // NOI18N
        btnsalir.setText("CERRAR  SESION");
        btnsalir.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 1, 0, 1, new java.awt.Color(0, 0, 0)));
        btnsalir.setBorderPainted(false);
        btnsalir.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnsalir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnsalirActionPerformed(evt);
            }
        });
        fondoazul.add(btnsalir, new org.netbeans.lib.awtextra.AbsoluteConstraints(2, 500, 210, 40));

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
        Home3.setText("    MIS TUTORIAS");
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

        getContentPane().add(fondoazul, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1100, 600));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jLabel4AncestorAdded(javax.swing.event.AncestorEvent evt) {//GEN-FIRST:event_jLabel4AncestorAdded
        cargarImagenAlInicio(jLabel4);
    }//GEN-LAST:event_jLabel4AncestorAdded

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        Ventana_Tutorias_Finalizadas ventana = new Ventana_Tutorias_Finalizadas();
        this.dispose();
        ventana.setVisible(true);
    }//GEN-LAST:event_jButton1ActionPerformed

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
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;

                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Vista_Mis_Tutorias_Estudiante.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Vista_Mis_Tutorias_Estudiante.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Vista_Mis_Tutorias_Estudiante.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Vista_Mis_Tutorias_Estudiante.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Vista_Mis_Tutorias_Estudiante().setVisible(true);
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
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable2;
    private javax.swing.JLabel lblBienvenido;
    private javax.swing.JLabel lblBienvenido1;
    private javax.swing.JPanel panelblanco;
    // End of variables declaration//GEN-END:variables

}
