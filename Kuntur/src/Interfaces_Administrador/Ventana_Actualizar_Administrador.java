package Interfaces_Administrador;

import Interfaces_Inicio.Ventana_Inicio;
import Interfaces_Inicio.Ventana_Inicio;
import com.db4o.Db4o;
import com.db4o.ObjectContainer;
import com.db4o.ObjectSet;
import controlador.AdminCRUD;
import controlador.MateriasCRUD;
import java.awt.Color;
import javax.swing.JOptionPane;
import modelo.Admin;
import modelo.Materias;
import modelo.Sesion_Usuario;
import modelo.Tutor;
import modelo.Validaciones;

public class Ventana_Actualizar_Administrador extends javax.swing.JFrame {

    private Admin adminActual;

    public Ventana_Actualizar_Administrador() {
        adminActual = Sesion_Usuario.getAdminActual();
        System.out.println("Adminn actual: " + adminActual); // Para verificar si el objeto es nulo
        initComponents();
        //this.setSize(1100,600);
        this.setResizable(false);
        this.setLayout(null);
        this.setLocationRelativeTo(null);
        txtNombreUsuario.setText(adminActual.getNombre1().toUpperCase() + " " + adminActual.getApellido1().toUpperCase());

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jP1erFondo = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtNombreUsuario = new javax.swing.JTextField();
        jBSalir = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLBienvenida1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jlCedula1 = new javax.swing.JLabel();
        txtcedula = new javax.swing.JTextField();
        jlpNnombre1 = new javax.swing.JLabel();
        txtApellido1 = new javax.swing.JTextField();
        jlsNombre1 = new javax.swing.JLabel();
        txtApellido2 = new javax.swing.JTextField();
        jlpApellido1 = new javax.swing.JLabel();
        txtNombre1 = new javax.swing.JTextField();
        jlsApellido1 = new javax.swing.JLabel();
        txtNombre2 = new javax.swing.JTextField();
        jlSexo1 = new javax.swing.JLabel();
        jlCorreo1 = new javax.swing.JLabel();
        jBRegresar = new javax.swing.JButton();
        jlEdad1 = new javax.swing.JLabel();
        txtCodigoUnico = new javax.swing.JTextField();
        txtCorreo = new javax.swing.JTextField();
        jlTelefono1 = new javax.swing.JLabel();
        listaProvincia = new javax.swing.JComboBox<>();
        jlProvincia1 = new javax.swing.JLabel();
        jbGuardar = new javax.swing.JButton();
        jlCodigoUnico1 = new javax.swing.JLabel();
        txtTelefono = new javax.swing.JTextField();
        listaSexo = new javax.swing.JComboBox<>();
        jsEdad = new javax.swing.JSpinner();
        jbBuscar1 = new javax.swing.JButton();
        jlFormulario = new javax.swing.JLabel();
        jBinicio2 = new javax.swing.JButton();
        jBtutores = new javax.swing.JButton();
        jBestudiantes = new javax.swing.JButton();
        jBmaterias = new javax.swing.JButton();
        jBasignaciones = new javax.swing.JButton();
        jBestadisticas = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();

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

        jBSalir.setBackground(new java.awt.Color(0, 200, 200));
        jBSalir.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jBSalir.setForeground(new java.awt.Color(255, 255, 255));
        jBSalir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/cerrar_sesion.png"))); // NOI18N
        jBSalir.setText("Cerrar Sesion");
        jBSalir.setBorder(null);
        jBSalir.setContentAreaFilled(false);
        jBSalir.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jBSalir.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jBSalirMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jBSalirMouseExited(evt);
            }
        });
        jBSalir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBSalirActionPerformed(evt);
            }
        });
        jP1erFondo.add(jBSalir, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 530, 160, 39));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/LogoKUn60x60.png"))); // NOI18N
        jP1erFondo.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(1021, 14, -1, -1));

        jLBienvenida1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLBienvenida1.setForeground(new java.awt.Color(255, 255, 255));
        jLBienvenida1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLBienvenida1.setText("Bienvenido");
        jP1erFondo.add(jLBienvenida1, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 35, 111, -1));

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setForeground(new java.awt.Color(255, 255, 255));
        jPanel2.setPreferredSize(new java.awt.Dimension(850, 480));

        jlCedula1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jlCedula1.setText("Cedula:");

        txtcedula.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtcedula.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txtcedula.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtcedulaActionPerformed(evt);
            }
        });

        jlpNnombre1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jlpNnombre1.setText("Primer Nombre:");

        txtApellido1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtApellido1.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txtApellido1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtApellido1ActionPerformed(evt);
            }
        });

        jlsNombre1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jlsNombre1.setText("Segundo Nombre:");

        txtApellido2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtApellido2.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txtApellido2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtApellido2ActionPerformed(evt);
            }
        });

        jlpApellido1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jlpApellido1.setText("Primer Apellido:");

        txtNombre1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtNombre1.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txtNombre1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNombre1ActionPerformed(evt);
            }
        });

        jlsApellido1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jlsApellido1.setText("Segundo Apellido:");

        txtNombre2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtNombre2.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txtNombre2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNombre2ActionPerformed(evt);
            }
        });

        jlSexo1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jlSexo1.setText("Sexo:");

        jlCorreo1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jlCorreo1.setText("Correo:");

        jBRegresar.setBackground(new java.awt.Color(0, 153, 153));
        jBRegresar.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jBRegresar.setForeground(new java.awt.Color(255, 255, 255));
        jBRegresar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/flecha1.png"))); // NOI18N
        jBRegresar.setText("REGRESAR");
        jBRegresar.setAlignmentY(0.2F);
        jBRegresar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jBRegresar.setPreferredSize(new java.awt.Dimension(179, 33));
        jBRegresar.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                jBRegresarMouseMoved(evt);
            }
        });
        jBRegresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBRegresarActionPerformed(evt);
            }
        });

        jlEdad1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jlEdad1.setText("Edad: ");

        txtCodigoUnico.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtCodigoUnico.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txtCodigoUnico.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCodigoUnicoActionPerformed(evt);
            }
        });

        txtCorreo.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtCorreo.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txtCorreo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCorreoActionPerformed(evt);
            }
        });

        jlTelefono1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jlTelefono1.setText("Telefono: ");

        listaProvincia.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        listaProvincia.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-Seleccione", "Azuay", "Bolívar", "Cañar", "Carchi", "Chimborazo", "Cotopaxi", "El Oro", "Esmeraldas", "Galápagos", "Guayas", "Imbabura", "Loja", "Los Ríos", "Manabí", "Morona Santiago", "Napo", "Orellana", "Pastaza", "Pichincha", "Santa Elena", "Santo Domingo de los Tsáchilas", "Sucumbíos", "Tungurahua", "Zamora Chinchipe" }));
        listaProvincia.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                listaProvinciaActionPerformed(evt);
            }
        });

        jlProvincia1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jlProvincia1.setText("Provincia:");

        jbGuardar.setBackground(new java.awt.Color(0, 153, 153));
        jbGuardar.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jbGuardar.setForeground(new java.awt.Color(255, 255, 255));
        jbGuardar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/icons8-guardar-25.png"))); // NOI18N
        jbGuardar.setText("  GUARDAR");
        jbGuardar.setAlignmentY(0.2F);
        jbGuardar.setPreferredSize(new java.awt.Dimension(179, 33));
        jbGuardar.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                jbGuardarMouseMoved(evt);
            }
        });
        jbGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbGuardarActionPerformed(evt);
            }
        });

        jlCodigoUnico1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jlCodigoUnico1.setText("Contraseña:");

        txtTelefono.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtTelefono.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txtTelefono.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTelefonoActionPerformed(evt);
            }
        });

        listaSexo.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        listaSexo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-Seleccione", "Masculino", "Femenino" }));
        listaSexo.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        listaSexo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                listaSexoActionPerformed(evt);
            }
        });

        jsEdad.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jsEdad.setModel(new javax.swing.SpinnerNumberModel(18, 18, 100, 1));

        jbBuscar1.setBackground(new java.awt.Color(0, 153, 153));
        jbBuscar1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jbBuscar1.setForeground(new java.awt.Color(255, 255, 255));
        jbBuscar1.setText("Buscar");
        jbBuscar1.setAlignmentY(0.2F);
        jbBuscar1.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                jbBuscarMouseMoved(evt);
            }
        });
        jbBuscar1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbBuscarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(113, 113, 113)
                .addComponent(jlCedula1)
                .addGap(4, 4, 4)
                .addComponent(txtcedula, javax.swing.GroupLayout.PREFERRED_SIZE, 173, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(jbBuscar1)
                .addGap(53, 53, 53)
                .addComponent(jlCorreo1)
                .addGap(4, 4, 4)
                .addComponent(txtCorreo, javax.swing.GroupLayout.PREFERRED_SIZE, 173, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(53, 53, 53)
                .addComponent(jlpNnombre1)
                .addGap(4, 4, 4)
                .addComponent(txtNombre1, javax.swing.GroupLayout.PREFERRED_SIZE, 173, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(146, 146, 146)
                .addComponent(jlEdad1)
                .addGap(4, 4, 4)
                .addComponent(jsEdad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addComponent(jlsNombre1)
                .addGap(4, 4, 4)
                .addComponent(txtNombre2, javax.swing.GroupLayout.PREFERRED_SIZE, 173, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(120, 120, 120)
                .addComponent(jlTelefono1)
                .addGap(4, 4, 4)
                .addComponent(txtTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, 173, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(52, 52, 52)
                .addComponent(jlpApellido1)
                .addGap(4, 4, 4)
                .addComponent(txtApellido1, javax.swing.GroupLayout.PREFERRED_SIZE, 173, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(120, 120, 120)
                .addComponent(jlProvincia1)
                .addGap(4, 4, 4)
                .addComponent(listaProvincia, javax.swing.GroupLayout.PREFERRED_SIZE, 176, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(39, 39, 39)
                .addComponent(jlsApellido1)
                .addGap(4, 4, 4)
                .addComponent(txtApellido2, javax.swing.GroupLayout.PREFERRED_SIZE, 173, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(111, 111, 111)
                .addComponent(jlCodigoUnico1)
                .addGap(4, 4, 4)
                .addComponent(txtCodigoUnico, javax.swing.GroupLayout.PREFERRED_SIZE, 173, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(126, 126, 126)
                .addComponent(jlSexo1)
                .addGap(4, 4, 4)
                .addComponent(listaSexo, javax.swing.GroupLayout.PREFERRED_SIZE, 176, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(79, 79, 79)
                .addComponent(jBRegresar, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(322, 322, 322)
                .addComponent(jbGuardar, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(66, 66, 66)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jbBuscar1)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(4, 4, 4)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jlCedula1)
                            .addComponent(txtcedula, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jlCorreo1)
                            .addComponent(txtCorreo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jlpNnombre1)
                    .addComponent(txtNombre1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jlEdad1)
                    .addComponent(jsEdad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(13, 13, 13)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jlsNombre1)
                    .addComponent(txtNombre2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jlTelefono1)
                    .addComponent(txtTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(listaProvincia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(3, 3, 3)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jlpApellido1)
                            .addComponent(txtApellido1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jlProvincia1))))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jlsApellido1)
                    .addComponent(txtApellido2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jlCodigoUnico1)
                    .addComponent(txtCodigoUnico, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(3, 3, 3)
                        .addComponent(jlSexo1))
                    .addComponent(listaSexo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(113, 113, 113)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jBRegresar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jbGuardar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );

        jP1erFondo.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(234, 102, -1, -1));

        jlFormulario.setFont(new java.awt.Font("Segoe UI", 1, 32)); // NOI18N
        jlFormulario.setForeground(new java.awt.Color(255, 255, 255));
        jlFormulario.setText(" Actualizar Administradores");
        jP1erFondo.add(jlFormulario, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 30, -1, -1));

        jBinicio2.setBackground(new java.awt.Color(0, 153, 153));
        jBinicio2.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jBinicio2.setForeground(new java.awt.Color(255, 255, 255));
        jBinicio2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/hogar (1).png"))); // NOI18N
        jBinicio2.setText("     INICIO");
        jBinicio2.setBorder(null);
        jBinicio2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jBinicio2.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        jBinicio2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBinicio2ActionPerformed(evt);
            }
        });
        jP1erFondo.add(jBinicio2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 156, 130, 40));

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
        jBestadisticas.setText("     ESTADISTICAS");
        jBestadisticas.setBorder(null);
        jBestadisticas.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jBestadisticas.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        jBestadisticas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBestadisticasActionPerformed(evt);
            }
        });
        jP1erFondo.add(jBestadisticas, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 386, 200, 40));

        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("© KUNTUR @Desarrollo de Software @ TEC Azuay @A, B, J.");
        jP1erFondo.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 585, -1, -1));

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

    private void jBSalirMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jBSalirMouseEntered
        jBSalir.setForeground(new Color(230, 0, 0));
    }//GEN-LAST:event_jBSalirMouseEntered

    private void jBSalirMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jBSalirMouseExited
        jBSalir.setForeground(new Color(255, 255, 255));
    }//GEN-LAST:event_jBSalirMouseExited

    private void jBSalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBSalirActionPerformed
        Ventana_Inicio ventana = new Ventana_Inicio();
        this.dispose();
        ventana.setVisible(true);
    }//GEN-LAST:event_jBSalirActionPerformed

    private void jbBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbBuscarActionPerformed
        // TODO add your handling code here:
        AdminCRUD controlador = new AdminCRUD();
        if (controlador.comprobarAdmin(txtcedula.getText()) == 1) {
            txtcedula.setEditable(false);
            txtNombre1.setEditable(true);
            txtNombre2.setEditable(true);
            txtApellido1.setEditable(true);
            txtApellido2.setEditable(true);
            txtCorreo.setEditable(true);
            txtTelefono.setEditable(true);
            txtCodigoUnico.setEditable(true);

            listaSexo.setEnabled(true);
            listaProvincia.setEnabled(true);
            jsEdad.setEnabled(true);
            jbGuardar.setEnabled(true);
            JOptionPane.showMessageDialog(null, "Ingrese los datos para actualizar al administrador.", "Mensaje", JOptionPane.INFORMATION_MESSAGE);

        } else {
            JOptionPane.showMessageDialog(null, "Administrador no encontrado", "Error", JOptionPane.INFORMATION_MESSAGE);
        }
    }//GEN-LAST:event_jbBuscarActionPerformed

    private void jbBuscarMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jbBuscarMouseMoved
        // TODO add your handling code here:
    }//GEN-LAST:event_jbBuscarMouseMoved

    private void listaSexoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_listaSexoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_listaSexoActionPerformed

    private void txtTelefonoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTelefonoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTelefonoActionPerformed

    private void jbGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbGuardarActionPerformed

        AdminCRUD controlador = new AdminCRUD();
        Validaciones validacion = new Validaciones();
        Admin adminActualizado = new Admin();

        if (controlador.comprobarAdmin(txtcedula.getText()) == 0) {
            JOptionPane.showMessageDialog(null, "Administrador no existe", "Error", JOptionPane.INFORMATION_MESSAGE);
        } else {
            txtcedula.setEditable(false);
            adminActualizado.setCedula(txtcedula.getText());
            adminActualizado.setNombre1(txtNombre1.getText());
            adminActualizado.setNombre2(txtNombre2.getText());
            adminActualizado.setApellido1(txtApellido1.getText());
            adminActualizado.setApellido2(txtApellido2.getText());
            adminActualizado.setSexo(listaSexo.getSelectedItem().toString());
            adminActualizado.setCorreo(txtCorreo.getText());
            adminActualizado.setEdad((Integer) jsEdad.getValue());
            adminActualizado.setTelefono(txtTelefono.getText());
            adminActualizado.setProvincia(listaProvincia.getSelectedItem().toString());

            if (validacion.validarAdmin(adminActualizado) == 0) {
                controlador.actualizarAdmin(adminActualizado);
                JOptionPane.showMessageDialog(null, "Administrador actualizado correctamente", "", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, "Revise los campos y vuelva a intentarlo.", "Error", JOptionPane.INFORMATION_MESSAGE);
            }

        }
    }//GEN-LAST:event_jbGuardarActionPerformed

    private void jbGuardarMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jbGuardarMouseMoved
        // TODO add your handling code here:
    }//GEN-LAST:event_jbGuardarMouseMoved

    private void listaProvinciaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_listaProvinciaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_listaProvinciaActionPerformed

    private void txtCorreoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCorreoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCorreoActionPerformed

    private void txtCodigoUnicoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCodigoUnicoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCodigoUnicoActionPerformed

    private void jBRegresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBRegresarActionPerformed
        // TODO add your handling code here:
        Ventana_Inicio ventana = new Ventana_Inicio();
        this.dispose();
        ventana.setVisible(true);
    }//GEN-LAST:event_jBRegresarActionPerformed

    private void jBRegresarMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jBRegresarMouseMoved
        // TODO add your handling code here:
    }//GEN-LAST:event_jBRegresarMouseMoved

    private void txtNombre2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNombre2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNombre2ActionPerformed

    private void txtNombre1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNombre1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNombre1ActionPerformed

    private void txtApellido2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtApellido2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtApellido2ActionPerformed

    private void txtApellido1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtApellido1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtApellido1ActionPerformed

    private void txtcedulaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtcedulaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtcedulaActionPerformed

    private void txtNombreUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNombreUsuarioActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNombreUsuarioActionPerformed

    private void jBinicio2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBinicio2ActionPerformed
        Vista_Administrador ventana = new Vista_Administrador();
        this.dispose();
        ventana.setVisible(true);
    }//GEN-LAST:event_jBinicio2ActionPerformed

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
                new Ventana_Actualizar_Administrador().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jBRegresar;
    private javax.swing.JButton jBSalir;
    private javax.swing.JButton jBasignaciones;
    private javax.swing.JButton jBestadisticas;
    private javax.swing.JButton jBestudiantes;
    private javax.swing.JButton jBinicio2;
    private javax.swing.JButton jBmaterias;
    private javax.swing.JButton jBtutores;
    private javax.swing.JLabel jLBienvenida1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jP1erFondo;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JButton jbBuscar1;
    private javax.swing.JButton jbGuardar;
    private javax.swing.JLabel jlCedula1;
    private javax.swing.JLabel jlCodigoUnico1;
    private javax.swing.JLabel jlCorreo1;
    private javax.swing.JLabel jlEdad1;
    private javax.swing.JLabel jlFormulario;
    private javax.swing.JLabel jlProvincia1;
    private javax.swing.JLabel jlSexo1;
    private javax.swing.JLabel jlTelefono1;
    private javax.swing.JLabel jlpApellido1;
    private javax.swing.JLabel jlpNnombre1;
    private javax.swing.JLabel jlsApellido1;
    private javax.swing.JLabel jlsNombre1;
    private javax.swing.JSpinner jsEdad;
    private javax.swing.JComboBox<String> listaProvincia;
    private javax.swing.JComboBox<String> listaSexo;
    private javax.swing.JTextField txtApellido1;
    private javax.swing.JTextField txtApellido2;
    private javax.swing.JTextField txtCodigoUnico;
    private javax.swing.JTextField txtCorreo;
    private javax.swing.JTextField txtNombre1;
    private javax.swing.JTextField txtNombre2;
    private javax.swing.JTextField txtNombreUsuario;
    private javax.swing.JTextField txtTelefono;
    private javax.swing.JTextField txtcedula;
    // End of variables declaration//GEN-END:variables

}
