
package Interfaces_Tutores;

import Interfaces_Inicio.Ventana_Inicio;
import com.db4o.Db4o;
import com.db4o.ObjectContainer;
import com.db4o.ObjectSet;
import controlador.TutoriaCRUD;
import java.awt.Image;
import java.awt.event.ItemEvent;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.List;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import modelo.Asignaciones;
import modelo.Sesion_Usuario;
import modelo.Tutor;
import modelo.Tutoria;

/**
 *
 * @author farez
 */
public class Ventana_Tutorias_Finalizadas extends javax.swing.JFrame {

   private Tutor tutorActual;
   
    public Ventana_Tutorias_Finalizadas() {
        initComponents();
        this.tutorActual = Sesion_Usuario.getTutorActual();
        System.out.println("nombre tutor:" + tutorActual);
        lblBienvenido.setText(tutorActual.getNombre1().toUpperCase() + " " + tutorActual.getApellido1().toUpperCase());
        this.setLocationRelativeTo(null);
        this.setResizable(false);
        cargarImagenPerfil();
        cargarMateriasEnComboBox(); // Cargar las materias disponibles
        configurarComboBoxListener();

         // Configurar tabla
        String[] columnas = {"Id","Estudiante", "Materia", "Tema", "Nivel Educativo", "Fecha", "Hora Inicio", "Hora Fin", "Estado", "Asistencia"};
        DefaultTableModel modelo = new DefaultTableModel(null, columnas);
        tablaTutorias.setModel(modelo);

        DefaultTableCellRenderer centrado = new DefaultTableCellRenderer();
        centrado.setHorizontalAlignment(DefaultTableCellRenderer.CENTER);
        for (int i = 0; i < tablaTutorias.getColumnCount(); i++) {
            tablaTutorias.getColumnModel().getColumn(i).setCellRenderer(centrado);
        }
        int[] anchos = {0, 100,100, 150, 180, 50,0, 0, 0, 100}; // Definir anchos personalizados
        for (int i = 0; i < tablaTutorias.getColumnCount(); i++) {
            tablaTutorias.getColumnModel().getColumn(i).setPreferredWidth(anchos[i]);
        }
        // Ocultar la columna del Id
        tablaTutorias.getColumnModel().getColumn(0).setMinWidth(0);
        tablaTutorias.getColumnModel().getColumn(0).setMaxWidth(0);
        tablaTutorias.getColumnModel().getColumn(0).setWidth(0);
        tablaTutorias.getColumnModel().getColumn(0).setPreferredWidth(0);
        //Ocultar la columna de la hora inicio
        tablaTutorias.getColumnModel().getColumn(6).setMinWidth(0);
        tablaTutorias.getColumnModel().getColumn(6).setMaxWidth(0);
        tablaTutorias.getColumnModel().getColumn(6).setWidth(0);
        tablaTutorias.getColumnModel().getColumn(6).setPreferredWidth(0);
        //Ocultar la columna de la hora fin
        tablaTutorias.getColumnModel().getColumn(7).setMinWidth(0);
        tablaTutorias.getColumnModel().getColumn(7).setMaxWidth(0);
        tablaTutorias.getColumnModel().getColumn(7).setWidth(0);
        tablaTutorias.getColumnModel().getColumn(7).setPreferredWidth(0);
        //Ocultar la columna de la hora fin
        tablaTutorias.getColumnModel().getColumn(8).setMinWidth(0);
        tablaTutorias.getColumnModel().getColumn(8).setMaxWidth(0);
        tablaTutorias.getColumnModel().getColumn(8).setWidth(0);
        tablaTutorias.getColumnModel().getColumn(8).setPreferredWidth(0);
    }

