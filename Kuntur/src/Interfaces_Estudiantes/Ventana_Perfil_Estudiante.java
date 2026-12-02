package Interfaces_Estudiantes;

import Interfaces_Inicio.Ventana_Inicio;
import controlador.EstudianteCRUD;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import modelo.Estudiante;
import modelo.Sesion_Usuario;
import javax.swing.JOptionPane;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Arrays; // Importa Arrays para depuración
import javax.swing.JLabel;
import javax.swing.SwingConstants;

public class Ventana_Perfil_Estudiante extends javax.swing.JFrame {

    private Estudiante estudianteActual;
    private byte[] imagenSeleccionadaBytes;

    public Ventana_Perfil_Estudiante() {
        initComponents();
        setResizable(false);
        this.setSize(1100, 600);
        this.setLocationRelativeTo(null);
        estudianteActual = Sesion_Usuario.getEstudianteActual();
        lblBienvenido.setText(estudianteActual.getNombre1() + " " + estudianteActual.getApellido1());
        if (estudianteActual == null) {
            JOptionPane.showMessageDialog(this, "Error: No se pudo cargar el perfil del estudiante.");
            Ventana_Inicio ventana = new Ventana_Inicio();
            this.dispose();
            ventana.setVisible(true);
            return;
        } else {
            cargarDatosEstudiante();
            cargarImagenAlInicio(jLabel3);
        }

        // Hacer campos no editables
        txtnombre1.setEditable(false);
        spinEdad.setEnabled(false);
        listaProvincias.setEnabled(false);
        JCsexo.setEditable(false);
        listaniveleducativo.setEnabled(false);
        // Teléfono y correo permanecen editables
        txttelefono.setEditable(true);
        txtcorreo.setEditable(true);
        lblBienvenido.setHorizontalAlignment(SwingConstants.CENTER); // Centra horizontalmente
        lblBienvenido.setVerticalAlignment(SwingConstants.CENTER);   // Centra verticalmente
        lblBienvenido1.setHorizontalAlignment(SwingConstants.CENTER); // Centra horizontalmente
        lblBienvenido1.setVerticalAlignment(SwingConstants.CENTER);   // Centra verticalmente

    }

    private void cargarDatosEstudiante() {
        txtnombre1.setText(estudianteActual.getNombre1().toUpperCase() + " " + estudianteActual.getNombre2().toUpperCase() + " " + estudianteActual.getApellido1().toUpperCase() + " " + estudianteActual.getApellido2().toUpperCase());
        txtcorreo.setText(estudianteActual.getCorreo());
        txttelefono.setText(estudianteActual.getTelefono());
        spinEdad.setText(String.valueOf(estudianteActual.getEdad()));
        listaProvincias.setText(estudianteActual.getProvincia().toUpperCase());
        listaniveleducativo.setText(estudianteActual.getNivelEducativo().toString().toUpperCase());
        JCsexo.setText(estudianteActual.getSexo().toUpperCase());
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

    private void cargarImagenAlInicio(JLabel label) {
        if (estudianteActual != null && estudianteActual.getImagenBytes() != null) {
            cargarImagen(estudianteActual.getImagenBytes(), label);
        } else {
            // Carga una imagen por defecto desde los recursos (asegúrate de que la ruta sea correcta)
            label.setIcon(new ImageIcon(getClass().getResource("")));
            System.out.println("Cargando imagen por defecto."); // Depuración
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        fondoazul = new javax.swing.JPanel();
        panelblanco = new javax.swing.JPanel();
        lblcorreo = new javax.swing.JLabel();
        txtnombre1 = new javax.swing.JTextField();
        lbledad = new javax.swing.JLabel();
        lblnombre1 = new javax.swing.JLabel();
        lblprovincia = new javax.swing.JLabel();
        txttelefono = new javax.swing.JTextField();
        lbltelefono = new javax.swing.JLabel();
        lblsexo = new javax.swing.JLabel();
        btneditarperfil = new javax.swing.JButton();
        btnsalir2 = new javax.swing.JButton();
        txtcorreo = new javax.swing.JTextField();
        lblniveleducativo = new javax.swing.JLabel();
        lblniveleducativo1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        btn_subirimagen = new javax.swing.JToggleButton();
        listaProvincias = new javax.swing.JTextField();
        listaniveleducativo = new javax.swing.JTextField();
        JCsexo = new javax.swing.JTextField();
        spinEdad = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jlFormulario = new javax.swing.JLabel();
        btnsalir = new javax.swing.JButton();
        lblBienvenido = new javax.swing.JLabel();
        lblBienvenido1 = new javax.swing.JLabel();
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
        fondoazul.setPreferredSize(new java.awt.Dimension(1000, 500));
        fondoazul.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        panelblanco.setBackground(new java.awt.Color(255, 255, 255));
        panelblanco.setMaximumSize(new java.awt.Dimension(850, 480));
        panelblanco.setMinimumSize(new java.awt.Dimension(850, 480));
        panelblanco.setPreferredSize(new java.awt.Dimension(850, 480));
        panelblanco.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblcorreo.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        lblcorreo.setForeground(new java.awt.Color(0, 0, 0));
        lblcorreo.setText("CORREO:");
        panelblanco.add(lblcorreo, new org.netbeans.lib.awtextra.AbsoluteConstraints(278, 83, -1, -1));

        txtnombre1.setBackground(new java.awt.Color(255, 255, 255));
        txtnombre1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txtnombre1.setBorder(null);
        txtnombre1.setDisabledTextColor(new java.awt.Color(0, 0, 0));
        txtnombre1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtnombre1ActionPerformed(evt);
            }
        });
        panelblanco.add(txtnombre1, new org.netbeans.lib.awtextra.AbsoluteConstraints(365, 41, 339, 25));

