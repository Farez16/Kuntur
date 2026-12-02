package Interfaces_Inicio;

import Interfaces_Administrador.Vista_Administrador;
import Interfaces_Estudiantes.Ventana_Inicio_Estudiantes;
import Interfaces_Tutores.Ventana_Inicio_Tutores;
import controlador.AdminCRUD;
import controlador.EstudianteCRUD;
import controlador.TutoresCRUD;
import javax.swing.JOptionPane;
import modelo.Admin;
import modelo.Estudiante;
import modelo.Sesion_Usuario;
import modelo.Tutor;

public class Ventana_Login extends javax.swing.JFrame {

    public Ventana_Login() {
        initComponents();
        this.setLocationRelativeTo(null);
        this.setResizable(false);
    }

    public int ingreso(String cedula) {
        AdminCRUD admin = new AdminCRUD();
        EstudianteCRUD estudiante = new EstudianteCRUD();
        TutoresCRUD tutor = new TutoresCRUD();

        // Usar el parámetro cedula en lugar de txtUsuario.getText()
        if (admin.comprobarAdmin(cedula) == 1) {
            return 1;  // Usuario es administrador
        } else if (tutor.comprobarTutor(cedula) == 1) {
            return 2;  // Usuario es tutor
        } else if (estudiante.comprobarEstudiante(cedula) == 1) {
            return 3;  // Usuario es estudiante
        }
        return 0;  // Usuario no encontrado
    }

    private Estudiante obtenerEstudianteActual(String cedula) {
        EstudianteCRUD controladorEstu = new EstudianteCRUD();
        return controladorEstu.obtenerEstudiantePorCedula(cedula);  // Utilizamos el método de tu CRUD
    }

    private Tutor obtenerTutorActual(String cedula) {
        TutoresCRUD controladorEstu = new TutoresCRUD();
        return controladorEstu.obtenerTutorPorCedula(cedula);  // Utilizamos el método de tu CRUD
    }

