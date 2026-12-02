package Interfaces_Estudiantes;

import Interfaces_Inicio.Ventana_Inicio;
import com.db4o.Db4o;
import com.db4o.ObjectContainer;
import com.db4o.ObjectSet;
import modelo.Estudiante;
import controlador.AsignacionesCRUD;
import controlador.HorariosCRUD;
import controlador.MateriasCRUD;
import controlador.TutoriaCRUD;
import java.awt.Dimension;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.Horarios;
import modelo.Sesion_Usuario;
import modelo.Tutoria;
import modelo.Validaciones;
import javax.swing.JLabel;
import java.awt.Image;
import java.awt.event.ItemEvent;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAccessor;
import java.util.Calendar;
import javax.swing.ImageIcon;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import modelo.Materias;
import modelo.Tutor;

public class Ventana_Tutorias_Estudiante extends javax.swing.JFrame {

    private Estudiante estudianteActual;
    private Tutoria tutoria;
    DefaultTableModel modeloTabla = new DefaultTableModel();

    public Ventana_Tutorias_Estudiante(Tutoria tutoria) {
        // Obtener el Estudiante desde la sesión
        this.estudianteActual = Sesion_Usuario.getEstudianteActual();  // Se obtiene el Estudiante desde la sesión
        initComponents();
        lblBienvenido.setText(estudianteActual.getNombre1().toUpperCase() + " " + estudianteActual.getApellido1().toUpperCase());
        Tutoria tut = tutoria;
        System.out.println(tut);

        // Definir las columnas de la tabla
        String[] columnas = {"Id", "MATERIA", "TEMA", "NIVEL EDUCATIVO", "FECHA", "HORARIO"};
        DefaultTableModel modelo = new DefaultTableModel(null, columnas);
        jTable2.setModel(modelo);

        DefaultTableCellRenderer centrado = new DefaultTableCellRenderer();
        centrado.setHorizontalAlignment(DefaultTableCellRenderer.CENTER);
        for (int i = 0; i < jTable2.getColumnCount(); i++) {
            jTable2.getColumnModel().getColumn(i).setCellRenderer(centrado);
        }
        int[] anchos = {100, 150, 180, 50, 40, 30}; // Definir anchos personalizados

        for (int i = 0; i < jTable2.getColumnCount(); i++) {
            jTable2.getColumnModel().getColumn(i).setPreferredWidth(anchos[i]);
        }

        String estudianteNombreCompleto = estudianteActual.getNombre1() + " " + estudianteActual.getApellido1();
        estudianteNombreCompleto = estudianteNombreCompleto.trim().toUpperCase();

        // Cargar las solicitudes en la tabla
        mostrarDatosTutoria(tutoria);
        cargarMateriasEnComboBox();
        cargarTutoresEnComboBox();

        // Configuración adicional de la ventana
        setResizable(false);
        this.setSize(1100, 600);
        this.setLocationRelativeTo(null);
        cargarImagenAlInicio(jLabel4);

        CrearId();

        // Listener para cargar materias al seleccionar nivel educativo
        listaNiveleducativo.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                String nivelSeleccionado = (String) listaNiveleducativo.getSelectedItem();
                cargarMateriasPorNivel(nivelSeleccionado);
            }
        });

        // Listener para cargar tutores al seleccionar una materia
        listaMaterias.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                String materiaSeleccionada = (String) listaMaterias.getSelectedItem();
                cargarTutoresPorMateria(materiaSeleccionada);
            }
        });

        listaNiveleducativo.setSelectedItem(tutoria.getNivelEducativo());
        listahorainicio.setSelectedItem(tutoria.getHorario().getHoraInicio());
        listahorafin.setSelectedItem(tutoria.getHorario().getHoraFin());
        jDateChooser.setDate(tutoria.getHorario().getFecha());
        listaMaterias.setSelectedItem(tutoria.getNombreMateria());
        txtTemaTuto.setText(tutoria.getTemaTuto());
        cargarSolicitudesEnTabla();
        lblBienvenido.setHorizontalAlignment(SwingConstants.CENTER); // Centra horizontalmente
        lblBienvenido.setVerticalAlignment(SwingConstants.CENTER);   // Centra verticalmente
        lblBienvenido1.setHorizontalAlignment(SwingConstants.CENTER); // Centra horizontalmente
        lblBienvenido1.setVerticalAlignment(SwingConstants.CENTER);   // Centra verticalmente
        jTable2.setDefaultEditor(Object.class, null);  // Deshabilitar la edición
        jTable2.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        jTable2.getTableHeader().setReorderingAllowed(false);
        JTableHeader header = jTable2.getTableHeader();
        header.setPreferredSize(new Dimension(header.getWidth(), 25));
    }

    public Ventana_Tutorias_Estudiante() {
        // Obtener el Estudiante desde la sesión
        this.estudianteActual = Sesion_Usuario.getEstudianteActual();  // Se obtiene el Estudiante desde la sesión
        initComponents();
        lblBienvenido.setText(estudianteActual.getNombre1().toUpperCase() + " " + estudianteActual.getApellido1().toUpperCase());
        // Definir las columnas de la tabla
        String[] columnas = {"Id", "MATERIA", "TEMA", "NIVEL EDUCATIVO", "FECHA", "HORARIO"};
        DefaultTableModel modelo = new DefaultTableModel(null, columnas);
        jTable2.setModel(modelo);

        DefaultTableCellRenderer centrado = new DefaultTableCellRenderer();
        centrado.setHorizontalAlignment(DefaultTableCellRenderer.CENTER);
        for (int i = 0; i < jTable2.getColumnCount(); i++) {
            jTable2.getColumnModel().getColumn(i).setCellRenderer(centrado);
        }
        int[] anchos = {100, 150, 180, 100, 40, 30}; // Definir anchos personalizados

        for (int i = 0; i < jTable2.getColumnCount(); i++) {
            jTable2.getColumnModel().getColumn(i).setPreferredWidth(anchos[i]);
        }

        String estudianteNombreCompleto = estudianteActual.getNombre1() + " " + estudianteActual.getApellido1();
        estudianteNombreCompleto = estudianteNombreCompleto.trim().toUpperCase();
        // Cargar las solicitudes en la tabla
        cargarSolicitudesEnTabla();

        // Configuración adicional de la ventana
        setResizable(false);
        this.setSize(1100, 600);
        this.setLocationRelativeTo(null);

        cargarImagenAlInicio(jLabel4);

        CrearId();
        // Listener para cargar materias al seleccionar nivel educativo
        listaNiveleducativo.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                String nivelSeleccionado = (String) listaNiveleducativo.getSelectedItem();
                cargarMateriasPorNivel(nivelSeleccionado);
            }
        });

