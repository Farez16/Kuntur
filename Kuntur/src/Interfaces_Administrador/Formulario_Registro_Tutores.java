package Interfaces_Administrador;

import javax.swing.JOptionPane;
import Interfaces_Inicio.Ventana_Inicio;
import controlador.AdminCRUD;
import controlador.EstudianteCRUD;
import modelo.Tutor;
import controlador.TutoresCRUD;
import java.awt.Color;
import modelo.Admin;
import modelo.Sesion_Usuario;
import modelo.Validaciones;

public class Formulario_Registro_Tutores extends javax.swing.JFrame {

    private Admin adminActual;

    public Formulario_Registro_Tutores() {
        // Obtener el Estudiante desde la sesión
        adminActual = Sesion_Usuario.getAdminActual();
        System.out.println("Adminn actual: " + adminActual); // Para verificar si el objeto es nulo
        initComponents();
        //this.setSize(1100,600);
        this.setResizable(false);
        this.setLayout(null);
        this.setLocationRelativeTo(null);
        txtNombreUsuario.setText(adminActual.getNombre1().toUpperCase() + " " + adminActual.getApellido1().toUpperCase());
        vaciarCampos();

    }

    private String obtenerMensajeError(int codigoError) {
        switch (codigoError) {
            case 1:
                return "Cédula invalida.";
            case 2:
                return "Nombre inválido.";
            case 3:
                return "Apellido inválido.";
            case 4:
                return "Sexo inválido.";
            case 5:
                return "Edad inválida.";
            case 6:
                return "Teléfono inválido.";
            case 7:
                return "Provincia inválida.";
            case 8:
                return "Contraseña Invalida (mínimo 8 caracteres, al menos una letra y un número).";
            case 9:
                return "Institucion Invalida.";
                case 10:
                return "El Correo es incorrecto";

        }
        return null;
    }

    //Metodo para vaciar campos
    public void vaciarCampos() {

        txtCedula.setText("");
        txtnombre1.setText("");
        txtnombre2.setText("");
        txtapellido1.setText("");
        txtapellido2.setText("");
        spinEdad.setValue(18);
        txtcorreo.setText("");
        txttelefono.setText("");
        JCInstitucion.setSelectedIndex(0);
        listasexo.setSelectedIndex(0);
        listaProvincia.setSelectedIndex(0);
        txtcontraseña.setText("");

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jP1erFondo = new javax.swing.JPanel();
        txtNombreUsuario = new javax.swing.JTextField();
        jBSalir = new javax.swing.JButton();
        jLBienvenida = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jlFormulario = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jlCedula = new javax.swing.JLabel();
        jlpNnombre = new javax.swing.JLabel();
        jlsNombre = new javax.swing.JLabel();
        jlpApellido = new javax.swing.JLabel();
        jlsApellido = new javax.swing.JLabel();
        jlSexo = new javax.swing.JLabel();
        spinEdad = new javax.swing.JSpinner();
        jlEdad = new javax.swing.JLabel();
        JCInstitucion = new javax.swing.JComboBox<>();
        jlProvincia = new javax.swing.JLabel();
        jbGuardar = new javax.swing.JButton();
        txtnombre1 = new javax.swing.JTextField();
        txtCedula = new javax.swing.JTextField();
        txtnombre2 = new javax.swing.JTextField();
        txtapellido1 = new javax.swing.JTextField();
        txtapellido2 = new javax.swing.JTextField();
        jlCedula2 = new javax.swing.JLabel();
        txtcorreo = new javax.swing.JTextField();
        jlCedula4 = new javax.swing.JLabel();
        txttelefono = new javax.swing.JTextField();
        jBRegresar = new javax.swing.JButton();
        jlInstitucion = new javax.swing.JLabel();
        listasexo = new javax.swing.JComboBox<>();
        listaProvincia = new javax.swing.JComboBox<>();
        jlEdad1 = new javax.swing.JLabel();
        txtcontraseña = new javax.swing.JPasswordField();
        jBinicio = new javax.swing.JButton();
        jBtutores = new javax.swing.JButton();
        jBestudiantes = new javax.swing.JButton();
        jBmaterias = new javax.swing.JButton();
        jBasignaciones = new javax.swing.JButton();
        jBestadisticas = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);
        setSize(new java.awt.Dimension(1100, 600));