    private void cargarImagenPerfil() {
        Tutor tutor = Sesion_Usuario.getTutorActual();
        if (tutor != null && tutor.getImagenBytes() != null) {
            try {
                ByteArrayInputStream bis = new ByteArrayInputStream(tutor.getImagenBytes());
                Image image = ImageIO.read(bis);
                ImageIcon icon = new ImageIcon(image.getScaledInstance(perfil.getWidth(), perfil.getHeight(), Image.SCALE_SMOOTH));
                perfil.setIcon(icon);
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Error al cargar la imagen del perfil");
            }
        } else {
            perfil.setIcon(null); // Opcional: cargar imagen por defecto
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        fondoazul = new javax.swing.JPanel();
        panelblanco = new javax.swing.JPanel();
        listaMaterias = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaTutorias = new javax.swing.JTable();
        btnRegresar = new javax.swing.JButton();
        jLabel10 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        perfil = new javax.swing.JLabel();
        jlFormulario = new javax.swing.JLabel();
        lblBienvenido1 = new javax.swing.JLabel();
        lblBienvenido = new javax.swing.JLabel();
        btnsalir = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        Home2 = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        btnsolicitudes = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        fondoazul.setBackground(new java.awt.Color(0, 102, 153));
        fondoazul.setPreferredSize(new java.awt.Dimension(1000, 500));
        fondoazul.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        panelblanco.setBackground(new java.awt.Color(255, 255, 255));
        panelblanco.setPreferredSize(new java.awt.Dimension(800, 450));
        panelblanco.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        listaMaterias.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        listaMaterias.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Materias" }));
        listaMaterias.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                listaMateriasActionPerformed(evt);
            }
        });
        panelblanco.add(listaMaterias, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 20, 278, 30));

        tablaTutorias.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tablaTutorias);

        panelblanco.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 70, 830, 340));

        btnRegresar.setBackground(new java.awt.Color(0, 102, 153));
        btnRegresar.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        btnRegresar.setForeground(new java.awt.Color(255, 255, 255));
        btnRegresar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Regresar_1.png"))); // NOI18N
        btnRegresar.setText("      REGRESAR");
        btnRegresar.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 204, 204), 6, true));
        btnRegresar.setBorderPainted(false);
        btnRegresar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnRegresar.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnRegresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegresarActionPerformed(evt);
            }
        });
        panelblanco.add(btnRegresar, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 430, 50, 40));

        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/condorIcono.png"))); // NOI18N
        panelblanco.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(790, 20, -1, -1));

        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/lupa.png"))); // NOI18N
        panelblanco.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 20, 25, 25));

        fondoazul.add(panelblanco, new org.netbeans.lib.awtextra.AbsoluteConstraints(235, 105, 850, 480));
        fondoazul.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));
        fondoazul.add(perfil, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 60, 100, 100));

        jlFormulario.setFont(new java.awt.Font("SansSerif", 1, 32)); // NOI18N
        jlFormulario.setForeground(new java.awt.Color(255, 255, 255));
        jlFormulario.setText("TUTORIAS FINALIZADAS");
        fondoazul.add(jlFormulario, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 30, -1, -1));

        lblBienvenido1.setBackground(new java.awt.Color(0, 102, 153));
        lblBienvenido1.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
        lblBienvenido1.setForeground(new java.awt.Color(255, 255, 255));
        lblBienvenido1.setText("Bienvenido");
        fondoazul.add(lblBienvenido1, new org.netbeans.lib.awtextra.AbsoluteConstraints(61, 0, 90, 40));

        lblBienvenido.setBackground(new java.awt.Color(0, 102, 153));
        lblBienvenido.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
        lblBienvenido.setForeground(new java.awt.Color(255, 255, 255));
        lblBienvenido.setText("Bienvenido/USER");
        fondoazul.add(lblBienvenido, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 160, 190, 40));

        btnsalir.setBackground(new java.awt.Color(0, 102, 153));
        btnsalir.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnsalir.setForeground(new java.awt.Color(255, 255, 255));
        btnsalir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/cerrar_sesion.png"))); // NOI18N
        btnsalir.setText(" CERRAR  SESION");
        btnsalir.setToolTipText("");
        btnsalir.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 1, 0, 1, new java.awt.Color(0, 0, 0)));
        btnsalir.setBorderPainted(false);
        btnsalir.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnsalir.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnsalir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnsalirActionPerformed(evt);
            }
        });
        fondoazul.add(btnsalir, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 545, 210, 40));

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/LogoKUn60x60.png"))); // NOI18N
        jLabel6.setBorder(new javax.swing.border.MatteBorder(null));
        fondoazul.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(1020, 20, -1, -1));

        Home2.setBackground(new java.awt.Color(0, 102, 153));
        Home2.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        Home2.setForeground(new java.awt.Color(255, 255, 255));
        Home2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/hogar (1).png"))); // NOI18N
        Home2.setText("      INICIO");
        Home2.setBorder(null);
        Home2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Home2.setFocusPainted(false);
        Home2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        Home2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Home2ActionPerformed(evt);
            }
        });
        fondoazul.add(Home2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 220, 210, 40));

        jButton1.setBackground(new java.awt.Color(0, 102, 153));
        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Perfil_TuT.png"))); // NOI18N
        jButton1.setText("     PERFIL");
        jButton1.setToolTipText("");
        jButton1.setBorder(null);
        jButton1.setBorderPainted(false);
        jButton1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jButton1.setPreferredSize(new java.awt.Dimension(108, 30));
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        fondoazul.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 270, 210, 40));

        btnsolicitudes.setBackground(new java.awt.Color(0, 102, 153));
        btnsolicitudes.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        btnsolicitudes.setForeground(new java.awt.Color(255, 255, 255));
        btnsolicitudes.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Solicitudes_1.png"))); // NOI18N
        btnsolicitudes.setText("    SOLICITUDES");
        btnsolicitudes.setBorder(null);
        btnsolicitudes.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnsolicitudes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnsolicitudesActionPerformed(evt);
            }
        });
        fondoazul.add(btnsolicitudes, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 320, 210, 40));

        jButton4.setBackground(new java.awt.Color(0, 102, 153));
        jButton4.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jButton4.setForeground(new java.awt.Color(255, 255, 255));
        jButton4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Mis_Tutoria.png"))); // NOI18N
        jButton4.setText("    TUTORÍAS");
        jButton4.setBorder(null);
        jButton4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        fondoazul.add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 370, 210, 40));

        jButton5.setBackground(new java.awt.Color(0, 102, 153));
        jButton5.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jButton5.setForeground(new java.awt.Color(255, 255, 255));
        jButton5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Calificaciones.png"))); // NOI18N
        jButton5.setText("    DESEMPEÑO");
        jButton5.setBorder(null);
        jButton5.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        fondoazul.add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 420, 210, 40));

        jButton2.setBackground(new java.awt.Color(0, 102, 153));
        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/tendencia (1).png"))); // NOI18N
        jButton2.setText("    REPORTES");
        jButton2.setBorder(null);
        jButton2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        fondoazul.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 470, 210, 40));

        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("© KUNTUR @Desarrollo de Software @ TEC Azuay @A, B, J.");
        fondoazul.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 584, -1, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(fondoazul, javax.swing.GroupLayout.DEFAULT_SIZE, 1100, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(fondoazul, javax.swing.GroupLayout.DEFAULT_SIZE, 600, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void listaMateriasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_listaMateriasActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_listaMateriasActionPerformed

    private void btnsalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnsalirActionPerformed
        // TODO add your handling code here:
        Ventana_Inicio ventana = new Ventana_Inicio();
        this.dispose();
        ventana.setVisible(true);
    }//GEN-LAST:event_btnsalirActionPerformed

    private void btnRegresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegresarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnRegresarActionPerformed

    private void Home2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Home2ActionPerformed
        // TODO add your handling code here:
        Ventana_Inicio_Tutores ventana = new Ventana_Inicio_Tutores();
        this.dispose();
        ventana.setVisible(true);
    }//GEN-LAST:event_Home2ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        Ventana_Perfil_Tutores ventana = new Ventana_Perfil_Tutores();
        this.dispose();
        ventana.setVisible(true);
    }//GEN-LAST:event_jButton1ActionPerformed

    private void btnsolicitudesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnsolicitudesActionPerformed
        // TODO add your handling code here:
        Ventana_Mis_Solicitudes ventana = new Ventana_Mis_Solicitudes();
        this.dispose();
        ventana.setVisible(true);
    }//GEN-LAST:event_btnsolicitudesActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        // TODO add your handling code here:
        Ventana_Mis_Tutorias ventana = new Ventana_Mis_Tutorias();
        this.dispose();
        ventana.setVisible(true);
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        // TODO add your handling code here:
        Ventana_Desempeño_Tutores ventana = new Ventana_Desempeño_Tutores();
        this.dispose();
        ventana.setVisible(true);
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here:
        ReportesTUT ventana = new ReportesTUT();
        this.dispose();
        ventana.setVisible(true);
    }//GEN-LAST:event_jButton2ActionPerformed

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
            java.util.logging.Logger.getLogger(Ventana_Tutorias_Finalizadas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Ventana_Tutorias_Finalizadas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Ventana_Tutorias_Finalizadas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Ventana_Tutorias_Finalizadas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Ventana_Tutorias_Finalizadas().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Home2;
    private javax.swing.JButton btnRegresar;
    private javax.swing.JButton btnsalir;
    private javax.swing.JButton btnsolicitudes;
    private javax.swing.JPanel fondoazul;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel jlFormulario;
    private javax.swing.JLabel lblBienvenido;
    private javax.swing.JLabel lblBienvenido1;
    private javax.swing.JComboBox<String> listaMaterias;
    private javax.swing.JPanel panelblanco;
    private javax.swing.JLabel perfil;
    private javax.swing.JTable tablaTutorias;
    // End of variables declaration//GEN-END:variables

public void cargarMateriasEnComboBox() {
        ObjectContainer base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());

        try {
            // Consultar todas las materias en la base de datos
            String tutorNombreCompleto = tutorActual.getNombre().toUpperCase();
            ObjectSet<Asignaciones> materias = base.query(Asignaciones.class);

            // Limpiar el ComboBox antes de añadir nuevos elementos
            listaMaterias.removeAllItems();
            listaMaterias.addItem("SELECCIONE");

            // Rellenar el ComboBox solo con las materias asociadas al tutor
            for (Asignaciones materia : materias) {
                if (materia.getCodigoTutor().toUpperCase().equals(tutorNombreCompleto)) {
                    listaMaterias.addItem(materia.getCodigoMateria().toUpperCase().trim());
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            base.close();
        }
    }

    public void cargarTutoriasFinalizadas(String nombreTutor, String nombreMateria) {
        DefaultTableModel modelo = (DefaultTableModel) tablaTutorias.getModel();
        modelo.setRowCount(0); // Limpiar la tabla antes de actualizar

        String tutorNombreCompleto = tutorActual.getNombre().toUpperCase().trim();
        List<Tutoria> tutorias = new TutoriaCRUD().listarTutorias();
        System.out.println(tutorNombreCompleto);

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy"); // Definir el formato de fecha

        for (Tutoria t : tutorias) {
            // Filtrar solo por tutor y materia seleccionada y estado "FINALIZADA"
            if ("FINALIZADA".equals(t.getEstado()) && tutorNombreCompleto.equals(t.getNombretutor().toUpperCase().trim())
                    && nombreMateria.equals(t.getNombreMateria())) {

                String fechaFormateada = sdf.format(t.getHorario().getFecha()); // Convertir Date a String formateada

                modelo.addRow(new Object[]{
                    t.getIdTutoria(),
                    t.getListaEstudiantes(),
                    t.getNombreMateria(), // Materia de la tutoría
                    t.getTemaTuto(), // Tema de la tutoría
                    t.getNivelEducativo(),
                    fechaFormateada, // Fecha formateada
                    t.getHorario().getHoraInicio(), // Hora de inicio
                    t.getHorario().getHoraFin(), // Hora de fin
                    t.getEstado(), // Estado
                    t.getAsistencia() // Asistencia
                });
            }
        }

        modelo.fireTableDataChanged(); // Forzar la actualización
        tablaTutorias.repaint();
    }

    private void configurarComboBoxListener() {
        listaMaterias.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                String materiaSeleccionada = (String) listaMaterias.getSelectedItem();
                if (materiaSeleccionada != null && !materiaSeleccionada.equals("SELECCIONE")) {
                    cargarTutoriasFinalizadas(tutorActual.getNombre().toUpperCase(), materiaSeleccionada);
                }
            }
        });
    }
}