// Listener para cargar tutores al seleccionar una materia
        listaMaterias.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                String materiaSeleccionada = (String) listaMaterias.getSelectedItem();
                cargarTutoresPorMateria(materiaSeleccionada);
            }
        });

        jTable2.setDefaultEditor(Object.class, null);  // Deshabilitar la edición
        jTable2.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        jTable2.getTableHeader().setReorderingAllowed(false);
        lblBienvenido.setHorizontalAlignment(SwingConstants.CENTER); // Centra horizontalmente
        lblBienvenido.setVerticalAlignment(SwingConstants.CENTER);   // Centra verticalmente
        lblBienvenido1.setHorizontalAlignment(SwingConstants.CENTER); // Centra horizontalmente
        lblBienvenido1.setVerticalAlignment(SwingConstants.CENTER);   // Centra verticalmente
        jTable2.setDefaultEditor(Object.class, null);  // Deshabilitar la edición
        jTable2.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        jTable2.getTableHeader().setReorderingAllowed(false);
        JTableHeader header = jTable2.getTableHeader();
        header.setPreferredSize(new Dimension(header.getWidth(), 25));

    }

    private void CrearId() {
        // Generar código único para la tutoría
        ObjectContainer Base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());
        Tutoria tamaño = new Tutoria();
        ObjectSet<Tutoria> resultado = Base.get(tamaño);
        int numTutotoria = resultado.size();
        numTutotoria += 1;
        String codigoTutoria = "TUTO-" + numTutotoria;
        Base.close();

        TutoriaCRUD materiasCRUD = new TutoriaCRUD();
        if (materiasCRUD.comprobarTutoria(codigoTutoria) > 0) {
            numTutotoria += 1;
            String nuevocodigoTutoria = "TUTO-" + numTutotoria;
            txtIdTutoria.setText(nuevocodigoTutoria);
        } else {
            txtIdTutoria.setText(codigoTutoria);
        }
        Base.close();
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
        jLabel4 = new javax.swing.JLabel();
        jlFormulario = new javax.swing.JLabel();
        lblBienvenido = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        listahorainicio = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtTemaTuto = new javax.swing.JTextField();
        listahorafin = new javax.swing.JComboBox<>();
        listaNiveleducativo = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        listaTutores = new javax.swing.JComboBox<>();
        jLabel7 = new javax.swing.JLabel();
        jDateChooser = new com.toedter.calendar.JDateChooser();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        listaMaterias = new javax.swing.JComboBox<>();
        txtIdTutoria = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        jBSolicitar = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        lblBienvenido1 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        btnsalir = new javax.swing.JButton();
        Home = new javax.swing.JButton();
        Home1 = new javax.swing.JButton();
        Home2 = new javax.swing.JButton();
        Home3 = new javax.swing.JButton();
        Home4 = new javax.swing.JButton();
        jLabel13 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMaximumSize(new java.awt.Dimension(1100, 600));
        setResizable(false);

        fondoazul.setBackground(new java.awt.Color(0, 153, 204));
        fondoazul.setPreferredSize(new java.awt.Dimension(1000, 500));
        fondoazul.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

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

        jlFormulario.setBackground(new java.awt.Color(0, 153, 204));
        jlFormulario.setFont(new java.awt.Font("Segoe UI", 1, 32)); // NOI18N
        jlFormulario.setForeground(new java.awt.Color(255, 255, 255));
        jlFormulario.setText("CREA TUS TUTORIAS");
        fondoazul.add(jlFormulario, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 10, 320, 40));

        lblBienvenido.setBackground(new java.awt.Color(0, 153, 204));
        lblBienvenido.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
        lblBienvenido.setForeground(new java.awt.Color(255, 255, 255));
        lblBienvenido.setText("Bienvenido/USER");
        fondoazul.add(lblBienvenido, new org.netbeans.lib.awtextra.AbsoluteConstraints(2, 140, 210, 40));

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setMaximumSize(new java.awt.Dimension(850, 480));
        jPanel2.setMinimumSize(new java.awt.Dimension(850, 480));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        listahorainicio.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        listahorainicio.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione", "07:00", "08:00", "09:00", "10:00", "11:00", "12:00", "13:00", "14:00", "15:00", "16:00", "17:00", "18:00", "19:00", "20:00", "21:00", " ", " " }));
        listahorainicio.setToolTipText("");
        jPanel2.add(listahorainicio, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 110, 170, -1));

        jLabel2.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel2.setText("Hora Inicio:");
        jPanel2.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 110, -1, -1));

        jLabel3.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel3.setText("Tema:");
        jPanel2.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 110, -1, -1));

        txtTemaTuto.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jPanel2.add(txtTemaTuto, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 110, 170, -1));

        listahorafin.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        listahorafin.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione", "08:00", "09:00", "10:00", "11:00", "12:00", "13:00", "14:00", "15:00", "16:00", "17:00", "18:00", "19:00", "20:00", "21:00", "22:00" }));
        jPanel2.add(listahorafin, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 150, 170, -1));

        listaNiveleducativo.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        listaNiveleducativo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione", "EDUCACION INICIAL", "EDUCACION GENERAL BASICA", "BACHILLERATO" }));
        jPanel2.add(listaNiveleducativo, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 70, 170, -1));

        jLabel5.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel5.setText("Hora Fin:");
        jPanel2.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 150, -1, -1));

        jLabel6.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel6.setText("Nivel educativo:");
        jPanel2.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 70, -1, 20));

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
        jTable2.setEnabled(false);
        jTable2.setRowHeight(25);
        jTable2.setShowHorizontalLines(true);
        jScrollPane3.setViewportView(jTable2);

        jPanel2.add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 210, 850, 270));

        listaTutores.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        listaTutores.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione" }));
        jPanel2.add(listaTutores, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 150, 170, -1));

        jLabel7.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel7.setText("ID Tutoria");
        jPanel2.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 30, -1, -1));

        jDateChooser.setBackground(new java.awt.Color(102, 255, 255));
        jDateChooser.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jPanel2.add(jDateChooser, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 30, 170, -1));

        jLabel8.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel8.setText("Materias:");
        jPanel2.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 70, -1, -1));

        jLabel9.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel9.setText("Tutor:");
        jPanel2.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 150, -1, -1));

        listaMaterias.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        listaMaterias.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione" }));
        jPanel2.add(listaMaterias, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 70, 170, -1));

        txtIdTutoria.setEditable(false);
        jPanel2.add(txtIdTutoria, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 30, 170, -1));

        jLabel10.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel10.setText("Fecha:");
        jPanel2.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 30, -1, -1));

        jBSolicitar.setBackground(new java.awt.Color(0, 153, 204));
        jBSolicitar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jBSolicitar.setForeground(new java.awt.Color(255, 255, 255));
        jBSolicitar.setText("  SOLICITAR");
        jBSolicitar.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jBSolicitar.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jBSolicitar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBSolicitarActionPerformed(evt);
            }
        });
        jPanel2.add(jBSolicitar, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 100, 130, 40));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/icons8-carpeta.gif"))); // NOI18N
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 40, -1, -1));

        jLabel12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/file (1).png"))); // NOI18N
        jPanel2.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 0, 600, 480));

        fondoazul.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(215, 60, 850, 480));

        lblBienvenido1.setBackground(new java.awt.Color(0, 153, 204));
        lblBienvenido1.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
        lblBienvenido1.setForeground(new java.awt.Color(255, 255, 255));
        lblBienvenido1.setText("Bienvenido");
        fondoazul.add(lblBienvenido1, new org.netbeans.lib.awtextra.AbsoluteConstraints(2, 0, 210, 40));

        jLabel11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/LogoKUn60x60.png"))); // NOI18N
        fondoazul.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(1000, 0, 60, 60));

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

        jLabel13.setForeground(new java.awt.Color(255, 255, 255));
        jLabel13.setText("© KUNTUR @Desarrollo de Software @ TEC Azuay @A, B, J.");
        fondoazul.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 542, -1, -1));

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

    private void jLabel4AncestorAdded(javax.swing.event.AncestorEvent evt) {//GEN-FIRST:event_jLabel4AncestorAdded
        cargarImagenAlInicio(jLabel4);
    }//GEN-LAST:event_jLabel4AncestorAdded

    private void jBSolicitarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBSolicitarActionPerformed
        // TODO add your handling code here:
        TutoriaCRUD tutoriaCRUD = new TutoriaCRUD();
        HorariosCRUD horariosCRUD = new HorariosCRUD();

        // Obtener el código de la tutoría ingresado
        int error = tutoriaCRUD.comprobarTutoria(txtIdTutoria.getText());
        if (error == 0) {
            CrearId();

            // Verificar que existan datos en los ComboBox
            String codTuto = txtIdTutoria.getText();
            if (listaMaterias.getSelectedItem() == null) {
                JOptionPane.showMessageDialog(null, "No existen materias, agregue una.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            String nombreMateria = listaMaterias.getSelectedItem().toString();

            if (listaTutores.getSelectedItem() == null) {
                JOptionPane.showMessageDialog(null, "No existen tutores, agregue uno.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            String tutorSeleccionado = listaTutores.getSelectedItem().toString();

            String nivelEducativo = listaNiveleducativo.getSelectedItem().toString();
            if (nivelEducativo.equals("Seleccione")) {
                JOptionPane.showMessageDialog(null, "Error: No se seleccionó un nivel educativo.");
                return;
            }

            String horaInicio = listahorainicio.getSelectedItem().toString().trim();
            String horaFin = listahorafin.getSelectedItem().toString().trim();

// Validación de horas iguales o fin antes de inicio
            if (horaInicio.equals(horaFin) || horaInicio.compareTo(horaFin) >= 0) {
                JOptionPane.showMessageDialog(null, "Error: Horario inválido.");
                return;
            }

// Convertir las horas de String a LocalTime
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
            LocalTime inicio = LocalTime.parse(horaInicio, formatter);
            LocalTime fin = LocalTime.parse(horaFin, formatter);

// Validar que la diferencia no sea mayor a 2 horas
            long diferenciaHoras = ChronoUnit.HOURS.between(inicio, fin);
            if (diferenciaHoras > 2) {
                JOptionPane.showMessageDialog(null, "Error: La duración no puede ser mayor a 2 horas.");
                return;
            }

            String estado = "PENDIENTE";

            Date fecha = jDateChooser.getDate();
            if (fecha == null) {
                JOptionPane.showMessageDialog(null, "Error: No se seleccionó una fecha.");
                return;
            }

// Obtener la fecha actual
            Calendar calendar = Calendar.getInstance();
            calendar.add(Calendar.DAY_OF_YEAR, 2); // Añadir 2 días a la fecha actual
            Date fechaMinima = calendar.getTime();

// Comparar la fecha seleccionada con la fecha mínima (2 días después de la fecha actual)
            if (fecha.before(fechaMinima)) {
                JOptionPane.showMessageDialog(null, "Error: La fecha seleccionada debe ser al menos 2 días después de la fecha actual.");
                return;
            }
            String nombretutor = listaTutores.getSelectedItem().toString();
            if (nombretutor == null) {
                JOptionPane.showMessageDialog(null, "Error: No se encontró el Tutor actual.");
                return;
            }

            if (estudianteActual == null) {
                JOptionPane.showMessageDialog(null, "Error: No se encontró el estudiante actual.");
                return;
            }

            String tema = txtTemaTuto.getText().toUpperCase();
            if (tema.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Error: No se rellenó el campo Tema.");
                return;
            }

// Verificar si ya existe una tutoría con los mismos parámetros
            if (tutoriaCRUD.verificarDuplicadoTutoria(nombreMateria, horaInicio, horaFin, fecha)) {
                JOptionPane.showMessageDialog(null, "Error: Ya existe una tutoría con esos parámetros.");
                return;
            }

// Crear el objeto Horarios con los datos seleccionados
            Horarios horarioTutoria = new Horarios(horaInicio, horaFin, fecha);

// Validación del horario para asegurarse de que no se superponga con otras tutorías
            Validaciones validaciones = new Validaciones();
            if (validaciones.validarHorarioTutoria(horarioTutoria, horariosCRUD) == 2) {
                JOptionPane.showMessageDialog(null, "Error: El horario se superpone con otra tutoría.");
                return;
            }

// Obtener el nombre completo del estudiante
            String estudianteNombreCompleto = estudianteActual.getNombre().toUpperCase();

            System.out.println(estudianteNombreCompleto);

// Crear la nueva tutoría con los parámetros obtenidos
            Tutoria nuevaTutoria = new Tutoria(
                    codTuto,
                    horarioTutoria,
                    nombretutor,
                    "", // No hay descripción por defecto
                    "0", // Calificación inicial
                    estado,
                    nombreMateria,
                    estudianteNombreCompleto,
                    tema,
                    nivelEducativo,
                    "",
                    "",
                    "", ""
            );

// Guardar la nueva tutoría en la base de datos
            tutoriaCRUD.crearTutoria(nuevaTutoria);

// Confirmar en consola para pruebas
            System.out.println("Tutoría guardada con ID: " + nuevaTutoria.getIdTutoria());

// Actualizar la tabla con los datos de las solicitudes
            cargarSolicitudesEnTabla();

// Mostrar mensaje de éxito
            JOptionPane.showMessageDialog(null, "Tutoría creada con éxito.");

// Crear el siguiente ID de tutoría
            CrearId();

        } else {
            JOptionPane.showMessageDialog(null, "Ya existe una tutoria con este codigo.");
            return;
        }


    }//GEN-LAST:event_jBSolicitarActionPerformed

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
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                // No necesitamos pasar el Estudiante aquí, ya que se obtiene desde la sesión
                new Ventana_Tutorias_Estudiante().setVisible(true);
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
    private javax.swing.JButton jBSolicitar;
    private com.toedter.calendar.JDateChooser jDateChooser;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTable jTable2;
    private javax.swing.JLabel jlFormulario;
    private javax.swing.JLabel lblBienvenido;
    private javax.swing.JLabel lblBienvenido1;
    private javax.swing.JComboBox<String> listaMaterias;
    private javax.swing.JComboBox<String> listaNiveleducativo;
    private javax.swing.JComboBox<String> listaTutores;
    private javax.swing.JComboBox<String> listahorafin;
    private javax.swing.JComboBox<String> listahorainicio;
    private javax.swing.JTextField txtIdTutoria;
    private javax.swing.JTextField txtTemaTuto;
    // End of variables declaration//GEN-END:variables
private void cargarTutoresPorMateria(String materiaSeleccionada) {
        listaTutores.removeAllItems();

        AsignacionesCRUD asignacionesCRUD = new AsignacionesCRUD();
        List<String> tutores = asignacionesCRUD.obtenerTutoresPorMateria(materiaSeleccionada);

        for (String tutor : tutores) {
            listaTutores.addItem(tutor);
        }
    }

    private void cargarMateriasPorNivel(String nivelEducativo) {
        listaMaterias.removeAllItems();

        MateriasCRUD materiasCRUD = new MateriasCRUD();
        List<String> materias = materiasCRUD.obtenerMateriasPorNivel(nivelEducativo);

        for (String materia : materias) {
            listaMaterias.addItem(materia);
        }
    }

    public void cargarSolicitudesEnTabla() {
        DefaultTableModel modelo = (DefaultTableModel) jTable2.getModel();
        modelo.setRowCount(0); // Limpiar la tabla antes de actualizar

        String estudianteNombreCompleto = estudianteActual.getNombre().toUpperCase();
        List<Tutoria> tutorias = new TutoriaCRUD().listarTutorias();

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy"); // Definir el formato de fecha

        for (Tutoria t : tutorias) {
            if ("PENDIENTE".equals(t.getEstado()) && estudianteNombreCompleto.equals(t.getListaEstudiantes())) {
                String fechaFormateada = sdf.format(t.getHorario().getFecha()); // Convertir Date a String formateada

                modelo.addRow(new Object[]{
                    t.getIdTutoria(),
                    t.getNombreMateria(), // Materia de la tutoría
                    t.getTemaTuto(), // Tema de la tutoría
                    t.getNivelEducativo(),
                    fechaFormateada, // Fecha formateada
                    (t.getHorario().getHoraInicio() + " - " + t.getHorario().getHoraFin())
                });
            }
        }

        modelo.fireTableDataChanged(); // Forzar la actualización
        // Ocultar la primera columna (la del ID)
        jTable2.getColumnModel().getColumn(0).setWidth(0);
        jTable2.getColumnModel().getColumn(0).setMinWidth(0);
        jTable2.getColumnModel().getColumn(0).setMaxWidth(0);
        jTable2.repaint();
    }

    private void mostrarDatosTutoria(Tutoria tutoria) {
        // Rellenar los campos con los datos de la tutoría
        String nivel = tutoria.getNivelEducativo();

        listaNiveleducativo.setSelectedItem(nivel);
        listahorainicio.setSelectedItem(tutoria.getHorario().getHoraInicio());
        listahorafin.setSelectedItem(tutoria.getHorario().getHoraFin());
        jDateChooser.setDate(tutoria.getHorario().getFecha());
        listaMaterias.setSelectedItem(tutoria.getNombreMateria());
        txtTemaTuto.setText(tutoria.getTemaTuto());
    }

    public void cargarTutoresEnComboBox() {
        ObjectContainer base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());

        try {
            // Consultar todas las categorías en la base de datos
            ObjectSet<Tutor> categorias = base.query(Tutor.class);

            // Limpiar el ComboBox antes de añadir nuevos elementos
            listaTutores.removeAllItems();

            // Rellenar el ComboBox con las descripciones de las categorías
            for (Tutor cat : categorias) {
                listaTutores.addItem(cat.getNombre().toUpperCase());
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            base.close();
        }
    }

    public void cargarMateriasEnComboBox() {
        ObjectContainer base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());

        try {
            // Consultar todas las categorías en la base de datos
            ObjectSet<Materias> categorias = base.query(Materias.class);

            // Limpiar el ComboBox antes de añadir nuevos elementos
            listaMaterias.removeAllItems();

            // Rellenar el ComboBox con las descripciones de las categorías
            for (Materias cat : categorias) {
                listaMaterias.addItem(cat.getNombremateria().toUpperCase());
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            base.close();
        }
    }
}
