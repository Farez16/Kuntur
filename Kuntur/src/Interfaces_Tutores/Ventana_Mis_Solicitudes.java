package Interfaces_Tutores;

import Interfaces_Inicio.Ventana_Inicio;
import java.awt.Image;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import modelo.Sesion_Usuario;
import modelo.Tutor;
import controlador.TutoriaCRUD;
import java.awt.Color;
import java.awt.Component;
import java.text.SimpleDateFormat;
import java.util.List;
import javax.swing.table.DefaultTableModel;
import modelo.Tutoria;
import javax.swing.JTable; // Importa JTable
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableCellRenderer;

public class Ventana_Mis_Solicitudes extends javax.swing.JFrame {

    private Tutor tutorActual;
    private List<Tutoria> listaTutorias;

    public Ventana_Mis_Solicitudes() {
        tutorActual = Sesion_Usuario.getTutorActual();
        System.out.println("Tutor actual: " + tutorActual);
        initComponents();
        this.setLocationRelativeTo(null);
        this.setResizable(false);

        lblBienvenido.setText(tutorActual.getNombre1().toUpperCase() + " " + tutorActual.getApellido1().toUpperCase());
        llenarTablaSolicitudes();
        cargarImagenPerfil();
    }

    private void llenarTablaSolicitudes() {
        TutoriaCRUD controlador = new TutoriaCRUD();
        listaTutorias = controlador.listarTutorias();

        String[] columnas = {"Id", "Nombre", "Materia", "Tema", "Fecha", "Hora Inicio", "Hora Fin", "Nivel Educativo", "Estado"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        // Obtener el nombre completo del tutor actual
        String nombreTutorActual = tutorActual.getNombre();
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        for (Tutoria t : listaTutorias) {
            // Compara el nombre del tutor en la tutoria con el tutor actual
            if (t.getNombretutor() != null && t.getNombretutor().equalsIgnoreCase(nombreTutorActual)) {
                // Solo agregar la fila si el estado es "PENDIENTE"
                if ("PENDIENTE".equalsIgnoreCase(t.getEstado())) {
                    String fechaFormateada = sdf.format(t.getHorario().getFecha()); // Convertir Date a String formateada
                    Object[] fila = {
                        t.getIdTutoria(),
                        t.getListaEstudiantes(),
                        t.getNombreMateria(),
                        t.getTemaTuto(),
                        fechaFormateada,
                        t.getHorario().getHoraInicio(),
                        t.getHorario().getHoraFin(),
                        t.getNivelEducativo(),
                        t.getEstado()
                    };
                    modelo.addRow(fila);
                }
            }
        }
        tablasolicitudes.setModel(modelo);

        // Ocultar la primera columna (la del ID)
        tablasolicitudes.getColumnModel().getColumn(0).setWidth(0);
        tablasolicitudes.getColumnModel().getColumn(0).setMinWidth(0);
        tablasolicitudes.getColumnModel().getColumn(0).setMaxWidth(0);

        tablasolicitudes.setDefaultRenderer(Object.class, new MiRenderizador());
        tablasolicitudes.setDefaultEditor(Object.class, null);  // Deshabilitar la edición
        tablasolicitudes.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tablasolicitudes.getTableHeader().setReorderingAllowed(false);
    }

    private class MiRenderizador extends DefaultTableCellRenderer {

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
            Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

            if (isSelected) {
                c.setBackground(Color.GREEN);
            } else {
                c.setBackground(Color.WHITE);
            }

            return c;
        }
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
        jScrollPane2 = new javax.swing.JScrollPane();
        tablasolicitudes = new javax.swing.JTable();
        btnaceptar = new javax.swing.JButton();
        btnrechazar = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        btnRegresar = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        perfil = new javax.swing.JLabel();
        btnsalir = new javax.swing.JButton();
        lblBienvenido = new javax.swing.JLabel();
        lblBienvenido1 = new javax.swing.JLabel();
        jlFormulario = new javax.swing.JLabel();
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
        panelblanco.setBorder(new javax.swing.border.MatteBorder(null));
        panelblanco.setPreferredSize(new java.awt.Dimension(800, 450));
        panelblanco.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        tablasolicitudes.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane2.setViewportView(tablasolicitudes);

        panelblanco.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 50, 830, 219));

        btnaceptar.setBackground(new java.awt.Color(0, 102, 153));
        btnaceptar.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        btnaceptar.setForeground(new java.awt.Color(255, 255, 255));
        btnaceptar.setText("ACEPTAR");
        btnaceptar.setBorderPainted(false);
        btnaceptar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnaceptarMouseClicked(evt);
            }
        });
        btnaceptar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnaceptarActionPerformed(evt);
            }
        });
        panelblanco.add(btnaceptar, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 310, 120, 40));

        btnrechazar.setBackground(new java.awt.Color(0, 102, 153));
        btnrechazar.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        btnrechazar.setForeground(new java.awt.Color(255, 255, 255));
        btnrechazar.setText("RECHAZAR");
        btnrechazar.setToolTipText("LLene el campo de descripcion");
        btnrechazar.setBorderPainted(false);
        btnrechazar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnrechazarActionPerformed(evt);
            }
        });
        panelblanco.add(btnrechazar, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 310, 120, 40));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel2.setText("Seleccione una fila para aceptar o rechazar una tutoria");
        panelblanco.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 270, -1, -1));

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
        panelblanco.add(btnRegresar, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 430, 50, 40));

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/rechazar.png"))); // NOI18N
        panelblanco.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 360, -1, -1));

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/aceptar.png"))); // NOI18N
        panelblanco.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 360, 80, 80));

        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/condorIcono.png"))); // NOI18N
        panelblanco.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(790, 10, -1, -1));

        fondoazul.add(panelblanco, new org.netbeans.lib.awtextra.AbsoluteConstraints(235, 105, 850, 480));
        fondoazul.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(166, 11, -1, -1));
        fondoazul.add(perfil, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 60, 100, 100));

        btnsalir.setBackground(new java.awt.Color(0, 102, 153));
        btnsalir.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnsalir.setForeground(new java.awt.Color(255, 255, 255));
        btnsalir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/cerrar_sesion.png"))); // NOI18N
        btnsalir.setText(" CERRAR  SESION");
        btnsalir.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 1, 0, 1, new java.awt.Color(0, 0, 0)));
        btnsalir.setBorderPainted(false);
        btnsalir.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnsalir.setHideActionText(true);
        btnsalir.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnsalir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnsalirActionPerformed(evt);
            }
        });
        fondoazul.add(btnsalir, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 545, 210, 40));

        lblBienvenido.setBackground(new java.awt.Color(0, 102, 153));
        lblBienvenido.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
        lblBienvenido.setForeground(new java.awt.Color(255, 255, 255));
        lblBienvenido.setText("Bienvenido/USER");
        fondoazul.add(lblBienvenido, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 160, 190, 40));

        lblBienvenido1.setBackground(new java.awt.Color(0, 102, 153));
        lblBienvenido1.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
        lblBienvenido1.setForeground(new java.awt.Color(255, 255, 255));
        lblBienvenido1.setText("Bienvenido");
        fondoazul.add(lblBienvenido1, new org.netbeans.lib.awtextra.AbsoluteConstraints(61, 0, 90, 40));

        jlFormulario.setFont(new java.awt.Font("Segoe UI", 1, 32)); // NOI18N
        jlFormulario.setForeground(new java.awt.Color(255, 255, 255));
        jlFormulario.setText("Solicitudes de Tutorias");
        fondoazul.add(jlFormulario, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 30, -1, -1));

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

    private void btnsalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnsalirActionPerformed
        // TODO add your handling code here:
        Ventana_Inicio ventana = new Ventana_Inicio();
        this.dispose();
        ventana.setVisible(true);
    }//GEN-LAST:event_btnsalirActionPerformed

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

    private void btnRegresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegresarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnRegresarActionPerformed

    private void btnrechazarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnrechazarActionPerformed

        int filaSeleccionada = tablasolicitudes.getSelectedRow();

        if (filaSeleccionada != -1) {
            DefaultTableModel modelo = (DefaultTableModel) tablasolicitudes.getModel();

            // Obtener el ID de la tutoría desde la primera columna (en la fila seleccionada)
            String idTutoria = modelo.getValueAt(filaSeleccionada, 0).toString();

            // Buscar la tutoría con el ID en la base de datos
            TutoriaCRUD controlador = new TutoriaCRUD();
            Tutoria tutoriaEncontrada = controlador.obtenerTutoriaPorId(idTutoria);

            if (tutoriaEncontrada != null) {
                // Mostrar un cuadro de texto para ingresar la razón del rechazo
                String descripcionRechazo = JOptionPane.showInputDialog(this, "Ingresa la razón para rechazar la tutoría:", "Motivo de rechazo", JOptionPane.WARNING_MESSAGE);

                // Verificar si la descripción está vacía
                if (descripcionRechazo == null || descripcionRechazo.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Es necesario ingresar una descripción para rechazar la tutoría.", "Error", JOptionPane.ERROR_MESSAGE);
                    return; // No continuar con el rechazo si la descripción está vacía
                }

                // Cambiar el estado de la tutoría a "Rechazada"
                tutoriaEncontrada.setEstado("RECHAZADA");
                tutoriaEncontrada.setDescripcion(descripcionRechazo);  // Suponiendo que tienes un método para agregar la descripción

                // Actualizar la tutoría en la base de datos
                boolean actualizado = controlador.actualizarEstadoTutoria(tutoriaEncontrada);

                if (actualizado) {
                    // Eliminar la fila del JTable
                    modelo.removeRow(filaSeleccionada);
                    JOptionPane.showMessageDialog(this, "Tutoría rechazada.");
                } else {
                    JOptionPane.showMessageDialog(this, "Error al rechazar la tutoría.");
                }
            } else {
                JOptionPane.showMessageDialog(this, "No se encontró la tutoría seleccionada.");
            }
        } else {
            JOptionPane.showMessageDialog(this, "Por favor, selecciona una tutoría.");
        }
    }//GEN-LAST:event_btnrechazarActionPerformed

    private void btnaceptarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnaceptarActionPerformed

        int filaSeleccionada = tablasolicitudes.getSelectedRow();

        if (filaSeleccionada != -1) {
            DefaultTableModel modelo = (DefaultTableModel) tablasolicitudes.getModel();

            // Obtener el ID de la tutoría desde la primera columna (en la fila seleccionada)
            String idTutoria = modelo.getValueAt(filaSeleccionada, 0).toString();

            // Buscar la tutoría con el ID en la base de datos
            TutoriaCRUD controlador = new TutoriaCRUD();
            Tutoria tutoriaEncontrada = controlador.obtenerTutoriaPorId(idTutoria);

            if (tutoriaEncontrada != null) {
                // Cambiar el estado de la tutoría a "Aceptada"
                tutoriaEncontrada.setEstado("ACEPTADA");

                // Actualizar la tutoría en la base de datos
                boolean actualizado = controlador.actualizarEstadoTutoria(tutoriaEncontrada);

                if (actualizado) {
                    // Eliminar la fila del JTable
                    modelo.removeRow(filaSeleccionada);
                    JOptionPane.showMessageDialog(this, "Tutoría aceptada. Revise su lista.");
                } else {
                    JOptionPane.showMessageDialog(this, "Error al aceptar la tutoría.");
                }
            } else {
                JOptionPane.showMessageDialog(this, "No se encontró la tutoría seleccionada.");
            }
        } else {
            JOptionPane.showMessageDialog(this, "Por favor, selecciona una tutoría.");
        }


    }//GEN-LAST:event_btnaceptarActionPerformed
                                        
        
    private void btnaceptarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnaceptarMouseClicked

    }//GEN-LAST:event_btnaceptarMouseClicked

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Ventana_Mis_Solicitudes().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Home2;
    private javax.swing.JButton btnRegresar;
    private javax.swing.JButton btnaceptar;
    private javax.swing.JButton btnrechazar;
    private javax.swing.JButton btnsalir;
    private javax.swing.JButton btnsolicitudes;
    private javax.swing.JPanel fondoazul;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel jlFormulario;
    private javax.swing.JLabel lblBienvenido;
    private javax.swing.JLabel lblBienvenido1;
    private javax.swing.JPanel panelblanco;
    private javax.swing.JLabel perfil;
    private javax.swing.JTable tablasolicitudes;
    // End of variables declaration//GEN-END:variables
}
