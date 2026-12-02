package Interfaces_Tutores;

import Interfaces_Inicio.Ventana_Inicio;
import controlador.TutoresCRUD;
import java.awt.Image;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import modelo.Sesion_Usuario;
import modelo.Tutor;

public class Ventana_Perfil_Tutores extends javax.swing.JFrame {

    private Tutor tutorActual;
    private byte[] imagenSeleccionadaBytes;

    /**
     * Creates new form Vista_Estudiante
     */
    public Ventana_Perfil_Tutores() {
        this.tutorActual = Sesion_Usuario.getTutorActual();
        initComponents();
        lblBienvenido.setText(tutorActual.getNombre1().toUpperCase() + " " + tutorActual.getApellido1().toUpperCase());
        this.setLocationRelativeTo(null);
        this.setResizable(false);
       
        cargarDatosDelTutor();
        cargarImagenAlInicio(perfil);

        // Hacer campos no editables
        txtnombre1.setEditable(false);
        txtnombre2.setEditable(false);
        txtapellido1.setEditable(false);
        txtapellido2.setEditable(false);
        spinEdad.setEnabled(false);
        listaProvincias.setEnabled(false);
        JCSexo.setEnabled(false);
        listaniveleducativo.setEnabled(false);
        // Teléfono y correo permanecen editables
        txttelefono.setEditable(true);
        txtcorreo.setEditable(true);
    }

    private void cargarDatosDelTutor() {
        tutorActual = Sesion_Usuario.getTutorActual();

        if (tutorActual != null) {
            // Convertir a mayúsculas excepto correo
            txtnombre1.setText(tutorActual.getNombre1().toUpperCase());
            txtnombre2.setText(tutorActual.getNombre2() != null ? tutorActual.getNombre2().toUpperCase() : "");
            txtapellido1.setText(tutorActual.getApellido1().toUpperCase());
            txtapellido2.setText(tutorActual.getApellido2() != null ? tutorActual.getApellido2().toUpperCase() : "");
            txtcorreo.setText(tutorActual.getCorreo()); // Sin mayúsculas
            txttelefono.setText(tutorActual.getTelefono());
            spinEdad.setValue(tutorActual.getEdad());
            JCSexo.setSelectedItem(tutorActual.getSexo().toUpperCase());
            listaProvincias.setSelectedItem(tutorActual.getProvincia().toUpperCase());
            String provinciaBD = tutorActual.getProvincia()
                    .toUpperCase()
                    .replace("Í", "I") // Ej: "BOLÍVAR" -> "BOLIVAR"
                    .replace("Ó", "O")
                    .replace("Á", "A")
                    .replace("É", "E")
                    .replace("Ú", "U")
                    .trim();

            // Buscar coincidencia exacta en el combo
            for (int i = 0; i < listaProvincias.getItemCount(); i++) {
                String item = listaProvincias.getItemAt(i).toString()
                        .toUpperCase()
                        .replace("Í", "I")
                        .replace("Ó", "O")
                        .replace("Á", "A")
                        .replace("É", "E")
                        .replace("Ú", "U")
                        .trim();

                if (item.equals(provinciaBD)) {
                    listaProvincias.setSelectedIndex(i);
                    break;
                }
            }
        } else {
            JOptionPane.showMessageDialog(this,
                    "Error: Debe iniciar sesión como tutor primero",
                    "Error de autenticación",
                    JOptionPane.ERROR_MESSAGE);
            this.dispose();
            new Ventana_Inicio().setVisible(true);
        }
    }