    private Admin obtenerAdminActual(String cedula) {
        AdminCRUD controladoadmin = new AdminCRUD();
        return controladoadmin.obtenerAdminPorCedula(cedula);  // Utilizamos el método de tu CRUD
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel4 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jBIniciarSesion = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLUsuario = new javax.swing.JLabel();
        txtUsuario = new javax.swing.JTextField();
        jLPassowrd = new javax.swing.JLabel();
        txtPassword = new javax.swing.JPasswordField();
        jButton3 = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();

        jLabel4.setText("jLabel4");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jBIniciarSesion.setBackground(new java.awt.Color(0, 153, 153));
        jBIniciarSesion.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jBIniciarSesion.setForeground(new java.awt.Color(255, 255, 255));
        jBIniciarSesion.setText("Ingresar");
        jBIniciarSesion.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jBIniciarSesion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBIniciarSesionActionPerformed(evt);
            }
        });
        jPanel1.add(jBIniciarSesion, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 350, 100, 30));

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/ojo_contra.png"))); // NOI18N
        jLabel5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                jLabel5MousePressed(evt);
            }
        });
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 280, 30, 30));

        jLabel1.setBackground(new java.awt.Color(0, 0, 0));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 30)); // NOI18N
        jLabel1.setText("Inicio de Sesión");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 70, 230, 30));

        jLUsuario.setBackground(new java.awt.Color(0, 171, 151));
        jLUsuario.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLUsuario.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/usuario.png"))); // NOI18N
        jLUsuario.setText("Usuario:");
        jPanel1.add(jLUsuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 150, -1, 26));

        txtUsuario.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        txtUsuario.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txtUsuario.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                txtUsuarioMouseClicked(evt);
            }
        });
        txtUsuario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtUsuarioActionPerformed(evt);
            }
        });
        jPanel1.add(txtUsuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 180, 270, 20));

        jLPassowrd.setBackground(new java.awt.Color(0, 171, 151));
        jLPassowrd.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLPassowrd.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/candado.png"))); // NOI18N
        jLPassowrd.setText("Contraseña:");
        jPanel1.add(jLPassowrd, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 250, -1, -1));

        txtPassword.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        txtPassword.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txtPassword.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                txtPasswordMouseClicked(evt);
            }
        });
        txtPassword.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtPasswordActionPerformed(evt);
            }
        });
        jPanel1.add(txtPassword, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 280, 270, -1));

        jButton3.setBackground(new java.awt.Color(0, 153, 153));
        jButton3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton3.setForeground(new java.awt.Color(255, 255, 255));
        jButton3.setText("Regresar");
        jButton3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 350, 100, 30));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Logo.png"))); // NOI18N
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 180, -1, -1));

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/fondo_login.jpg"))); // NOI18N
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 0, 330, 440));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtUsuarioMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtUsuarioMouseClicked


    }//GEN-LAST:event_txtUsuarioMouseClicked

    private void txtPasswordMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtPasswordMouseClicked

    }//GEN-LAST:event_txtPasswordMouseClicked

    private void jBIniciarSesionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBIniciarSesionActionPerformed
        AdminCRUD controladorAdmin = new AdminCRUD();
        EstudianteCRUD controladorEstu = new EstudianteCRUD();

        // Obtener la cédula ingresada
        String usuario = txtUsuario.getText().trim();

        // Verificar si el usuario ingresó una cédula
        if (usuario.isEmpty()) {
            JOptionPane.showMessageDialog(null, "⚠ Error: Debes ingresar una cédula.");
            return;
        }

        int numero = ingreso(usuario); // Verificamos el tipo de usuario
        String password = controladorAdmin.obtenerPasswordPorCedula(usuario); // Obtener la contraseña del admin si es el caso

        // Si es un administrador
        if (numero == 1) {
            Admin adminActual = controladorAdmin.obtenerAdminPorCedula(usuario);
            if (adminActual != null) {
                if (modelo.Contrasenas.verificar(txtPassword.getText(), adminActual.getPassword())) {
                    datos.MigrarContrasenas.migrarUsuario(Admin.class, usuario, txtPassword.getText());
                    Sesion_Usuario.setAdminActual(adminActual);
                    JOptionPane.showMessageDialog(null, "Sesión iniciada correctamente.");

                    Vista_Administrador vista = new Vista_Administrador();
                    this.dispose();
                    vista.setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(null, "⚠ Error. Contraseña incorrecta.");
                }
            } else {
                JOptionPane.showMessageDialog(null, "⚠ Error. El estudiante no está registrado.");
            }
        } // Si es un tutor
        else if (numero == 2) {
            TutoresCRUD controladorTutor = new TutoresCRUD();
            Tutor tutorActual = controladorTutor.obtenerTutorPorCedula(usuario);

            if (tutorActual != null && modelo.Contrasenas.verificar(txtPassword.getText(), tutorActual.getPassword())) {
                datos.MigrarContrasenas.migrarUsuario(Tutor.class, usuario, txtPassword.getText());
                Sesion_Usuario.setTutorActual(tutorActual);
                JOptionPane.showMessageDialog(null, "Sesión iniciada correctamente.");

                // Forzar carga de imagen desde BD
                Tutor tutorActualizado = controladorTutor.obtenerTutorPorCedula(usuario);
                Sesion_Usuario.setTutorActual(tutorActualizado);

                Ventana_Inicio_Tutores ventana = new Ventana_Inicio_Tutores();
                this.dispose();
                ventana.setSize(1100, 600);
                ventana.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(null, "⚠ Error. Contraseña incorrecta o tutor no registrado.");
            }
        } else if (numero == 3) {
            Estudiante estudianteActual = controladorEstu.obtenerEstudiantePorCedula(usuario);

            // Verificar si el estudiante existe
            if (estudianteActual != null) {
                // Validar si la contraseña es correcta
                if (modelo.Contrasenas.verificar(txtPassword.getText(), estudianteActual.getPassword())) {
                    datos.MigrarContrasenas.migrarUsuario(Estudiante.class, usuario, txtPassword.getText());

                    // Guardar el estudiante en la sesión
                    Sesion_Usuario.setEstudianteActual(estudianteActual);
                    JOptionPane.showMessageDialog(null, "Sesión iniciada correctamente.");

                    Ventana_Inicio_Estudiantes ventanaEstudiantes = new Ventana_Inicio_Estudiantes();
                    this.dispose();
                    ventanaEstudiantes.setSize(1100, 600);
                    ventanaEstudiantes.setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(null, "⚠ Error. Contraseña incorrecta.");
                }
            } else {
                JOptionPane.showMessageDialog(null, "⚠ Error. El estudiante no está registrado.");
            }
        } // Si el usuario no existe en la base de datos
        else {
            JOptionPane.showMessageDialog(null, "⚠ Error al iniciar sesión. El usuario no está registrado.");
        }

    }//GEN-LAST:event_jBIniciarSesionActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        Ventana_Inicio ventanaPrincipal = new Ventana_Inicio();
        this.dispose();
        ventanaPrincipal.setVisible(true);
    }//GEN-LAST:event_jButton3ActionPerformed

    private void txtUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtUsuarioActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtUsuarioActionPerformed

    private void txtPasswordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPasswordActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtPasswordActionPerformed

    private void jLabel5MousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel5MousePressed
        if (txtPassword.getEchoChar() == '\u0000') {
            txtPassword.setEchoChar('*');  // Ocultar las letras
        } else {
            txtPassword.setEchoChar((char) 0);  // Mostrar las letras
        }
    }//GEN-LAST:event_jLabel5MousePressed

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
            java.util.logging.Logger.getLogger(Ventana_Login.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Ventana_Login.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Ventana_Login.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Ventana_Login.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Ventana_Login().setVisible(true);
            }
        });
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jBIniciarSesion;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLPassowrd;
    private javax.swing.JLabel jLUsuario;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPasswordField txtPassword;
    private javax.swing.JTextField txtUsuario;
    // End of variables declaration//GEN-END:variables
}