        lbledad.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        lbledad.setForeground(new java.awt.Color(0, 0, 0));
        lbledad.setText("EDAD:");
        panelblanco.add(lbledad, new org.netbeans.lib.awtextra.AbsoluteConstraints(301, 276, -1, -1));

        lblnombre1.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        lblnombre1.setForeground(new java.awt.Color(0, 0, 0));
        lblnombre1.setText("NOMBRE:");
        panelblanco.add(lblnombre1, new org.netbeans.lib.awtextra.AbsoluteConstraints(277, 44, -1, -1));

        lblprovincia.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        lblprovincia.setForeground(new java.awt.Color(0, 0, 0));
        lblprovincia.setText("PROVINCIA:");
        panelblanco.add(lblprovincia, new org.netbeans.lib.awtextra.AbsoluteConstraints(261, 158, -1, -1));

        txttelefono.setBackground(new java.awt.Color(255, 255, 255));
        txttelefono.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txttelefono.setBorder(null);
        txttelefono.setDisabledTextColor(new java.awt.Color(0, 0, 0));
        txttelefono.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txttelefonoActionPerformed(evt);
            }
        });
        panelblanco.add(txttelefono, new org.netbeans.lib.awtextra.AbsoluteConstraints(371, 117, 339, 23));

        lbltelefono.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        lbltelefono.setForeground(new java.awt.Color(0, 0, 0));
        lbltelefono.setText("TELEFONO:");
        panelblanco.add(lbltelefono, new org.netbeans.lib.awtextra.AbsoluteConstraints(263, 121, -1, -1));

        lblsexo.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        lblsexo.setForeground(new java.awt.Color(0, 0, 0));
        lblsexo.setText("SEXO:");
        panelblanco.add(lblsexo, new org.netbeans.lib.awtextra.AbsoluteConstraints(301, 238, -1, -1));

        btneditarperfil.setBackground(new java.awt.Color(0, 153, 204));
        btneditarperfil.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        btneditarperfil.setForeground(new java.awt.Color(255, 255, 255));
        btneditarperfil.setText("EDITAR PERFIL");
        btneditarperfil.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        btneditarperfil.setBorderPainted(false);
        btneditarperfil.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btneditarperfil.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btneditarperfilActionPerformed(evt);
            }
        });
        panelblanco.add(btneditarperfil, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 392, 180, 32));

        btnsalir2.setBackground(new java.awt.Color(0, 153, 204));
        btnsalir2.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        btnsalir2.setForeground(new java.awt.Color(255, 255, 255));
        btnsalir2.setText("CAMBIAR CONTRASEÑA");
        btnsalir2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        btnsalir2.setBorderPainted(false);
        btnsalir2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnsalir2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnsalir2ActionPerformed(evt);
            }
        });
        panelblanco.add(btnsalir2, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 392, 180, 32));

        txtcorreo.setBackground(new java.awt.Color(255, 255, 255));
        txtcorreo.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txtcorreo.setBorder(null);
        txtcorreo.setDisabledTextColor(new java.awt.Color(0, 0, 0));
        txtcorreo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtcorreoActionPerformed(evt);
            }
        });
        panelblanco.add(txtcorreo, new org.netbeans.lib.awtextra.AbsoluteConstraints(371, 78, 339, 24));

        lblniveleducativo.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        lblniveleducativo.setForeground(new java.awt.Color(0, 0, 0));
        lblniveleducativo.setText("NIVEL EDUCATIVO:");
        panelblanco.add(lblniveleducativo, new org.netbeans.lib.awtextra.AbsoluteConstraints(209, 199, -1, -1));

        lblniveleducativo1.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        lblniveleducativo1.setForeground(new java.awt.Color(0, 0, 0));
        lblniveleducativo1.setText("SUBIR FOTO DE PERFIL:");
        panelblanco.add(lblniveleducativo1, new org.netbeans.lib.awtextra.AbsoluteConstraints(173, 314, -1, -1));

         // NOI18N
        jLabel2.setText("SUBIR IMAGEN");
        panelblanco.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(381, 313, 110, 20));

        btn_subirimagen.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_subirimagenActionPerformed(evt);
            }
        });
        panelblanco.add(btn_subirimagen, new org.netbeans.lib.awtextra.AbsoluteConstraints(371, 313, 120, 20));

        listaProvincias.setBackground(new java.awt.Color(255, 255, 255));
        listaProvincias.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        listaProvincias.setBorder(null);
        listaProvincias.setDisabledTextColor(new java.awt.Color(0, 0, 0));
        listaProvincias.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                listaProvinciasActionPerformed(evt);
            }
        });
        panelblanco.add(listaProvincias, new org.netbeans.lib.awtextra.AbsoluteConstraints(371, 156, 339, 22));

        listaniveleducativo.setBackground(new java.awt.Color(255, 255, 255));
        listaniveleducativo.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        listaniveleducativo.setBorder(null);
        listaniveleducativo.setDisabledTextColor(new java.awt.Color(0, 0, 0));
        panelblanco.add(listaniveleducativo, new org.netbeans.lib.awtextra.AbsoluteConstraints(371, 198, 339, -1));

        JCsexo.setBackground(new java.awt.Color(255, 255, 255));
        JCsexo.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        JCsexo.setBorder(null);
        JCsexo.setDisabledTextColor(new java.awt.Color(0, 0, 0));
        panelblanco.add(JCsexo, new org.netbeans.lib.awtextra.AbsoluteConstraints(371, 237, 339, -1));

        spinEdad.setBackground(new java.awt.Color(255, 255, 255));
        spinEdad.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        spinEdad.setBorder(null);
        spinEdad.setDisabledTextColor(new java.awt.Color(0, 0, 0));
        panelblanco.add(spinEdad, new org.netbeans.lib.awtextra.AbsoluteConstraints(371, 275, 339, -1));

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/file (1).png"))); // NOI18N
        panelblanco.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 0, 600, 480));

        fondoazul.add(panelblanco, new org.netbeans.lib.awtextra.AbsoluteConstraints(215, 60, 850, -1));
        fondoazul.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(166, 10, -1, -1));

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

        jlFormulario.setFont(new java.awt.Font("SansSerif", 1, 32)); // NOI18N
        jlFormulario.setForeground(new java.awt.Color(255, 255, 255));
        jlFormulario.setText("PERFIL");
        fondoazul.add(jlFormulario, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 10, -1, -1));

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

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(fondoazul, javax.swing.GroupLayout.PREFERRED_SIZE, 1100, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(fondoazul, javax.swing.GroupLayout.PREFERRED_SIZE, 600, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtnombre1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtnombre1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtnombre1ActionPerformed

    private void txttelefonoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txttelefonoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txttelefonoActionPerformed

    private void btneditarperfilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btneditarperfilActionPerformed
        String telefono = txttelefono.getText().trim();
        if (telefono.isEmpty()) {
            JOptionPane.showMessageDialog(this, " Error: El campo de teléfono no puede estar vacío.");
            return;
        }

        if (!telefono.matches("\\d{10}")) {
            JOptionPane.showMessageDialog(this, " Error: El teléfono debe tener 10 dígitos.");
            return;
        }

        estudianteActual.setTelefono(telefono);
        EstudianteCRUD estudianteCRUD = new EstudianteCRUD();
        int resultado = estudianteCRUD.actualizarEstudiante(estudianteActual);

        if (resultado == 1) {
            JOptionPane.showMessageDialog(this, "Perfil actualizado correctamente.");
            cargarImagenAlInicio(jLabel3);
        } else {
            JOptionPane.showMessageDialog(this, "Error: No se pudo actualizar el perfil.");
        }
    }//GEN-LAST:event_btneditarperfilActionPerformed

    private void btnsalir2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnsalir2ActionPerformed
        // TODO add your handling code here:
        Ventana_Cambiar_Contraseña_Estudiantes ventana = new Ventana_Cambiar_Contraseña_Estudiantes();
        this.dispose();
        ventana.setSize(1100, 600);
        ventana.setVisible(true);;

    }//GEN-LAST:event_btnsalir2ActionPerformed

    private void txtcorreoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtcorreoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtcorreoActionPerformed

    private void btn_subirimagenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_subirimagenActionPerformed
        JFileChooser fileChooser = new JFileChooser();
        int result = fileChooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            try {
                // Leer todos los bytes del archivo correctamente
                imagenSeleccionadaBytes = Files.readAllBytes(selectedFile.toPath());
                cargarImagen(imagenSeleccionadaBytes, jLabel3);
                estudianteActual.setImagenBytes(imagenSeleccionadaBytes);

                EstudianteCRUD estudianteCRUD = new EstudianteCRUD();
                estudianteCRUD.actualizarEstudiante(estudianteActual);

                // Actualizar el estudiante en la sesión
                Sesion_Usuario.setEstudianteActual(estudianteCRUD.obtenerEstudiantePorCedula(estudianteActual.getCedula()));

                JOptionPane.showMessageDialog(this, "Imagen actualizada correctamente.");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Error al leer el archivo.");
            }
        }
    }//GEN-LAST:event_btn_subirimagenActionPerformed

    private void jLabel3AncestorAdded(javax.swing.event.AncestorEvent evt) {//GEN-FIRST:event_jLabel3AncestorAdded
        cargarImagenAlInicio(jLabel3);
    }//GEN-LAST:event_jLabel3AncestorAdded

    private void btnsalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnsalirActionPerformed
        // TODO add your handling code here:
        Ventana_Inicio ventana = new Ventana_Inicio();
        this.dispose();
        ventana.setVisible(true);
    }//GEN-LAST:event_btnsalirActionPerformed

    private void listaProvinciasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_listaProvinciasActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_listaProvinciasActionPerformed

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

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Ventana_Perfil_Estudiante().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Home;
    private javax.swing.JButton Home1;
    private javax.swing.JButton Home2;
    private javax.swing.JButton Home3;
    private javax.swing.JButton Home4;
    private javax.swing.JTextField JCsexo;
    private javax.swing.JToggleButton btn_subirimagen;
    private javax.swing.JButton btneditarperfil;
    private javax.swing.JButton btnsalir;
    private javax.swing.JButton btnsalir2;
    private javax.swing.JPanel fondoazul;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jlFormulario;
    private javax.swing.JLabel lblBienvenido;
    private javax.swing.JLabel lblBienvenido1;
    private javax.swing.JLabel lblcorreo;
    private javax.swing.JLabel lbledad;
    private javax.swing.JLabel lblniveleducativo;
    private javax.swing.JLabel lblniveleducativo1;
    private javax.swing.JLabel lblnombre1;
    private javax.swing.JLabel lblprovincia;
    private javax.swing.JLabel lblsexo;
    private javax.swing.JLabel lbltelefono;
    private javax.swing.JTextField listaProvincias;
    private javax.swing.JTextField listaniveleducativo;
    private javax.swing.JPanel panelblanco;
    private javax.swing.JTextField spinEdad;
    private javax.swing.JTextField txtcorreo;
    private javax.swing.JTextField txtnombre1;
    private javax.swing.JTextField txttelefono;
    // End of variables declaration//GEN-END:variables
}
