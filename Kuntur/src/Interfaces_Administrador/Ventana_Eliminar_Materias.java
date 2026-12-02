package Interfaces_Administrador;

import Interfaces_Inicio.Ventana_Inicio;
import com.db4o.Db4o;
import com.db4o.ObjectContainer;
import com.db4o.ObjectSet;
import controlador.AdminCRUD;
import controlador.AsignacionesCRUD;
import controlador.MateriasCRUD;
import java.awt.Color;
import javax.swing.JOptionPane;
import modelo.Admin;
import modelo.Materias;
import modelo.Sesion_Usuario;
import modelo.Tutor;

public class Ventana_Eliminar_Materias extends javax.swing.JFrame {

    private Admin adminActual;

  
    public Ventana_Eliminar_Materias() {
        adminActual = Sesion_Usuario.getAdminActual();
        System.out.println("Adminn actual: " + adminActual); // Para verificar si el objeto es nulo
        initComponents();
        //this.setSize(1100,600);
        this.setLayout(null);
        this.setResizable(false);
        this.setLocationRelativeTo(null);
        txtNombreUsuario.setText(adminActual.getNombre1().toUpperCase() + " " + adminActual.getApellido1().toUpperCase());
        cargarMateriasEnComboBox();
        txtCodigoMateria.setEditable(false);
        JCniveleducativo.setEnabled(false);
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jP1erFondo = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtNombreUsuario = new javax.swing.JTextField();
        jBSalir3 = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();
        jLBienvenida4 = new javax.swing.JLabel();
        lblcontraseña = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        ELIMINAR = new javax.swing.JButton();
        eliminar = new javax.swing.JButton();
        Nombre1 = new javax.swing.JLabel();
        Nombre3 = new javax.swing.JLabel();
        txtCodigoMateria = new javax.swing.JTextField();
        Nombre = new javax.swing.JLabel();
        JCniveleducativo = new javax.swing.JComboBox<>();
        JCnombreMateria = new javax.swing.JComboBox<>();
        Llenarcampos = new javax.swing.JButton();
        jBinicio = new javax.swing.JButton();
        jBtutores = new javax.swing.JButton();
        jBestudiantes = new javax.swing.JButton();
        jBmaterias = new javax.swing.JButton();
        jBasignaciones = new javax.swing.JButton();
        jBestadisticas = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setSize(new java.awt.Dimension(1100, 600));

        jP1erFondo.setBackground(new java.awt.Color(0, 153, 153));
        jP1erFondo.setPreferredSize(new java.awt.Dimension(1100, 600));
        jP1erFondo.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jP1erFondo.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 11, -1, -1));

        txtNombreUsuario.setEditable(false);
        txtNombreUsuario.setBackground(new java.awt.Color(0, 153, 153));
        txtNombreUsuario.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txtNombreUsuario.setForeground(new java.awt.Color(255, 255, 255));
        txtNombreUsuario.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtNombreUsuario.setBorder(null);
        txtNombreUsuario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNombreUsuarioActionPerformed(evt);
            }
        });
        jP1erFondo.add(txtNombreUsuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 80, 200, -1));

        jBSalir3.setBackground(new java.awt.Color(0, 200, 200));
        jBSalir3.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jBSalir3.setForeground(new java.awt.Color(255, 255, 255));
        jBSalir3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/cerrar_sesion.png"))); // NOI18N
        jBSalir3.setText("Cerrar Sesión");
        jBSalir3.setBorder(null);
        jBSalir3.setContentAreaFilled(false);
        jBSalir3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jBSalir3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jBSalir3MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jBSalir3MouseExited(evt);
            }
        });
        jBSalir3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBSalir3ActionPerformed(evt);
            }
        });
        jP1erFondo.add(jBSalir3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 530, 160, 39));

        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/LogoKUn60x60.png"))); // NOI18N
        jP1erFondo.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(1012, 14, -1, -1));

        jLBienvenida4.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLBienvenida4.setForeground(new java.awt.Color(255, 255, 255));
        jLBienvenida4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLBienvenida4.setText("Bienvenido");
        jP1erFondo.add(jLBienvenida4, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 35, 111, -1));

        lblcontraseña.setFont(new java.awt.Font("SansSerif", 1, 32)); // NOI18N
        lblcontraseña.setForeground(new java.awt.Color(255, 255, 255));
        lblcontraseña.setText("Eliminar Materia");
        jP1erFondo.add(lblcontraseña, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 30, -1, -1));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setPreferredSize(new java.awt.Dimension(850, 480));

        ELIMINAR.setBackground(new java.awt.Color(0, 153, 153));
        ELIMINAR.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        ELIMINAR.setForeground(new java.awt.Color(255, 255, 255));
        ELIMINAR.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/icons8-eliminar-25.png"))); // NOI18N
        ELIMINAR.setText("  ELIMINAR");
        ELIMINAR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ELIMINARActionPerformed(evt);
            }
        });

        eliminar.setBackground(new java.awt.Color(0, 153, 153));
        eliminar.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        eliminar.setForeground(new java.awt.Color(255, 255, 255));
        eliminar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/flecha1.png"))); // NOI18N
        eliminar.setText("  REGRESAR");
        eliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                eliminarActionPerformed(evt);
            }
        });

        Nombre1.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        Nombre1.setText("Nombre Materia:");

        Nombre3.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        Nombre3.setText("Nivel Educativo:");

        txtCodigoMateria.setEditable(false);
        txtCodigoMateria.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        txtCodigoMateria.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txtCodigoMateria.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCodigoMateriaActionPerformed(evt);
            }
        });

        Nombre.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        Nombre.setText("Código Materia:");

        JCniveleducativo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JCniveleducativoActionPerformed(evt);
            }
        });

        JCnombreMateria.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JCnombreMateriaActionPerformed(evt);
            }
        });

        Llenarcampos.setBackground(new java.awt.Color(0, 153, 153));
        Llenarcampos.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Llenarcampos.setForeground(new java.awt.Color(255, 255, 255));
        Llenarcampos.setText("Llenar los campos");
        Llenarcampos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LlenarcamposActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(248, 248, 248)
                .addComponent(Nombre)
                .addGap(18, 18, 18)
                .addComponent(txtCodigoMateria, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(248, 248, 248)
                .addComponent(Nombre1)
                .addGap(18, 18, 18)
                .addComponent(JCnombreMateria, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(Llenarcampos))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(245, 245, 245)
                .addComponent(Nombre3)
                .addGap(18, 18, 18)
                .addComponent(JCniveleducativo, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(79, 79, 79)
                .addComponent(eliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(332, 332, 332)
                .addComponent(ELIMINAR, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(115, 115, 115)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Nombre)
                    .addComponent(txtCodigoMateria, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(44, 44, 44)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(5, 5, 5)
                        .addComponent(Nombre1))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(JCnombreMateria, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(Llenarcampos))
                .addGap(37, 37, 37)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Nombre3)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(1, 1, 1)
                        .addComponent(JCniveleducativo, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(147, 147, 147)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(eliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ELIMINAR, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );

        jP1erFondo.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(234, 102, -1, -1));

        jBinicio.setBackground(new java.awt.Color(0, 153, 153));
        jBinicio.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jBinicio.setForeground(new java.awt.Color(255, 255, 255));
        jBinicio.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/hogar (1).png"))); // NOI18N
        jBinicio.setText("     INICIO");
        jBinicio.setBorder(null);
        jBinicio.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jBinicio.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        jBinicio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBinicioActionPerformed(evt);
            }
        });
        jP1erFondo.add(jBinicio, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 156, 130, 40));

        jBtutores.setBackground(new java.awt.Color(0, 153, 153));
        jBtutores.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jBtutores.setForeground(new java.awt.Color(255, 255, 255));
        jBtutores.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/profesor.png"))); // NOI18N
        jBtutores.setText("     TUTORES");
        jBtutores.setBorder(null);
        jBtutores.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jBtutores.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        jBtutores.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtutoresActionPerformed(evt);
            }
        });
        jP1erFondo.add(jBtutores, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 202, 200, 40));

        jBestudiantes.setBackground(new java.awt.Color(0, 153, 153));
        jBestudiantes.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jBestudiantes.setForeground(new java.awt.Color(255, 255, 255));
        jBestudiantes.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/estudiante.png"))); // NOI18N
        jBestudiantes.setText("     ESTUDIANTES");
        jBestudiantes.setBorder(null);
        jBestudiantes.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jBestudiantes.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        jBestudiantes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBestudiantesActionPerformed(evt);
            }
        });
        jP1erFondo.add(jBestudiantes, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 248, 200, 40));

        jBmaterias.setBackground(new java.awt.Color(0, 153, 153));
        jBmaterias.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jBmaterias.setForeground(new java.awt.Color(255, 255, 255));
        jBmaterias.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/icons8-books-30.png"))); // NOI18N
        jBmaterias.setText("     MATERIAS");
        jBmaterias.setBorder(null);
        jBmaterias.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jBmaterias.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        jBmaterias.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBmateriasActionPerformed(evt);
            }
        });
        jP1erFondo.add(jBmaterias, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 294, 200, 40));

        jBasignaciones.setBackground(new java.awt.Color(0, 153, 153));
        jBasignaciones.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jBasignaciones.setForeground(new java.awt.Color(255, 255, 255));
        jBasignaciones.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/asigna.png"))); // NOI18N
        jBasignaciones.setText("     ASIGNACIONES");
        jBasignaciones.setBorder(null);
        jBasignaciones.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jBasignaciones.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        jBasignaciones.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBasignacionesActionPerformed(evt);
            }
        });
        jP1erFondo.add(jBasignaciones, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 340, 200, 40));

        jBestadisticas.setBackground(new java.awt.Color(0, 153, 153));
        jBestadisticas.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jBestadisticas.setForeground(new java.awt.Color(255, 255, 255));
        jBestadisticas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/tendencia (1).png"))); // NOI18N
        jBestadisticas.setText("     ESTADÍSTICAS");
        jBestadisticas.setBorder(null);
        jBestadisticas.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jBestadisticas.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        jBestadisticas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBestadisticasActionPerformed(evt);
            }
        });
        jP1erFondo.add(jBestadisticas, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 386, 200, 40));

        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("© KUNTUR @Desarrollo de Software @ TEC Azuay @A, B, J.");
        jP1erFondo.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 585, -1, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jP1erFondo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jP1erFondo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtNombreUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNombreUsuarioActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNombreUsuarioActionPerformed

    private void jBSalir3MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jBSalir3MouseEntered
        jBSalir3.setForeground(new Color(230, 0, 0));
    }//GEN-LAST:event_jBSalir3MouseEntered

    private void jBSalir3MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jBSalir3MouseExited
        jBSalir3.setForeground(new Color(255, 255, 255));
    }//GEN-LAST:event_jBSalir3MouseExited

    private void jBSalir3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBSalir3ActionPerformed
        Ventana_Inicio ventana = new Ventana_Inicio();
        this.dispose();
        ventana.setVisible(true);
    }//GEN-LAST:event_jBSalir3ActionPerformed

    private void LlenarcamposActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LlenarcamposActionPerformed
        String nomMateria = (JCnombreMateria.getSelectedItem() != null) ? JCnombreMateria.getSelectedItem().toString() : "";

        if (nomMateria.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No existen materias", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        MateriasCRUD controlador = new MateriasCRUD();
        Materias mat = controlador.obtenerMateriaPorNombre(nomMateria);

        if (mat != null) {
            // Coloca el código de la materia en el campo de texto
            txtCodigoMateria.setText(mat.getIdmateria());
            txtCodigoMateria.setEditable(false); // Bloquear la edición del campo

            // Coloca el nivel
            JCniveleducativo.removeAllItems();
            JCniveleducativo.addItem(mat.getNivelEducativo());
            JCniveleducativo.setEnabled(false); // Bloquear la edición del campo
        } else {
            JOptionPane.showMessageDialog(null, "Materia no encontrada", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_LlenarcamposActionPerformed

    private void JCnombreMateriaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JCnombreMateriaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_JCnombreMateriaActionPerformed

    private void JCniveleducativoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JCniveleducativoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_JCniveleducativoActionPerformed

    private void txtCodigoMateriaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCodigoMateriaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCodigoMateriaActionPerformed

    private void eliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_eliminarActionPerformed

        Ventana_CRUD_Materias ventana = new Ventana_CRUD_Materias();
        this.dispose();
        ventana.setVisible(true);
    }//GEN-LAST:event_eliminarActionPerformed

    private void ELIMINARActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ELIMINARActionPerformed
        String cedula = txtCodigoMateria.getText().trim();

        // Verificar si la cédula está vacía
        if (cedula.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Por favor, haga click en el botón llenar campos.", "Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String nomMat = JCnombreMateria.getSelectedItem().toString().trim();
        if (nomMat.isBlank()) {
            JOptionPane.showMessageDialog(null, "Seleccione un nombre de materia o agregue uno.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String nomNE = JCniveleducativo.getSelectedItem().toString().trim();
        if (nomNE.isBlank()) {
            JOptionPane.showMessageDialog(null, "Seleccione un nivel educativo o agregue uno.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        AsignacionesCRUD ctrl = new AsignacionesCRUD();
        if (ctrl.buscarAsignacionPorNombre(nomMat) == 1) {
            JOptionPane.showMessageDialog(null, "No se puede eliminar la materia porque tiene asignaciones asociadas.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Confirmación antes de eliminar
        int confirmacion = JOptionPane.showConfirmDialog(null, "¿Está seguro de que desea eliminar esta materia?", "Confirmar eliminación", JOptionPane.YES_NO_OPTION);
        if (confirmacion == JOptionPane.YES_OPTION) {
            MateriasCRUD controlador = new MateriasCRUD();
            int resultado = controlador.eliminarMateria(cedula);

            if (resultado == 1) {
                JOptionPane.showMessageDialog(null, "Materia eliminada con éxito.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                cargarMateriasEnComboBox();
                txtCodigoMateria.setText("");
                JCniveleducativo.removeAllItems();
            } else {
                JOptionPane.showMessageDialog(null, "Error al eliminar la materia. Intente nuevamente.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(null, "La materia no fue eliminada.", "Advertencia", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_ELIMINARActionPerformed

    private void jBinicioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBinicioActionPerformed
        Vista_Administrador ventana = new Vista_Administrador();
        this.dispose();
        ventana.setVisible(true);
    }//GEN-LAST:event_jBinicioActionPerformed

    private void jBtutoresActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtutoresActionPerformed
        Ventana_CRUD_Tutores ventana = new Ventana_CRUD_Tutores();
        this.dispose();
        ventana.setVisible(true);
    }//GEN-LAST:event_jBtutoresActionPerformed

    private void jBestudiantesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBestudiantesActionPerformed
        Ventana_CRUD_Estudiantes ventana = new Ventana_CRUD_Estudiantes();
        this.dispose();
        ventana.setVisible(true);
    }//GEN-LAST:event_jBestudiantesActionPerformed

    private void jBmateriasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBmateriasActionPerformed
        Ventana_CRUD_Materias ventana = new Ventana_CRUD_Materias();
        this.dispose();
        ventana.setVisible(true);
    }//GEN-LAST:event_jBmateriasActionPerformed

    private void jBasignacionesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBasignacionesActionPerformed
        Ventana_CRUD_Asignaciones ventana = new Ventana_CRUD_Asignaciones();
        ventana.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jBasignacionesActionPerformed

    private void jBestadisticasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBestadisticasActionPerformed
        Ventana_Graficos_ESTyTUT nuevaVentana = new Ventana_Graficos_ESTyTUT();
        nuevaVentana.setVisible(true);
    }//GEN-LAST:event_jBestadisticasActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Ventana_Eliminar_Materias().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton ELIMINAR;
    private javax.swing.JComboBox<String> JCniveleducativo;
    private javax.swing.JComboBox<String> JCnombreMateria;
    private javax.swing.JButton Llenarcampos;
    private javax.swing.JLabel Nombre;
    private javax.swing.JLabel Nombre1;
    private javax.swing.JLabel Nombre3;
    private javax.swing.JButton eliminar;
    private javax.swing.JButton jBSalir3;
    private javax.swing.JButton jBasignaciones;
    private javax.swing.JButton jBestadisticas;
    private javax.swing.JButton jBestudiantes;
    private javax.swing.JButton jBinicio;
    private javax.swing.JButton jBmaterias;
    private javax.swing.JButton jBtutores;
    private javax.swing.JLabel jLBienvenida4;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jP1erFondo;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblcontraseña;
    private javax.swing.JTextField txtCodigoMateria;
    private javax.swing.JTextField txtNombreUsuario;
    // End of variables declaration//GEN-END:variables

    public void cargarMateriasEnComboBox() {
        ObjectContainer base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());

        try {
            // Consultar todas las categorías en la base de datos
            ObjectSet<Materias> categorias = base.query(Materias.class);

            // Limpiar el ComboBox antes de añadir nuevos elementos
            JCnombreMateria.removeAllItems();

            // Rellenar el ComboBox con las descripciones de las categorías
            for (Materias cat : categorias) {
                JCnombreMateria.addItem(cat.getNombremateria());
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            base.close();
        }
    }
}