        jP1erFondo.setBackground(new java.awt.Color(0, 153, 153));
        jP1erFondo.setPreferredSize(new java.awt.Dimension(1100, 600));
        jP1erFondo.setRequestFocusEnabled(false);
        jP1erFondo.setVerifyInputWhenFocusTarget(false);
        jP1erFondo.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        txtNombreUsuario.setEditable(false);
        txtNombreUsuario.setBackground(new java.awt.Color(0, 153, 153));
        txtNombreUsuario.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txtNombreUsuario.setForeground(new java.awt.Color(255, 255, 255));
        txtNombreUsuario.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtNombreUsuario.setBorder(null);
        jP1erFondo.add(txtNombreUsuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 80, 200, -1));

        jBSalir.setBackground(new java.awt.Color(0, 200, 200));
        jBSalir.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jBSalir.setForeground(new java.awt.Color(255, 255, 255));
        jBSalir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/cerrar_sesion.png"))); // NOI18N
        jBSalir.setText("Cerrar Sesión");
        jBSalir.setBorder(null);
        jBSalir.setBorderPainted(false);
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

        jLBienvenida.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLBienvenida.setForeground(new java.awt.Color(255, 255, 255));
        jLBienvenida.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLBienvenida.setText("Bienvenido");
        jP1erFondo.add(jLBienvenida, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 35, 111, -1));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/LogoKUn60x60.png"))); // NOI18N
        jP1erFondo.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(1019, 14, -1, -1));

        jlFormulario.setFont(new java.awt.Font("Segoe UI", 1, 32)); // NOI18N
        jlFormulario.setForeground(new java.awt.Color(255, 255, 255));
        jlFormulario.setText("Formulario Registro de Tutores");
        jP1erFondo.add(jlFormulario, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 30, -1, 51));

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setPreferredSize(new java.awt.Dimension(850, 480));

        jlCedula.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jlCedula.setText("Cédula:");

        jlpNnombre.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jlpNnombre.setText("Primer Nombre:");

        jlsNombre.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jlsNombre.setText("Segundo Nombre:");

        jlpApellido.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jlpApellido.setText("Primer Apellido:");

        jlsApellido.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jlsApellido.setText("Segundo Apellido");

        jlSexo.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jlSexo.setText("Sexo:");

        spinEdad.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        spinEdad.setModel(new javax.swing.SpinnerNumberModel(18, 18, 80, 1));
        spinEdad.setToolTipText("Escoja su edad");
        spinEdad.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        jlEdad.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jlEdad.setText("Contraseña:");

        JCInstitucion.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        JCInstitucion.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione", "Universidad de Cuenca (UCUENCA)", "Universidad del Azuay (UDA)", "Universidad Politécnica Salesiana (UPS)", "Universidad Católica de Cuenca (UCACUE)", "Instituto Superior Universitario Tecnológico del Azuay (ISTA)", "Unidad Académica de Formación Técnica y Tecnológica Superior (CatoTEC)", "Instituto Superior Tecnológico INAN", "Instituto Tecnológico del Azuay", "Instituto de Tecnologías Sudamericano", "American College", "Instituto Superior Tecnológico Kevin – Cuenca (ITEK)", "Instituto Universitario San Isidro", "Instituto UISEK", "Instituto Tecnológico Alquimia", "Instituto Superior Tecnológico Tecniempresarial Wissen", "Instituto Superior Tecnológico de la Economía Social", "Popular y Solidaria" }));
        JCInstitucion.setToolTipText("Seleccione su institución");
        JCInstitucion.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        JCInstitucion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JCInstitucionActionPerformed(evt);
            }
        });

        jlProvincia.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jlProvincia.setText("Provincia:");

        jbGuardar.setBackground(new java.awt.Color(0, 153, 153));
        jbGuardar.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jbGuardar.setForeground(new java.awt.Color(255, 255, 255));
        jbGuardar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/icons8-guardar-25.png"))); // NOI18N
        jbGuardar.setText("  GUARDAR");
        jbGuardar.setAlignmentY(0.2F);
        jbGuardar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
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

        txtnombre1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtnombre1.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txtnombre1.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        txtnombre1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtnombre1ActionPerformed(evt);
            }
        });

        txtCedula.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtCedula.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txtCedula.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        txtCedula.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCedulaActionPerformed(evt);
            }
        });

        txtnombre2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtnombre2.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txtnombre2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtnombre2ActionPerformed(evt);
            }
        });

        txtapellido1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtapellido1.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txtapellido1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtapellido1ActionPerformed(evt);
            }
        });

        txtapellido2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtapellido2.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txtapellido2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtapellido2ActionPerformed(evt);
            }
        });

        jlCedula2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jlCedula2.setText("Correo:");

        txtcorreo.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtcorreo.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txtcorreo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtcorreoActionPerformed(evt);
            }
        });

        jlCedula4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jlCedula4.setText("Teléfono:");

        txttelefono.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txttelefono.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txttelefono.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txttelefonoActionPerformed(evt);
            }
        });

        jBRegresar.setBackground(new java.awt.Color(0, 153, 153));
        jBRegresar.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jBRegresar.setForeground(new java.awt.Color(255, 255, 255));
        jBRegresar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/flecha1.png"))); // NOI18N
        jBRegresar.setText("  REGRESAR");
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

        jlInstitucion.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jlInstitucion.setText("Institución:");

        listasexo.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        listasexo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione", "Masculino", "Femenino" }));
        listasexo.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        listasexo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                listasexoActionPerformed(evt);
            }
        });

        listaProvincia.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        listaProvincia.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione", "Azuay", "Bolívar", "Cañar", "Carchi", "Chimborazo", "Cotopaxi", "El Oro", "Esmeraldas", "Galápagos", "Guayas", "Imbabura", "Loja", "Los Ríos", "Manabí", "Morona Santiago", "Napo", "Orellana", "Pastaza", "Pichincha", "Santa Elena", "Santo Domingo de los Tsáchilas", "Sucumbíos", "Tungurahua", "Zamora Chinchipe" }));
        listaProvincia.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        listaProvincia.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                listaProvinciaActionPerformed(evt);
            }
        });

        jlEdad1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jlEdad1.setText("Edad:");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(79, 79, 79)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(73, 73, 73)
                        .addComponent(jlCedula))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(13, 13, 13)
                        .addComponent(jlpNnombre))
                    .addComponent(jlsNombre)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addComponent(jlpApellido))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(3, 3, 3)
                        .addComponent(jlsApellido))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(44, 44, 44)
                        .addComponent(jlEdad)))
                .addGap(4, 4, 4)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(txtCedula, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(txtnombre1, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtnombre2, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtapellido1, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtapellido2, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(3, 3, 3)
                        .addComponent(txtcontraseña, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(126, 126, 126)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(jlCedula2))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(4, 4, 4)
                        .addComponent(jlCedula4))
                    .addComponent(jlProvincia)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(30, 30, 30)
                        .addComponent(jlSexo))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(30, 30, 30)
                        .addComponent(jlEdad1)))
                .addGap(4, 4, 4)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtcorreo, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txttelefono, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(listaProvincia, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(listasexo, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(spinEdad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(207, 207, 207)
                .addComponent(jlInstitucion)
                .addGap(4, 4, 4)
                .addComponent(JCInstitucion, javax.swing.GroupLayout.PREFERRED_SIZE, 361, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(79, 79, 79)
                .addComponent(jBRegresar, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(322, 322, 322)
                .addComponent(jbGuardar, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(54, 54, 54)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jlCedula)
                        .addGap(18, 18, 18)
                        .addComponent(jlpNnombre)
                        .addGap(18, 18, 18)
                        .addComponent(jlsNombre)
                        .addGap(18, 18, 18)
                        .addComponent(jlpApellido)
                        .addGap(18, 18, 18)
                        .addComponent(jlsApellido)
                        .addGap(18, 18, 18)
                        .addComponent(jlEdad))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(4, 4, 4)
                        .addComponent(txtCedula, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(14, 14, 14)
                        .addComponent(txtnombre1, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(txtnombre2, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(txtapellido1, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(txtapellido2, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(21, 21, 21)
                        .addComponent(txtcontraseña, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addComponent(jlCedula2)
                        .addGap(18, 18, 18)
                        .addComponent(jlCedula4)
                        .addGap(18, 18, 18)
                        .addComponent(jlProvincia)
                        .addGap(18, 18, 18)
                        .addComponent(jlSexo)
                        .addGap(18, 18, 18)
                        .addComponent(jlEdad1))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addComponent(txtcorreo, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(txttelefono, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(listaProvincia, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(listasexo, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(spinEdad, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(36, 36, 36)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jlInstitucion, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(JCInstitucion, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(80, 80, 80)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jBRegresar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jbGuardar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );

        jP1erFondo.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(234, 102, -1, -1));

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

    private void listaProvinciaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_listaProvinciaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_listaProvinciaActionPerformed

    private void listasexoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_listasexoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_listasexoActionPerformed

    private void txttelefonoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txttelefonoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txttelefonoActionPerformed

    private void txtcorreoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtcorreoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtcorreoActionPerformed

    private void txtapellido2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtapellido2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtapellido2ActionPerformed

    private void txtapellido1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtapellido1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtapellido1ActionPerformed

    private void txtnombre2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtnombre2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtnombre2ActionPerformed

    private void txtCedulaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCedulaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCedulaActionPerformed

    private void txtnombre1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtnombre1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtnombre1ActionPerformed

    private void JCInstitucionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JCInstitucionActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_JCInstitucionActionPerformed

    private void jBRegresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBRegresarActionPerformed

        Ventana_CRUD_Tutores ventanaTutores = new Ventana_CRUD_Tutores();
        this.dispose();
        ventanaTutores.setVisible(true);
    }//GEN-LAST:event_jBRegresarActionPerformed

    private void jBRegresarMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jBRegresarMouseMoved
        // TODO add your handling code here:
    }//GEN-LAST:event_jBRegresarMouseMoved

    private void jbGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbGuardarActionPerformed
        // Obtener los datos del formulario
        TutoresCRUD controlador = new TutoresCRUD();
        AdminCRUD controladorAdmi = new AdminCRUD();
        EstudianteCRUD controladorEstu = new EstudianteCRUD();
        Tutor tutor = new Tutor();

        tutor.setCedula(txtCedula.getText());
        tutor.setNombre1(txtnombre1.getText());
        tutor.setNombre2(txtnombre2.getText());
        tutor.setApellido1(txtapellido1.getText());
        tutor.setApellido2(txtapellido2.getText());
        tutor.setSexo(listasexo.getSelectedItem().toString());
        tutor.setCorreo(txtcorreo.getText());
        tutor.setEdad((Integer) spinEdad.getValue());
        tutor.setTelefono(txttelefono.getText());
        tutor.setProvincia(listaProvincia.getSelectedItem().toString());
        tutor.setInstitucion(JCInstitucion.getSelectedItem().toString());
        tutor.setPassword(new String(txtcontraseña.getPassword())); // El usuario define su contraseña

        // Verificamos si el tutor ya existe
        if (controlador.comprobarTutor(txtCedula.getText()) == 0 && controladorAdmi.comprobarAdmin(txtCedula.getText()) == 0 && controladorEstu.comprobarEstudiante(txtCedula.getText()) == 0) {
            Validaciones validacion = new Validaciones();

            int resultadoValidacion = validacion.ValidarTutor(tutor);
            if (resultadoValidacion == 0) {
                controlador.crearTutor(tutor);
                vaciarCampos();
                JOptionPane.showMessageDialog(null, "Tutor registrado correctamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, "Error al crear el tutor. Error: " + obtenerMensajeError(resultadoValidacion));
            }
        } else {
            JOptionPane.showMessageDialog(null, "El tutor ya existe o esta cédula ya está registrada como administrador o estudiante", "Información", JOptionPane.INFORMATION_MESSAGE);
        }
    }//GEN-LAST:event_jbGuardarActionPerformed

    private void jbGuardarMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jbGuardarMouseMoved
        // TODO add your handling code here:
    }//GEN-LAST:event_jbGuardarMouseMoved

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
            java.util.logging.Logger.getLogger(Formulario_Registro_Tutores.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Formulario_Registro_Tutores.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Formulario_Registro_Tutores.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Formulario_Registro_Tutores.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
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
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Formulario_Registro_Tutores().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> JCInstitucion;
    private javax.swing.JButton jBRegresar;
    private javax.swing.JButton jBSalir;
    private javax.swing.JButton jBasignaciones;
    private javax.swing.JButton jBestadisticas;
    private javax.swing.JButton jBestudiantes;
    private javax.swing.JButton jBinicio;
    private javax.swing.JButton jBmaterias;
    private javax.swing.JButton jBtutores;
    private javax.swing.JLabel jLBienvenida;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jP1erFondo;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JButton jbGuardar;
    private javax.swing.JLabel jlCedula;
    private javax.swing.JLabel jlCedula2;
    private javax.swing.JLabel jlCedula4;
    private javax.swing.JLabel jlEdad;
    private javax.swing.JLabel jlEdad1;
    private javax.swing.JLabel jlFormulario;
    private javax.swing.JLabel jlInstitucion;
    private javax.swing.JLabel jlProvincia;
    private javax.swing.JLabel jlSexo;
    private javax.swing.JLabel jlpApellido;
    private javax.swing.JLabel jlpNnombre;
    private javax.swing.JLabel jlsApellido;
    private javax.swing.JLabel jlsNombre;
    private javax.swing.JComboBox<String> listaProvincia;
    private javax.swing.JComboBox<String> listasexo;
    private javax.swing.JSpinner spinEdad;
    private javax.swing.JTextField txtCedula;
    private javax.swing.JTextField txtNombreUsuario;
    private javax.swing.JTextField txtapellido1;
    private javax.swing.JTextField txtapellido2;
    private javax.swing.JPasswordField txtcontraseña;
    private javax.swing.JTextField txtcorreo;
    private javax.swing.JTextField txtnombre1;
    private javax.swing.JTextField txtnombre2;
    private javax.swing.JTextField txttelefono;
    // End of variables declaration//GEN-END:variables
}