    private void cargarImagen(byte[] bytes, JLabel label) {
        if (bytes != null) {
            try {
                ByteArrayInputStream bis = new ByteArrayInputStream(bytes);
                Image image = ImageIO.read(bis);
                ImageIcon imageIcon = new ImageIcon(image.getScaledInstance(label.getWidth(), label.getHeight(), Image.SCALE_SMOOTH));
                label.setIcon(imageIcon);
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "Error al cargar la imagen: " + e.getMessage());
                e.printStackTrace();
            }
        } else {
            // Si no hay imagen, puedes poner una imagen por defecto
            label.setIcon(null); // O cargar una imagen por defecto
        }
    }

    private void cargarImagenAlInicio(JLabel label) {
        if (tutorActual != null && tutorActual.getImagenBytes() != null) {
            cargarImagen(tutorActual.getImagenBytes(), label);
        } else {
            // Si no hay imagen en la base de datos, puedes poner una imagen por defecto
            label.setIcon(null); // O cargar una imagen por defecto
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
        panelblanco = new javax.swing.JPanel();
        lbledad = new javax.swing.JLabel();
        lblcorreo = new javax.swing.JLabel();
        spinEdad = new javax.swing.JSpinner();
        txtnombre1 = new javax.swing.JTextField();
        lblnombre1 = new javax.swing.JLabel();
        lblprovincia = new javax.swing.JLabel();
        listaProvincias = new javax.swing.JComboBox<>();
        txttelefono = new javax.swing.JTextField();
        lbltelefono = new javax.swing.JLabel();
        lblsexo = new javax.swing.JLabel();
        btneditarperfil = new javax.swing.JButton();
        lblnombre2 = new javax.swing.JLabel();
        txtnombre2 = new javax.swing.JTextField();
        lblapellido1 = new javax.swing.JLabel();
        lblapellido2 = new javax.swing.JLabel();
        txtapellido1 = new javax.swing.JTextField();
        txtapellido2 = new javax.swing.JTextField();
        txtcorreo = new javax.swing.JTextField();
        lblniveleducativo = new javax.swing.JLabel();
        listaniveleducativo = new javax.swing.JComboBox<>();
        JCSexo = new javax.swing.JComboBox<>();
        lblniveleducativo1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        btn_subirimagen = new javax.swing.JToggleButton();
        btncambiarcontra = new javax.swing.JButton();
        btnRegresar = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        perfil = new javax.swing.JLabel();
        btnsalir = new javax.swing.JButton();
        lblBienvenido = new javax.swing.JLabel();
        lblBienvenido1 = new javax.swing.JLabel();
        jlFormulario = new javax.swing.JLabel();
        Home2 = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        btnsolicitudes = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        fondoazul.setBackground(new java.awt.Color(0, 102, 153));
        fondoazul.setPreferredSize(new java.awt.Dimension(1000, 500));
        fondoazul.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        panelblanco.setBackground(new java.awt.Color(255, 255, 255));
        panelblanco.setPreferredSize(new java.awt.Dimension(800, 450));
        panelblanco.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lbledad.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        lbledad.setText("EDAD:");
        panelblanco.add(lbledad, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 320, -1, -1));

        lblcorreo.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        lblcorreo.setText("CORREO:");
        panelblanco.add(lblcorreo, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 90, -1, -1));
        panelblanco.add(spinEdad, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 320, 90, -1));

        txtnombre1.setBackground(new java.awt.Color(240, 240, 240));
        txtnombre1.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txtnombre1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtnombre1ActionPerformed(evt);
            }
        });
        panelblanco.add(txtnombre1, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 90, 173, 20));

        lblnombre1.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        lblnombre1.setText("PRIMER NOMBRE:");
        panelblanco.add(lblnombre1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 90, -1, -1));

        lblprovincia.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        lblprovincia.setText("PROVINCIA:");
        panelblanco.add(lblprovincia, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 180, -1, -1));

        listaProvincias.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        listaProvincias.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione", "AZUAY  ", "BOLÍVAR  ", "CAÑAR  ", "CARCHI  ", "CHIMBORAZO  ", "COTOPAXI  ", "EL ORO  ", "ESMERALDAS  ", "GALÁPAGOS  ", "GUAYAS  ", "IMBABURA  ", "LOJA  ", "LOS RÍOS  ", "MANABÍ  ", "MORONA SANTIAGO  ", "NAPO  ", "ORELLANA  ", "PASTAZA  ", "PICHINCHA  ", "SANTA ELENA  ", "SANTO DOMINGO DE LOS TSÁCHILAS  ", "SUCUMBÍOS  ", "TUNGURAHUA  ", "ZAMORA CHINCHIPE" }));
        listaProvincias.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                listaProvinciasActionPerformed(evt);
            }
        });
        panelblanco.add(listaProvincias, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 180, 176, -1));

        txttelefono.setBackground(new java.awt.Color(240, 240, 240));
        txttelefono.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txttelefono.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txttelefonoActionPerformed(evt);
            }
        });
        panelblanco.add(txttelefono, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 140, 170, 20));

        lbltelefono.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        lbltelefono.setText("TELEFONO:");
        panelblanco.add(lbltelefono, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 140, -1, -1));

        lblsexo.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        lblsexo.setText("SEXO:");
        panelblanco.add(lblsexo, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 270, -1, -1));

        btneditarperfil.setBackground(new java.awt.Color(0, 102, 153));
        btneditarperfil.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btneditarperfil.setForeground(new java.awt.Color(255, 255, 255));
        btneditarperfil.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/IconEditPerfil.png"))); // NOI18N
        btneditarperfil.setText("    EDITAR PERFIL");
        btneditarperfil.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        btneditarperfil.setBorderPainted(false);
        btneditarperfil.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btneditarperfil.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btneditarperfil.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btneditarperfilActionPerformed(evt);
            }
        });
        panelblanco.add(btneditarperfil, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 380, 230, 40));

        lblnombre2.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        lblnombre2.setText("SEGUNDO NOMBRE:");
        panelblanco.add(lblnombre2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 130, -1, -1));

        txtnombre2.setBackground(new java.awt.Color(240, 240, 240));
        txtnombre2.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txtnombre2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtnombre2ActionPerformed(evt);
            }
        });
        panelblanco.add(txtnombre2, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 130, 173, 20));

        lblapellido1.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        lblapellido1.setText("PRIMER APELLIDO:");
        panelblanco.add(lblapellido1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 180, -1, -1));

        lblapellido2.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        lblapellido2.setText("SEGUNDO APELLIDO:");
        panelblanco.add(lblapellido2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 230, -1, -1));

        txtapellido1.setBackground(new java.awt.Color(240, 240, 240));
        txtapellido1.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txtapellido1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtapellido1ActionPerformed(evt);
            }
        });
        panelblanco.add(txtapellido1, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 180, 173, 20));

        txtapellido2.setBackground(new java.awt.Color(240, 240, 240));
        txtapellido2.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txtapellido2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtapellido2ActionPerformed(evt);
            }
        });
        panelblanco.add(txtapellido2, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 230, 173, 20));

        txtcorreo.setBackground(new java.awt.Color(240, 240, 240));
        txtcorreo.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txtcorreo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtcorreoActionPerformed(evt);
            }
        });
        panelblanco.add(txtcorreo, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 90, 173, 20));

        lblniveleducativo.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        lblniveleducativo.setText("NIVEL EDUCATIVO:");
        panelblanco.add(lblniveleducativo, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 230, -1, -1));

        listaniveleducativo.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        listaniveleducativo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "EDUCACION INCIAL", "BASICA", "BACHILLERATO", " " }));
        listaniveleducativo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                listaniveleducativoActionPerformed(evt);
            }
        });
        panelblanco.add(listaniveleducativo, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 230, 176, -1));

        JCSexo.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        JCSexo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione", "MASCULINO", "FEMENINO", " " }));
        JCSexo.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        JCSexo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JCSexoActionPerformed(evt);
            }
        });
        panelblanco.add(JCSexo, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 270, 176, -1));

        lblniveleducativo1.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        lblniveleducativo1.setText("SUBIR FOTO DE PERFIL:");
        panelblanco.add(lblniveleducativo1, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 280, -1, -1));

        jLabel2.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
         // NOI18N
        jLabel2.setText("SUBIR IMAGEN");
        panelblanco.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 290, 90, 20));

        btn_subirimagen.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/CambiaFoto.png"))); // NOI18N
        btn_subirimagen.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btn_subirimagen.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_subirimagenActionPerformed(evt);
            }
        });
        panelblanco.add(btn_subirimagen, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 280, 170, 40));

        btncambiarcontra.setBackground(new java.awt.Color(0, 102, 153));
        btncambiarcontra.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        btncambiarcontra.setForeground(new java.awt.Color(255, 255, 255));
        btncambiarcontra.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/CambiarC.gif"))); // NOI18N
        btncambiarcontra.setText("    CAMBIAR CONTRASEÑA");
        btncambiarcontra.setBorder(javax.swing.BorderFactory.createMatteBorder(2, 2, 2, 2, new java.awt.Color(153, 153, 153)));
        btncambiarcontra.setBorderPainted(false);
        btncambiarcontra.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btncambiarcontra.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btncambiarcontra.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btncambiarcontraActionPerformed(evt);
            }
        });
        panelblanco.add(btncambiarcontra, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 380, 250, 40));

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

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/perfilTuTlogo.png"))); // NOI18N
        jLabel3.setToolTipText("");
        panelblanco.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 10, -1, -1));

        fondoazul.add(panelblanco, new org.netbeans.lib.awtextra.AbsoluteConstraints(235, 105, 850, 480));
        fondoazul.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        perfil.addAncestorListener(new javax.swing.event.AncestorListener() {
            public void ancestorAdded(javax.swing.event.AncestorEvent evt) {
                perfilAncestorAdded(evt);
            }
            public void ancestorMoved(javax.swing.event.AncestorEvent evt) {
            }
            public void ancestorRemoved(javax.swing.event.AncestorEvent evt) {
            }
        });
        fondoazul.add(perfil, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 60, 100, 100));

        btnsalir.setBackground(new java.awt.Color(0, 102, 153));
        btnsalir.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnsalir.setForeground(new java.awt.Color(255, 255, 255));
        btnsalir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/cerrar_sesion.png"))); // NOI18N
        btnsalir.setText(" CERRAR  SESION");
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

        lblBienvenido.setBackground(new java.awt.Color(0, 102, 153));
        lblBienvenido.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
        lblBienvenido.setForeground(new java.awt.Color(255, 255, 255));
        lblBienvenido.setText("Bienvenido/USER");
        fondoazul.add(lblBienvenido, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 160, -1, 40));

        lblBienvenido1.setBackground(new java.awt.Color(0, 102, 153));
        lblBienvenido1.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
        lblBienvenido1.setForeground(new java.awt.Color(255, 255, 255));
        lblBienvenido1.setText("Bienvenido");
        fondoazul.add(lblBienvenido1, new org.netbeans.lib.awtextra.AbsoluteConstraints(61, 0, 90, 40));

        jlFormulario.setFont(new java.awt.Font("Segoe UI", 1, 32)); // NOI18N
        jlFormulario.setForeground(new java.awt.Color(240, 240, 240));
        jlFormulario.setText("PERFIL");
        fondoazul.add(jlFormulario, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 40, 110, -1));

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

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/LogoKUn60x60.png"))); // NOI18N
        jLabel6.setBorder(new javax.swing.border.MatteBorder(null));
        fondoazul.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(1020, 20, -1, -1));

        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("© KUNTUR @Desarrollo de Software @ TEC Azuay @A, B, J.");
        fondoazul.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 584, -1, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(fondoazul, javax.swing.GroupLayout.DEFAULT_SIZE, 1104, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(fondoazul, javax.swing.GroupLayout.DEFAULT_SIZE, 600, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void perfilAncestorAdded(javax.swing.event.AncestorEvent evt) {//GEN-FIRST:event_perfilAncestorAdded
        // TODO add your handling code here:
    }//GEN-LAST:event_perfilAncestorAdded

    private void txtnombre1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtnombre1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtnombre1ActionPerformed

    private void listaProvinciasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_listaProvinciasActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_listaProvinciasActionPerformed

    private void txttelefonoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txttelefonoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txttelefonoActionPerformed

    private void btneditarperfilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btneditarperfilActionPerformed
        String telefono = txttelefono.getText().trim();
        if (telefono.isEmpty()) {
            JOptionPane.showMessageDialog(this, " Error: El campo de teléfono no puede estar vacío.");
            return;
        }

        // Validar que el teléfono tenga un formato válido (ejemplo: 10 dígitos)
        if (!telefono.matches("\\d{10}")) {
            JOptionPane.showMessageDialog(this, " Error: El teléfono debe tener 10 dígitos.");
            return;
        }

        // Actualizar los datos del estudiante
        tutorActual.setTelefono(telefono);

        // Guardar los cambios en la base de datos
        TutoresCRUD tutorCRUD = new TutoresCRUD();
        int resultado = tutorCRUD.actualizarTutor(tutorActual);

        if (resultado == 1) {
            JOptionPane.showMessageDialog(this, "Perfil actualizado correctamente.");
            // Recargar la imagen si se actualiza el perfil
            cargarImagenAlInicio(perfil);
        } else {
            JOptionPane.showMessageDialog(this, "Error: No se pudo actualizar el perfil.");
        }
    }//GEN-LAST:event_btneditarperfilActionPerformed

    private void txtnombre2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtnombre2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtnombre2ActionPerformed

    private void txtapellido1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtapellido1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtapellido1ActionPerformed

    private void txtapellido2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtapellido2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtapellido2ActionPerformed

    private void txtcorreoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtcorreoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtcorreoActionPerformed

    private void listaniveleducativoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_listaniveleducativoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_listaniveleducativoActionPerformed

    private void JCSexoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JCSexoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_JCSexoActionPerformed

    private void btn_subirimagenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_subirimagenActionPerformed
        JFileChooser fileChooser = new JFileChooser();
        int result = fileChooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            try {
                // Validar que el tutor exista
                if (tutorActual == null) {
                    JOptionPane.showMessageDialog(this, "Error: Primero debe cargar el perfil del tutor");
                    return;
                }

                FileInputStream fis = new FileInputStream(selectedFile);
                byte[] buffer = new byte[(int) selectedFile.length()];
                fis.read(buffer);
                fis.close();

                imagenSeleccionadaBytes = buffer;

                // Cargar imagen en el JLabel
                cargarImagen(imagenSeleccionadaBytes, perfil);

                // Actualizar objeto tutor
                tutorActual.setImagenBytes(imagenSeleccionadaBytes);

                // Guardar en base de datos
                tutorActual.setImagenBytes(imagenSeleccionadaBytes);
                TutoresCRUD tutorCRUD = new TutoresCRUD();
                int resultado = tutorCRUD.actualizarTutor(tutorActual);

                if (resultado == 1) {
                    JOptionPane.showMessageDialog(this, "Imagen actualizada correctamente");
                    // Actualizar la sesión con el tutor actualizado de la base de datos
                    Tutor tutorActualizado = tutorCRUD.obtenerTutorPorCedula(tutorActual.getCedula());
                    Sesion_Usuario.setTutorActual(tutorActualizado);
                    cargarImagen(tutorActualizado.getImagenBytes(), perfil); // Recargar imagen en el JLabel
                } else {
                    JOptionPane.showMessageDialog(this, "Error al guardar en base de datos");
                }

            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Error al leer el archivo: " + ex.getMessage());
            }
        }
        System.out.println("Imagen cargada: " + (tutorActual.getImagenBytes() != null ? "Sí" : "No"));
        System.out.println("Bytes de la imagen: " + tutorActual.getImagenBytes().length);
    }//GEN-LAST:event_btn_subirimagenActionPerformed

    private void btnsalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnsalirActionPerformed
        // TODO add your handling code here:
        Ventana_Inicio ventana = new Ventana_Inicio();
        this.dispose();
        ventana.setVisible(true);
    }//GEN-LAST:event_btnsalirActionPerformed

    private void btncambiarcontraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btncambiarcontraActionPerformed
      Ventana_Cambiar_Contra_Tutores ventana = new Ventana_Cambiar_Contra_Tutores();
        ventana.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btncambiarcontraActionPerformed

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

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Ventana_Perfil_Tutores().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Home2;
    private javax.swing.JComboBox<String> JCSexo;
    private javax.swing.JButton btnRegresar;
    private javax.swing.JToggleButton btn_subirimagen;
    private javax.swing.JButton btncambiarcontra;
    private javax.swing.JButton btneditarperfil;
    private javax.swing.JButton btnsalir;
    private javax.swing.JButton btnsolicitudes;
    private javax.swing.JPanel fondoazul;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jlFormulario;
    private javax.swing.JLabel lblBienvenido;
    private javax.swing.JLabel lblBienvenido1;
    private javax.swing.JLabel lblapellido1;
    private javax.swing.JLabel lblapellido2;
    private javax.swing.JLabel lblcorreo;
    private javax.swing.JLabel lbledad;
    private javax.swing.JLabel lblniveleducativo;
    private javax.swing.JLabel lblniveleducativo1;
    private javax.swing.JLabel lblnombre1;
    private javax.swing.JLabel lblnombre2;
    private javax.swing.JLabel lblprovincia;
    private javax.swing.JLabel lblsexo;
    private javax.swing.JLabel lbltelefono;
    private javax.swing.JComboBox<String> listaProvincias;
    private javax.swing.JComboBox<String> listaniveleducativo;
    private javax.swing.JPanel panelblanco;
    private javax.swing.JLabel perfil;
    private javax.swing.JSpinner spinEdad;
    private javax.swing.JTextField txtapellido1;
    private javax.swing.JTextField txtapellido2;
    private javax.swing.JTextField txtcorreo;
    private javax.swing.JTextField txtnombre1;
    private javax.swing.JTextField txtnombre2;
    private javax.swing.JTextField txttelefono;
    // End of variables declaration//GEN-END:variables
}
