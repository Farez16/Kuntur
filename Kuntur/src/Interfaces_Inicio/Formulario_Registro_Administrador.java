package Interfaces_Inicio;

import controlador.AdminCRUD;
import javax.swing.JOptionPane;
import modelo.Admin;
import modelo.Validaciones;

public class Formulario_Registro_Administrador extends javax.swing.JFrame {
    
    public Formulario_Registro_Administrador() {
        initComponents();
        this.setLocationRelativeTo(null);
        this.setResizable(false);
    }
    
    public void vaciaCampos() {
        txtcedula.setText("");
        txtNombre1.setText("");
        txtNombre2.setText("");
        txtApellido1.setText("");
        txtApellido2.setText("");
        txtCorreo.setText("");
        txtTelefono.setText("");
        txtCodigoUnico.setText("");
        txtPassword.setText("");
        listaSexo.setSelectedIndex(0);
        listaProvincia.setSelectedIndex(0);
        jsEdad.setValue(0);
        
    }
    
    private String obtenerMensajeError(int codigoError) {
        switch (codigoError) {
            case 1:
                return "Cédula inválida.";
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
                return "Contraseña inválida mínimo 8 caracteres, al menos una letra y un número.";
            case 9:
                return "Ingrese un correo valido";
                case 10:
                return "El Correo es incorrecto";
        }
        return null;
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        buttonGroup2 = new javax.swing.ButtonGroup();
        menuBar1 = new java.awt.MenuBar();
        menu1 = new java.awt.Menu();
        menu2 = new java.awt.Menu();
        jMenu1 = new javax.swing.JMenu();
        jPanel1 = new javax.swing.JPanel();
        jlCedula = new javax.swing.JLabel();
        txtcedula = new javax.swing.JTextField();
        jlpNnombre = new javax.swing.JLabel();
        jlsNombre = new javax.swing.JLabel();
        txtApellido2 = new javax.swing.JTextField();
        jlpApellido = new javax.swing.JLabel();
        txtNombre1 = new javax.swing.JTextField();
        jlsApellido = new javax.swing.JLabel();
        txtNombre2 = new javax.swing.JTextField();
        jlSexo = new javax.swing.JLabel();
        jlCorreo = new javax.swing.JLabel();
        jBRegresar = new javax.swing.JButton();
        jlEdad = new javax.swing.JLabel();
        txtCodigoUnico = new javax.swing.JTextField();
        txtCorreo = new javax.swing.JTextField();
        jlTelefono = new javax.swing.JLabel();
        listaProvincia = new javax.swing.JComboBox<>();
        jlProvincia = new javax.swing.JLabel();
        jbGuardar = new javax.swing.JButton();
        jlCodigoUnico = new javax.swing.JLabel();
        txtTelefono = new javax.swing.JTextField();
        listaSexo = new javax.swing.JComboBox<>();
        jsEdad = new javax.swing.JSpinner();
        jlCodigoUnico1 = new javax.swing.JLabel();
        txtPassword = new javax.swing.JTextField();
        jPanel2 = new javax.swing.JPanel();
        jlFormulario = new javax.swing.JLabel();
        txtApellido1 = new javax.swing.JTextField();

        menu1.setLabel("File");
        menuBar1.add(menu1);

        menu2.setLabel("Edit");
        menuBar1.add(menu2);

        jMenu1.setText("jMenu1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jlCedula.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jlCedula.setText("Cédula:");

        txtcedula.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txtcedula.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtcedulaActionPerformed(evt);
            }
        });

        jlpNnombre.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jlpNnombre.setText("Primer Nombre:");

        jlsNombre.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jlsNombre.setText("Segundo Nombre:");

        txtApellido2.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txtApellido2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtApellido2ActionPerformed(evt);
            }
        });

        jlpApellido.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jlpApellido.setText("Primer Apellido:");

        txtNombre1.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txtNombre1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNombre1ActionPerformed(evt);
            }
        });

        jlsApellido.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jlsApellido.setText("Segundo Apellido:");

        txtNombre2.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txtNombre2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNombre2ActionPerformed(evt);
            }
        });

        jlSexo.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jlSexo.setText("Sexo:");

        jlCorreo.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jlCorreo.setText("CORREO:");

        jBRegresar.setBackground(new java.awt.Color(0, 153, 153));
        jBRegresar.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jBRegresar.setForeground(new java.awt.Color(255, 255, 255));
        jBRegresar.setText("REGRESAR");
        jBRegresar.setAlignmentY(0.2F);
        jBRegresar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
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

        jlEdad.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jlEdad.setText("EDAD: ");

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

        jlTelefono.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jlTelefono.setText("TELÉFONO: ");

        listaProvincia.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        listaProvincia.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-Seleccione", "Azuay", "Bolívar", "Cañar", "Carchi", "Chimborazo", "Cotopaxi", "El Oro", "Esmeraldas", "Galápagos", "Guayas", "Imbabura", "Loja", "Los Ríos", "Manabí", "Morona Santiago", "Napo", "Orellana", "Pastaza", "Pichincha", "Santa Elena", "Santo Domingo de los Tsáchilas", "Sucumbíos", "Tungurahua", "Zamora Chinchipe" }));
        listaProvincia.setBorder(new javax.swing.border.MatteBorder(null));
        listaProvincia.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                listaProvinciaActionPerformed(evt);
            }
        });

        jlProvincia.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jlProvincia.setText("PROVINCIA:");

        jbGuardar.setBackground(new java.awt.Color(0, 153, 153));
        jbGuardar.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jbGuardar.setForeground(new java.awt.Color(255, 255, 255));
        jbGuardar.setText("GUARDAR");
        jbGuardar.setAlignmentY(0.2F);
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

        jlCodigoUnico.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jlCodigoUnico.setText("CÓDIGO ÚNICO: ");

        txtTelefono.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtTelefono.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txtTelefono.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTelefonoActionPerformed(evt);
            }
        });

        listaSexo.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        listaSexo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-Seleccione", "Masculino", "Femenino" }));
        listaSexo.setAutoscrolls(true);
        listaSexo.setBorder(new javax.swing.border.MatteBorder(null));
        listaSexo.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        listaSexo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                listaSexoActionPerformed(evt);
            }
        });

        jsEdad.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jsEdad.setModel(new javax.swing.SpinnerNumberModel(18, 18, 100, 1));
        jsEdad.setBorder(new javax.swing.border.MatteBorder(null));

        jlCodigoUnico1.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jlCodigoUnico1.setText("CONTRASEÑA: ");

        txtPassword.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtPassword.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txtPassword.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtPasswordActionPerformed(evt);
            }
        });

        jPanel2.setBackground(new java.awt.Color(0, 153, 153));

        jlFormulario.setFont(new java.awt.Font("Segoe UI", 1, 32)); // NOI18N
        jlFormulario.setForeground(new java.awt.Color(255, 255, 255));
        jlFormulario.setText("Formulario Ingresar Administrador");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(232, Short.MAX_VALUE)
                .addComponent(jlFormulario)
                .addGap(202, 202, 202))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jlFormulario)
                .addContainerGap(22, Short.MAX_VALUE))
        );

        txtApellido1.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txtApellido1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtApellido1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(252, 252, 252)
                .addComponent(jbGuardar, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jBRegresar, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(221, 221, 221))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(104, 104, 104)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jlpApellido)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtApellido1, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jlCedula)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtcedula, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jlpNnombre)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtNombre1, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jlsNombre)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtNombre2, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jlSexo)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(listaSexo, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jlsApellido)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtApellido2, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(92, 92, 92)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jlTelefono, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jlEdad, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jlProvincia, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jlCorreo, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jlCodigoUnico, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jlCodigoUnico1, javax.swing.GroupLayout.Alignment.TRAILING))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtCorreo, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(listaProvincia, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtCodigoUnico, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jsEdad, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(66, 66, 66)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtcedula, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jlCedula)
                    .addComponent(jlCorreo)
                    .addComponent(txtCorreo, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNombre1, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jlpNnombre)
                    .addComponent(jlEdad)
                    .addComponent(jsEdad, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNombre2, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jlsNombre)
                    .addComponent(jlTelefono)
                    .addComponent(txtTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtApellido1, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jlpApellido)
                    .addComponent(jlProvincia)
                    .addComponent(listaProvincia, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtApellido2, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jlsApellido)
                    .addComponent(jlCodigoUnico)
                    .addComponent(txtCodigoUnico, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(17, 17, 17)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(listaSexo, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jlSexo)
                    .addComponent(jlCodigoUnico1)
                    .addComponent(txtPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 43, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jbGuardar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jBRegresar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(38, 38, 38))
        );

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

    private void jBRegresarMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jBRegresarMouseMoved
        // TODO add your handling code here:
    }//GEN-LAST:event_jBRegresarMouseMoved

    private void jBRegresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBRegresarActionPerformed
        // TODO add your handling code here:
        Ventana_Inicio ventana = new Ventana_Inicio();
        this.dispose();
        ventana.setVisible(true);
    }//GEN-LAST:event_jBRegresarActionPerformed

    private void jbGuardarMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jbGuardarMouseMoved
        // TODO add your handling code here:
    }//GEN-LAST:event_jbGuardarMouseMoved

    private void jbGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbGuardarActionPerformed
    AdminCRUD controlador = new AdminCRUD();
    Admin admin = new Admin();
    
    
    admin.setCedula(txtcedula.getText().toUpperCase());
    admin.setNombre1(txtNombre1.getText().toUpperCase());
    admin.setNombre2(txtNombre2.getText().toUpperCase());
    admin.setApellido1(txtApellido1.getText().toUpperCase());
    admin.setApellido2(txtApellido2.getText().toUpperCase());
    admin.setSexo(listaSexo.getSelectedItem().toString().toUpperCase());
    admin.setCorreo(txtCorreo.getText());
    admin.setEdad((Integer) jsEdad.getValue());
    admin.setTelefono(txtTelefono.getText().toUpperCase());
    admin.setProvincia(listaProvincia.getSelectedItem().toString().toUpperCase());
    admin.setPassword(txtPassword.getText());

        // Verificamos si el administrador ya existe
        if (controlador.comprobarAdmin(txtcedula.getText()) == 0) {
            Validaciones validacion = new Validaciones();
            // Código para registrar administradores: KUNTUR_CODIGO_ADMIN (ver config.example.properties)
            String password = modelo.Configuracion.get("KUNTUR_CODIGO_ADMIN");
            if (password.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Falta configurar KUNTUR_CODIGO_ADMIN en config.properties.");
                return;
            }
            if (password.equals(txtCodigoUnico.getText())) {
                // Llamamos al método de validación
                int resultadoValidacion = validacion.validarAdmin(admin);
                if (resultadoValidacion == 0) {
                    controlador.crearAdmin(admin);  // Si todo es válido, creamos el admin
                    vaciaCampos();
                    JOptionPane.showMessageDialog(null, "Administrador registrado correctamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    // Mostramos un mensaje de error dependiendo del resultado
                    JOptionPane.showMessageDialog(null, "Error al crear el administrador. Error: " + obtenerMensajeError(resultadoValidacion));
                }
            } else {
                JOptionPane.showMessageDialog(null, "El código único es incorrecto.");
            }
            
        } else {
            JOptionPane.showMessageDialog(null, "El administrador ya existe", "Información", JOptionPane.INFORMATION_MESSAGE);
        }
        

    }//GEN-LAST:event_jbGuardarActionPerformed

    private void txtApellido1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtApellido1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtApellido1ActionPerformed

    private void txtPasswordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPasswordActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtPasswordActionPerformed

    private void listaSexoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_listaSexoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_listaSexoActionPerformed

    private void txtTelefonoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTelefonoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTelefonoActionPerformed

    private void listaProvinciaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_listaProvinciaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_listaProvinciaActionPerformed

    private void txtCorreoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCorreoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCorreoActionPerformed

    private void txtCodigoUnicoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCodigoUnicoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCodigoUnicoActionPerformed

    private void txtNombre2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNombre2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNombre2ActionPerformed

    private void txtNombre1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNombre1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNombre1ActionPerformed

    private void txtApellido2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtApellido2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtApellido2ActionPerformed

    private void txtcedulaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtcedulaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtcedulaActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Formulario_Registro_Administrador().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.ButtonGroup buttonGroup2;
    private javax.swing.JButton jBRegresar;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JButton jbGuardar;
    private javax.swing.JLabel jlCedula;
    private javax.swing.JLabel jlCodigoUnico;
    private javax.swing.JLabel jlCodigoUnico1;
    private javax.swing.JLabel jlCorreo;
    private javax.swing.JLabel jlEdad;
    private javax.swing.JLabel jlFormulario;
    private javax.swing.JLabel jlProvincia;
    private javax.swing.JLabel jlSexo;
    private javax.swing.JLabel jlTelefono;
    private javax.swing.JLabel jlpApellido;
    private javax.swing.JLabel jlpNnombre;
    private javax.swing.JLabel jlsApellido;
    private javax.swing.JLabel jlsNombre;
    private javax.swing.JSpinner jsEdad;
    private javax.swing.JComboBox<String> listaProvincia;
    private javax.swing.JComboBox<String> listaSexo;
    private java.awt.Menu menu1;
    private java.awt.Menu menu2;
    private java.awt.MenuBar menuBar1;
    private javax.swing.JTextField txtApellido1;
    private javax.swing.JTextField txtApellido2;
    private javax.swing.JTextField txtCodigoUnico;
    private javax.swing.JTextField txtCorreo;
    private javax.swing.JTextField txtNombre1;
    private javax.swing.JTextField txtNombre2;
    private javax.swing.JTextField txtPassword;
    private javax.swing.JTextField txtTelefono;
    private javax.swing.JTextField txtcedula;
    // End of variables declaration//GEN-END:variables
}
