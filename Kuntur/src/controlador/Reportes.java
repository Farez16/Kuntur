package controlador;

import com.db4o.Db4o;
import com.db4o.ObjectContainer;
import com.db4o.ObjectSet;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import javax.swing.JOptionPane;
import modelo.Estudiante;
import modelo.Materias;
import modelo.Sesion_Usuario;
import modelo.Tutor;
import modelo.Tutoria;
import java.awt.Desktop;
import java.io.File;
import modelo.Admin;


public class Reportes {

    private static final String DB_PATH = modelo.Configuracion.rutaBaseDatos();
     // Asegúrate de declarar la variable adminActual
    private Admin adminActual;

public void ReportesEstudiantes() {
    Document documento = new Document();
    try {
        // Obtener el administrador actual
        adminActual = Sesion_Usuario.getAdminActual();
        System.out.println("Admin actual: " + adminActual); // Para verificar si el objeto es nulo

        // Verificar si el administrador actual no es nulo
        String nombreCreador ;
if (adminActual != null) {
    nombreCreador = adminActual.getNombre1().toUpperCase() + " " + adminActual.getApellido1().toUpperCase();
} else {
    nombreCreador = "Administrador no disponible";
}

        // Validar si la base de datos existe antes de abrirla
        File archivoDB = new File(DB_PATH);
        if (!archivoDB.exists()) {
            JOptionPane.showMessageDialog(null, "Error: La base de datos no existe.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Obtener la ruta del escritorio del usuario
        String rutaUsuario = System.getProperty("user.home");
        String rutaReportes = rutaUsuario + "\\OneDrive\\Escritorio\\Reportes";

        // Crear la carpeta si no existe
        File carpeta = new File(rutaReportes);
        if (!carpeta.exists()) {
            carpeta.mkdirs();
        }

        // Generar un nombre de archivo único con fecha y hora
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String rutaArchivo = rutaReportes + "\\Reporte_Estudiantes_" + timestamp + ".pdf";

        PdfWriter.getInstance(documento, new FileOutputStream(rutaArchivo));
        documento.open();

        // Encabezado con el logo (Opcional)
        try {
            File imagenFile = new File("src/Imagenes/Logo.png");
            if (imagenFile.exists()) {
                Image header = Image.getInstance(imagenFile.getAbsolutePath());
                header.scaleToFit(120, 80);
                header.setAlignment(Chunk.ALIGN_CENTER);
                documento.add(header);
            }
        } catch (Exception e) {
            System.out.println("No se pudo cargar el logo.");
        }

        // Título del reporte
        Paragraph titulo = new Paragraph("Reporte de Estudiantes Registrados\n",
                FontFactory.getFont("Tahoma", 18, Font.BOLD, BaseColor.DARK_GRAY));
        titulo.setAlignment(Paragraph.ALIGN_CENTER);
        documento.add(titulo);
        documento.add(new Paragraph("\nReporte creado por " + nombreCreador + "\n\n",
                FontFactory.getFont("Tahoma", 14, Font.NORMAL, BaseColor.GRAY)));

        // Crear la tabla
        PdfPTable tabla = new PdfPTable(7);
        tabla.setWidthPercentage(100);
        tabla.setSpacingBefore(10f);
        tabla.setSpacingAfter(10f);

        float[] columnWidths = {2f, 2f, 1.5f, 2.1f, 2f, 1.8f, 2.5f};
        tabla.setWidths(columnWidths);

        // Encabezados de la tabla
        Font fontHeader = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, BaseColor.WHITE);
        BaseColor headerColor = new BaseColor(0, 102, 204); // Azul oscuro
        String[] headers = {"Nombres", "Cédula", "Edad", "Teléfono", "Provincia", "Sexo", "Nivel Educativo"};

        for (String headerText : headers) {
            PdfPCell headerCell = new PdfPCell(new Phrase(headerText, fontHeader));
            headerCell.setBackgroundColor(headerColor);
            headerCell.setHorizontalAlignment(Element.ALIGN_CENTER);
            headerCell.setPadding(8);
            tabla.addCell(headerCell);
        }

        // Conectar a la base de datos y agregar los datos
        ObjectContainer db = null;
        try {
            db = Db4o.openFile(DB_PATH);
            ObjectSet<Estudiante> estudiantes = db.queryByExample(Estudiante.class);
            while (estudiantes.hasNext()) {
                Estudiante e = estudiantes.next();
                tabla.addCell(e.getNombre());
                tabla.addCell(e.getCedula());
                tabla.addCell(String.valueOf(e.getEdad()));
                tabla.addCell(e.getTelefono());
                tabla.addCell(e.getProvincia());
                tabla.addCell(e.getSexo());
                tabla.addCell(String.valueOf(e.getNivelEducativo()));
            }
            documento.add(tabla);
        } finally {
            if (db != null) {
                db.close();
            }
        }

        // Cerrar documento y mostrar mensaje de éxito
        documento.close();
        JOptionPane.showMessageDialog(null, "Reporte de ESTUDIANTES creado correctamente.");

        // Abrir automáticamente el reporte
        File archivo = new File(rutaArchivo);
        if (Desktop.isDesktopSupported() && archivo.exists()) {
            Desktop.getDesktop().open(archivo);
        } else {
            JOptionPane.showMessageDialog(null, "No se pudo abrir el reporte automáticamente.", "Error", JOptionPane.ERROR_MESSAGE);
        }

    } catch (DocumentException | IOException e) {
        JOptionPane.showMessageDialog(null, "Error al generar el reporte: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
}

    public void ReportesMaterias() {
    Document documento = new Document();
    try {
        String ruta = System.getProperty("user.home");
        PdfWriter.getInstance(documento, new FileOutputStream(ruta + "\\OneDrive\\Escritorio\\Reportes/Reporte_Materias.pdf"));

        // Encabezado con el logo
        Image header = Image.getInstance("src/Imagenes/Logo.png");
        header.scaleToFit(120, 80);  // Ajustar el tamaño del logo
        header.setAlignment(Chunk.ALIGN_CENTER);

        documento.open();
        documento.add(header);

        // Título del reporte
        Paragraph parrafo = new Paragraph("Reporte de Materias Registradas\n", FontFactory.getFont("Tahoma", 22, Font.BOLD, BaseColor.DARK_GRAY));
        parrafo.setAlignment(Paragraph.ALIGN_CENTER);
        parrafo.add("\nReporte creado por KUNTUR TUTORIAS\n\n");
        parrafo.setFont(FontFactory.getFont("Tahoma", 18, Font.NORMAL, BaseColor.GRAY));
        documento.add(parrafo);

        // Crear la tabla con estilo
        PdfPTable tabla = new PdfPTable(3);
        tabla.setWidthPercentage(100);  // Establece el 100% del ancho de la página
        tabla.setSpacingBefore(10f);
        tabla.setSpacingAfter(10f);

        // Ancho de las columnas
        float[] columnWidths = {2f, 4f, 3f};
        tabla.setWidths(columnWidths);

        // Estilo para los encabezados de la tabla
        Font fontHeader = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, BaseColor.WHITE);
        BaseColor headerColor = new BaseColor(0, 102, 204); // Azul oscuro

        String[] headers = {"ID", "Nombre Materia", "Nivel Educativo"};
        for (String headerText : headers) {
            PdfPCell headerCell = new PdfPCell(new Phrase(headerText, fontHeader));
            headerCell.setBackgroundColor(headerColor);
            headerCell.setHorizontalAlignment(Element.ALIGN_CENTER);
            headerCell.setPadding(8);
            tabla.addCell(headerCell);
        }

        // Conexión a la base de datos y obtención de materias
        ObjectContainer db = null;
        try {
            db = Db4o.openFile(DB_PATH);
            ObjectSet<Materias> materias = db.queryByExample(Materias.class);
            while (materias.hasNext()) {
                Materias m = materias.next();

                // Añadir las celdas con la información de las materias
                tabla.addCell(String.valueOf(m.getIdmateria()));
                tabla.addCell(m.getNombremateria());
                tabla.addCell(m.getNivelEducativo());
            }
            documento.add(tabla);
        } finally {
            if (db != null) {
                db.close();
            }
        }

        documento.close();
        JOptionPane.showMessageDialog(null, "Reporte de MATERIAS creado correctamente.");

    } catch (DocumentException | IOException e) {
        manejarError(e);
    }
}


public void ReportesTutores() {
    Document documento = new Document();
    try {
        String ruta = System.getProperty("user.home");
        PdfWriter.getInstance(documento, new FileOutputStream(ruta + "\\OneDrive\\Escritorio\\Reportes/Reporte_Tutores.pdf"));

        // Añadir el encabezado con el logo
        Image header = Image.getInstance("src/Imagenes/Logo.png");
        header.scaleToFit(120, 80);
        header.setAlignment(Chunk.ALIGN_CENTER);
        documento.open();
        documento.add(header);

        // Título del reporte
        Paragraph parrafo = new Paragraph("Reporte de Tutores Registrados\n", FontFactory.getFont("Tahoma", 22, Font.BOLD, BaseColor.DARK_GRAY));
        parrafo.setAlignment(Paragraph.ALIGN_CENTER);
        parrafo.add("\nReporte creado por KUNTUR TUTORIAS\n\n");
        parrafo.setFont(FontFactory.getFont("Tahoma", 15, Font.NORMAL, BaseColor.GRAY));
        documento.add(parrafo);

        // Crear la tabla con estilo
        PdfPTable tabla = new PdfPTable(7);
        tabla.setWidthPercentage(100);  // Establece el 100% del ancho de la página
        tabla.setSpacingBefore(10f);
        tabla.setSpacingAfter(10f);

        // Ancho de las columnas
        float[] columnWidths = {3f, 3f, 1.8f, 3f, 2.8f, 2.5f, 3f};
        tabla.setWidths(columnWidths);

        // Estilo para los encabezados de la tabla
        Font fontHeader = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, BaseColor.WHITE);
        BaseColor headerColor = new BaseColor(0, 102, 204); // Azul oscuro

        String[] headers = {"Nombres", "Cédula", "Edad", "Teléfono", "Provincia", "Sexo", "Institución"};
        for (String headerText : headers) {
            PdfPCell headerCell = new PdfPCell(new Phrase(headerText, fontHeader));
            headerCell.setBackgroundColor(headerColor);
            headerCell.setHorizontalAlignment(Element.ALIGN_CENTER);
            headerCell.setPadding(8);
            tabla.addCell(headerCell);
        }

        // Mapa de abreviaturas de las instituciones
        Map<String, String> institucionesAbreviadas = new HashMap<>();
        institucionesAbreviadas.put("Universidad de Cuenca (UCUENCA)", "UCUENCA");
        institucionesAbreviadas.put("Universidad del Azuay (UDA)", "UDA");
        institucionesAbreviadas.put("Universidad Politécnica Salesiana (UPS)", "UPS");
        institucionesAbreviadas.put("Universidad Católica de Cuenca (UCACUE)", "UCACUE");
        institucionesAbreviadas.put("Instituto Superior Universitario Tecnológico del Azuay (ISTA)", "ISTA");
        institucionesAbreviadas.put("Unidad Académica de Formación Técnica y Tecnológica Superior (CatoTEC)", "CatoTEC");
        institucionesAbreviadas.put("Instituto Superior Tecnológico INAN", "INAN");
        institucionesAbreviadas.put("Instituto Tecnológico del Azuay", "ITA");
        institucionesAbreviadas.put("Instituto de Tecnologías Sudamericano", "ITS");
        institucionesAbreviadas.put("American College", "AC");
        institucionesAbreviadas.put("Instituto Superior Tecnológico Kevin – Cuenca (ITEK)", "ITEK");
        institucionesAbreviadas.put("Instituto Universitario San Isidro", "IUSI");
        institucionesAbreviadas.put("Instituto UISEK", "UISEK");
        institucionesAbreviadas.put("Instituto Tecnológico Alquimia", "ITA");
        institucionesAbreviadas.put("Instituto Superior Tecnológico Tecniempresarial Wissen", "Tecniempresarial Wissen");
        institucionesAbreviadas.put("Instituto Superior Tecnológico de la Economía Social Popular y Solidaria", "ISTEC");

        ObjectContainer db = Db4o.openFile(DB_PATH);
        try {
            ObjectSet<Tutor> tutores = db.queryByExample(Tutor.class);
            while (tutores.hasNext()) {
                Tutor t = tutores.next();
                String institucion = t.getInstitucion();  // Obtener el valor de la institución

                // Verificar si la institución tiene abreviatura
                if (institucion != null && !institucion.trim().isEmpty()) {
                    institucion = institucion.trim();

                    // Si la institución tiene abreviatura, la extraemos
                    if (institucion.contains("(") && institucion.contains(")")) {
                        String abreviatura = institucion.substring(institucion.indexOf("(") + 1, institucion.indexOf(")"));
                        institucion = abreviatura;
                    }
                } else {
                    institucion = "No disponible";  // Si no tiene valor, asignamos un valor predeterminado
                }

                // Agregar los datos del tutor a la tabla
                tabla.addCell(t.getNombre());
                tabla.addCell(t.getCedula());
                tabla.addCell(String.valueOf(t.getEdad()));
                tabla.addCell(t.getTelefono());
                tabla.addCell(t.getProvincia());
                tabla.addCell(t.getSexo());
                tabla.addCell(institucion);
            }
            documento.add(tabla);
        } finally {
            db.close();
        }

        // Cerrar el documento
        documento.close();
        JOptionPane.showMessageDialog(null, "Reporte de TUTORES creado correctamente.");

    } catch (DocumentException | IOException e) {
        manejarError(e);
    }
}

// Método para crear reportes de TODAS las tutorías registradas en el sistema
public void ReportesTutorias() {
    Document documento = new Document(PageSize.A4.rotate()); // Ajusta a horizontal si es necesario
    try {
        String ruta = System.getProperty("user.home");
        PdfWriter.getInstance(documento, new FileOutputStream(ruta + "\\OneDrive\\Escritorio\\Reportes/Reporte_Tutorias.pdf"));

        // Configuración del documento
        documento.open();

        // Logo
        Image header = Image.getInstance("src/Imagenes/Logo.png");
        header.scaleToFit(120, 80);
        header.setAlignment(Element.ALIGN_CENTER);
        documento.add(header);

        // Texto "Reporte creado por KUNTUR TUTORIAS"
        Paragraph creador = new Paragraph("Reporte creado por KUNTUR TUTORIAS\n\n",
                FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14, BaseColor.DARK_GRAY));
        creador.setAlignment(Element.ALIGN_CENTER);
        documento.add(creador);

        // Título del reporte
        Paragraph parrafo = new Paragraph("Reporte de Tutorías Pendientes\n\n",
                FontFactory.getFont(FontFactory.HELVETICA_BOLD, 20, BaseColor.BLACK));
        parrafo.setAlignment(Element.ALIGN_CENTER);
        documento.add(parrafo);

        // Creación de la tabla con 6 columnas
        PdfPTable tabla = new PdfPTable(6);
        tabla.setWidthPercentage(100);
        tabla.setSpacingBefore(10f);
        tabla.setSpacingAfter(10f);

        // Ancho de cada columna
        float[] columnWidths = {2f, 3f, 3f, 4f, 3f, 2f};
        tabla.setWidths(columnWidths);

        // Encabezados en negrita y con color
        Font fontHeader = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, BaseColor.WHITE);
        BaseColor headerColor = new BaseColor(0, 102, 204); // Azul oscuro

        String[] headers = {"Código", "Fecha Solicitada", "Estudiante", "Tema Tutoría", "Tutor", "Estado"};
        for (String headerText : headers) {
            PdfPCell headerCell = new PdfPCell(new Phrase(headerText, fontHeader));
            headerCell.setBackgroundColor(headerColor);
            headerCell.setHorizontalAlignment(Element.ALIGN_CENTER);
            headerCell.setPadding(8);
            tabla.addCell(headerCell);
        }

        // Conexión a la base de datos y llenado de la tabla
        ObjectContainer db = Db4o.openFile(DB_PATH);
        try {
            ObjectSet<Tutoria> tutorias = db.queryByExample(Tutoria.class);
            Font fontCell = FontFactory.getFont(FontFactory.HELVETICA, 10);

            while (tutorias.hasNext()) {
                Tutoria tu = tutorias.next();

                if ("PENDIENTE".equals(tu.getEstado())) {
                    String nombretutor = tu.getNombretutor() != null ? tu.getNombretutor() : "Sin tutor";

                    // Añadir celdas con alineación adecuada
                    tabla.addCell(new PdfPCell(new Phrase(String.valueOf(tu.getIdTutoria()), fontCell)));
                    tabla.addCell(new PdfPCell(new Phrase(formatFecha(tu.getHorario().getFecha()), fontCell)));
                    tabla.addCell(new PdfPCell(new Phrase(String.valueOf(tu.getListaEstudiantes()), fontCell)));
                    tabla.addCell(new PdfPCell(new Phrase(tu.getTemaTuto(), fontCell)));
                    tabla.addCell(new PdfPCell(new Phrase(nombretutor, fontCell)));

                    // Resaltar el estado "PENDIENTE" en color amarillo
                    PdfPCell estadoCell = new PdfPCell(new Phrase(tu.getEstado(), fontCell));
                    estadoCell.setBackgroundColor(BaseColor.YELLOW);
                    estadoCell.setHorizontalAlignment(Element.ALIGN_CENTER);
                    tabla.addCell(estadoCell);
                }
            }
            documento.add(tabla);
        } finally {
            db.close();
        }

        documento.close();
        JOptionPane.showMessageDialog(null, "Reporte creado correctamente.");

    } catch (DocumentException | IOException e) {
        manejarError(e);
    }
}

// Método para formatear la fecha
private String formatFecha(Date fecha) {
    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
    return sdf.format(fecha);
}

public void ReportesTutoriasPendientes() {
    Document documento = new Document(PageSize.A4.rotate());
    try {
        String ruta = System.getProperty("user.home");
        String rutaArchivo = ruta + "\\OneDrive\\Escritorio\\Reportes/Reporte_Tutorias_Pendientes.pdf";
        PdfWriter.getInstance(documento, new FileOutputStream(rutaArchivo));

        documento.open();

        // Obtener el tutor actual de la sesión
        Tutor tutorActual = Sesion_Usuario.getTutorActual();
        if (tutorActual == null) {
            JOptionPane.showMessageDialog(null, "Error: No se pudo obtener el tutor actual.");
            return;
        }
        String nombreTutorActual = tutorActual.getNombre().toUpperCase();

        // Logo
        Image header = Image.getInstance("src/Imagenes/Logo.png");
        header.scaleToFit(120, 80);
        header.setAlignment(Element.ALIGN_CENTER);
        documento.add(header);

        // Texto "Reporte creado por KUNTUR TUTORIAS"
        Paragraph creador = new Paragraph("Reporte creado por KUNTUR TUTORIAS\n\n",
                FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14, BaseColor.DARK_GRAY));
        creador.setAlignment(Element.ALIGN_CENTER);
        documento.add(creador);

        // Título del reporte con el nombre del tutor actual
        Paragraph parrafo = new Paragraph("Reporte de Tutorías - Tutor: " + nombreTutorActual + "\n\n",
                FontFactory.getFont(FontFactory.HELVETICA_BOLD, 20, BaseColor.BLACK));
        parrafo.setAlignment(Element.ALIGN_CENTER);
        documento.add(parrafo);

        // Creación de la tabla con 6 columnas
        PdfPTable tabla = new PdfPTable(6);
        tabla.setWidthPercentage(100);
        tabla.setSpacingBefore(10f);
        tabla.setSpacingAfter(10f);

        float[] columnWidths = {2f, 3f, 3f, 4f, 3f, 2f};
        tabla.setWidths(columnWidths);

        Font fontHeader = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, BaseColor.WHITE);
        BaseColor headerColor = new BaseColor(0, 102, 204); // Azul oscuro

        String[] headers = {"Código", "Fecha Solicitada", "Estudiante", "Tema Tutoría", "Tutor", "Estado"};
        for (String headerText : headers) {
            PdfPCell headerCell = new PdfPCell(new Phrase(headerText, fontHeader));
            headerCell.setBackgroundColor(headerColor);
            headerCell.setHorizontalAlignment(Element.ALIGN_CENTER);
            headerCell.setPadding(8);
            tabla.addCell(headerCell);
        }

        // Conexión a la base de datos y filtrado por tutor actual
        ObjectContainer db = Db4o.openFile(DB_PATH);
        try {
            ObjectSet<Tutoria> tutorias = db.queryByExample(Tutoria.class);
            Font fontCell = FontFactory.getFont(FontFactory.HELVETICA, 10);

            while (tutorias.hasNext()) {
                Tutoria tu = tutorias.next();

                // Filtrar solo las tutorías pendientes del tutor actual
                if ("PENDIENTE".equals(tu.getEstado()) && tu.getNombretutor().equalsIgnoreCase(nombreTutorActual)) {
                    tabla.addCell(new PdfPCell(new Phrase(String.valueOf(tu.getIdTutoria()), fontCell)));
                    tabla.addCell(new PdfPCell(new Phrase(formatFecha(tu.getHorario().getFecha()), fontCell)));
                    tabla.addCell(new PdfPCell(new Phrase(String.valueOf(tu.getListaEstudiantes()), fontCell)));
                    tabla.addCell(new PdfPCell(new Phrase(tu.getTemaTuto(), fontCell)));
                    tabla.addCell(new PdfPCell(new Phrase(tu.getNombretutor(), fontCell)));

                    // Resaltar el estado "PENDIENTE" en amarillo
                    PdfPCell estadoCell = new PdfPCell(new Phrase(tu.getEstado(), fontCell));
                    estadoCell.setBackgroundColor(BaseColor.YELLOW);
                    estadoCell.setHorizontalAlignment(Element.ALIGN_CENTER);
                    tabla.addCell(estadoCell);
                }
            }
            documento.add(tabla);
        } finally {
            db.close();
        }

        documento.close();
        JOptionPane.showMessageDialog(null, "Reporte de Tutorías PENDIENTES creado correctamente.");

        // Abrir automáticamente el reporte generado
        File archivo = new File(rutaArchivo);
        if (Desktop.isDesktopSupported() && archivo.exists()) {
            Desktop.getDesktop().open(archivo);
        } else {
            JOptionPane.showMessageDialog(null, "No se pudo abrir el reporte automáticamente.", "Error", JOptionPane.ERROR_MESSAGE);
        }

    } catch (DocumentException | IOException e) {
        manejarError(e);
    }
}
public void ReportesTutoriasAceptadas() {
    Document documento = new Document(PageSize.A4.rotate());
    try {
        String ruta = System.getProperty("user.home");
        String rutaArchivo = ruta + "\\OneDrive\\Escritorio\\Reportes/Reporte_Tutorias_Aceptadas.pdf";
        PdfWriter.getInstance(documento, new FileOutputStream(rutaArchivo));

        documento.open();

        // Obtener el tutor actual de la sesión
        Tutor tutorActual = Sesion_Usuario.getTutorActual();
        if (tutorActual == null) {
            JOptionPane.showMessageDialog(null, "Error: No se pudo obtener el tutor actual.");
            return;
        }
        String nombreTutorActual = tutorActual.getNombre().toUpperCase();

        // Logo
        Image header = Image.getInstance("src/Imagenes/Logo.png");
        header.scaleToFit(120, 80);
        header.setAlignment(Element.ALIGN_CENTER);
        documento.add(header);

        // Texto "Reporte creado por KUNTUR TUTORIAS"
        Paragraph creador = new Paragraph("Reporte creado por KUNTUR TUTORIAS\n\n",
                FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14, BaseColor.DARK_GRAY));
        creador.setAlignment(Element.ALIGN_CENTER);
        documento.add(creador);

        // Título del reporte con el nombre del tutor actual
        Paragraph parrafo = new Paragraph("Reporte de Tutorías ACEPTADAS - Tutor: " + nombreTutorActual + "\n\n",
                FontFactory.getFont(FontFactory.HELVETICA_BOLD, 20, BaseColor.BLACK));
        parrafo.setAlignment(Element.ALIGN_CENTER);
        documento.add(parrafo);

        // Creación de la tabla con 6 columnas
        PdfPTable tabla = new PdfPTable(6);
        tabla.setWidthPercentage(100);
        tabla.setSpacingBefore(10f);
        tabla.setSpacingAfter(10f);

        float[] columnWidths = {2f, 3f, 3f, 4f, 3f, 2f};
        tabla.setWidths(columnWidths);

        Font fontHeader = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, BaseColor.WHITE);
        BaseColor headerColor = new BaseColor(0, 102, 204); // Azul oscuro

        String[] headers = {"Código", "Fecha", "Estudiante", "Tema Tutoría", "Tutor", "Estado"};
        for (String headerText : headers) {
            PdfPCell headerCell = new PdfPCell(new Phrase(headerText, fontHeader));
            headerCell.setBackgroundColor(headerColor);
            headerCell.setHorizontalAlignment(Element.ALIGN_CENTER);
            headerCell.setPadding(8);
            tabla.addCell(headerCell);
        }

        // Conexión a la base de datos y filtrado por tutor actual
        ObjectContainer db = Db4o.openFile(DB_PATH);
        try {
            ObjectSet<Tutoria> tutorias = db.queryByExample(Tutoria.class);
            Font fontCell = FontFactory.getFont(FontFactory.HELVETICA, 10);

            while (tutorias.hasNext()) {
                Tutoria tu = tutorias.next();

                // Filtrar solo las tutorías ACEPTADAS del tutor actual
                if ("ACEPTADA".equals(tu.getEstado()) && tu.getNombretutor().equalsIgnoreCase(nombreTutorActual)) {
                    tabla.addCell(new PdfPCell(new Phrase(String.valueOf(tu.getIdTutoria()), fontCell)));
                    tabla.addCell(new PdfPCell(new Phrase(formatFecha(tu.getHorario().getFecha()), fontCell)));
                    tabla.addCell(new PdfPCell(new Phrase(String.valueOf(tu.getListaEstudiantes()), fontCell)));
                    tabla.addCell(new PdfPCell(new Phrase(tu.getTemaTuto(), fontCell)));
                    tabla.addCell(new PdfPCell(new Phrase(tu.getNombretutor(), fontCell)));

                    // Resaltar el estado "ACEPTADA" en verde
                    PdfPCell estadoCell = new PdfPCell(new Phrase(tu.getEstado(), fontCell));
                    estadoCell.setBackgroundColor(BaseColor.GREEN);
                    estadoCell.setHorizontalAlignment(Element.ALIGN_CENTER);
                    tabla.addCell(estadoCell);
                }
            }
            documento.add(tabla);
        } finally {
            db.close();
        }

        documento.close();
        JOptionPane.showMessageDialog(null, "Reporte de tutorías ACEPTADAS creado correctamente.");

        // Abrir automáticamente el reporte generado
        File archivo = new File(rutaArchivo);
        if (Desktop.isDesktopSupported() && archivo.exists()) {
            Desktop.getDesktop().open(archivo);
        } else {
            JOptionPane.showMessageDialog(null, "No se pudo abrir el reporte automáticamente.", "Error", JOptionPane.ERROR_MESSAGE);
        }

    } catch (DocumentException | IOException e) {
        manejarError(e);
    }
}

public void ReportesTutoriasFinalizadas() {
    Document documento = new Document(PageSize.A4.rotate());
    try {
        String ruta = System.getProperty("user.home");
        // Se ha cambiado el nombre del archivo para reflejar que es el reporte de Tutorías Finalizadas
        String rutaArchivo = ruta + "\\OneDrive\\Escritorio\\Reportes/Reporte_Tutorias_Finalizadas.pdf";
        
        PdfWriter.getInstance(documento, new FileOutputStream(rutaArchivo));

        documento.open();

        // Obtener el tutor actual de la sesión
        Tutor tutorActual = Sesion_Usuario.getTutorActual();
        if (tutorActual == null) {
            JOptionPane.showMessageDialog(null, "Error: No se pudo obtener el tutor actual.");
            return;
        }
        String nombreTutorActual = tutorActual.getNombre().toUpperCase();

        // Logo
        Image header = Image.getInstance("src/Imagenes/Logo.png");
        header.scaleToFit(120, 80);
        header.setAlignment(Element.ALIGN_CENTER);
        documento.add(header);

        // Texto "Reporte creado por KUNTUR TUTORIAS"
        Paragraph creador = new Paragraph("Reporte creado por KUNTUR TUTORIAS\n\n",
                FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14, BaseColor.DARK_GRAY));
        creador.setAlignment(Element.ALIGN_CENTER);
        documento.add(creador);

        // Título del reporte con el nombre del tutor actual
        Paragraph parrafo = new Paragraph("Reporte de Tutorías FINALIZADAS - Tutor: " + nombreTutorActual + "\n\n",
                FontFactory.getFont(FontFactory.HELVETICA_BOLD, 20, BaseColor.BLACK));
        parrafo.setAlignment(Element.ALIGN_CENTER);
        documento.add(parrafo);

        // Creación de la tabla con 6 columnas
        PdfPTable tabla = new PdfPTable(6);
        tabla.setWidthPercentage(100);
        tabla.setSpacingBefore(10f);
        tabla.setSpacingAfter(10f);

        float[] columnWidths = {2f, 3f, 3f, 4f, 3f, 2f};
        tabla.setWidths(columnWidths);

        Font fontHeader = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, BaseColor.WHITE);
        BaseColor headerColor = new BaseColor(0, 102, 204); // Azul oscuro

        String[] headers = {"Código", "Fecha", "Estudiante", "Tema Tutoría", "Tutor", "Estado"};
        for (String headerText : headers) {
            PdfPCell headerCell = new PdfPCell(new Phrase(headerText, fontHeader));
            headerCell.setBackgroundColor(headerColor);
            headerCell.setHorizontalAlignment(Element.ALIGN_CENTER);
            headerCell.setPadding(8);
            tabla.addCell(headerCell);
        }

        // Conexión a la base de datos y filtrado por tutor actual
        ObjectContainer db = Db4o.openFile(DB_PATH);
        try {
            ObjectSet<Tutoria> tutorias = db.queryByExample(Tutoria.class);
            Font fontCell = FontFactory.getFont(FontFactory.HELVETICA, 10);

            while (tutorias.hasNext()) {
                Tutoria tu = tutorias.next();

                // Filtrar solo las tutorías FINALIZADAS del tutor actual
                if ("FINALIZADA".equals(tu.getEstado()) && tu.getNombretutor().equalsIgnoreCase(nombreTutorActual)) {
                    tabla.addCell(new PdfPCell(new Phrase(String.valueOf(tu.getIdTutoria()), fontCell)));
                    tabla.addCell(new PdfPCell(new Phrase(formatFecha(tu.getHorario().getFecha()), fontCell)));
                    tabla.addCell(new PdfPCell(new Phrase(String.valueOf(tu.getListaEstudiantes()), fontCell)));
                    tabla.addCell(new PdfPCell(new Phrase(tu.getTemaTuto(), fontCell)));
                    tabla.addCell(new PdfPCell(new Phrase(tu.getNombretutor(), fontCell)));

                    // Resaltar el estado "FINALIZADA" en azul
                    PdfPCell estadoCell = new PdfPCell(new Phrase(tu.getEstado(), fontCell));
                    estadoCell.setBackgroundColor(BaseColor.BLUE);
                    estadoCell.setHorizontalAlignment(Element.ALIGN_CENTER);
                    tabla.addCell(estadoCell);
                }
            }
            documento.add(tabla);
        } finally {
            db.close();
        }

        documento.close();
        JOptionPane.showMessageDialog(null, "Reporte de tutorías FINALIZADAS creado correctamente.");

        // Abrir el archivo PDF automáticamente
        File archivo = new File(rutaArchivo);
        if (archivo.exists()) {
            Desktop.getDesktop().open(archivo);
        } else {
            JOptionPane.showMessageDialog(null, "No se pudo abrir el reporte automáticamente.", "Error", JOptionPane.ERROR_MESSAGE);
        }

    } catch (DocumentException | IOException e) {
        manejarError(e);
    }
}

public void ReportesTutoriasRechazadas() {
    Document documento = new Document(PageSize.A4.rotate());
    try {
        String ruta = System.getProperty("user.home");
        File outputFile = new File(ruta + "\\OneDrive\\Escritorio\\Reportes/Reporte_Tutorias_Rechazadas.pdf");

        PdfWriter.getInstance(documento, new FileOutputStream(outputFile));
        documento.open();

        // Obtener el tutor actual de la sesión
        Tutor tutorActual = Sesion_Usuario.getTutorActual();
        if (tutorActual == null) {
            JOptionPane.showMessageDialog(null, "Error: No se pudo obtener el tutor actual.");
            return;
        }
        String nombreTutorActual = tutorActual.getNombre().toUpperCase();

        // Logo
        Image header = Image.getInstance("src/Imagenes/Logo.png");
        header.scaleToFit(120, 80);
        header.setAlignment(Element.ALIGN_CENTER);
        documento.add(header);

        // Texto "Reporte creado por KUNTUR TUTORIAS"
        Paragraph creador = new Paragraph("Reporte creado por KUNTUR TUTORIAS\n\n",
                FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14, BaseColor.DARK_GRAY));
        creador.setAlignment(Element.ALIGN_CENTER);
        documento.add(creador);

        // Título del reporte con el nombre del tutor actual
        Paragraph parrafo = new Paragraph("Reporte de Tutorías RECHAZADAS - Tutor: " + nombreTutorActual + "\n\n",
                FontFactory.getFont(FontFactory.HELVETICA_BOLD, 20, BaseColor.BLACK));
        parrafo.setAlignment(Element.ALIGN_CENTER);
        documento.add(parrafo);

        // Creación de la tabla con 6 columnas
        PdfPTable tabla = new PdfPTable(6);
        tabla.setWidthPercentage(100);
        tabla.setSpacingBefore(10f);
        tabla.setSpacingAfter(10f);

        float[] columnWidths = {2f, 3f, 3f, 4f, 3f, 2f};
        tabla.setWidths(columnWidths);

        Font fontHeader = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, BaseColor.WHITE);
        BaseColor headerColor = new BaseColor(0, 102, 204); // Azul oscuro

        String[] headers = {"Código", "Fecha", "Estudiante", "Tema Tutoría", "Tutor", "Estado"};
        for (String headerText : headers) {
            PdfPCell headerCell = new PdfPCell(new Phrase(headerText, fontHeader));
            headerCell.setBackgroundColor(headerColor);
            headerCell.setHorizontalAlignment(Element.ALIGN_CENTER);
            headerCell.setPadding(8);
            tabla.addCell(headerCell);
        }

        // Conexión a la base de datos y filtrado por tutor actual
        ObjectContainer db = Db4o.openFile(DB_PATH);
        try {
            ObjectSet<Tutoria> tutorias = db.queryByExample(Tutoria.class);
            Font fontCell = FontFactory.getFont(FontFactory.HELVETICA, 10);

            while (tutorias.hasNext()) {
                Tutoria tu = tutorias.next();

                // Filtrar solo las tutorías RECHAZADAS del tutor actual
                if ("RECHAZADA".equals(tu.getEstado()) && tu.getNombretutor().equalsIgnoreCase(nombreTutorActual)) {
                    tabla.addCell(new PdfPCell(new Phrase(String.valueOf(tu.getIdTutoria()), fontCell)));
                    tabla.addCell(new PdfPCell(new Phrase(formatFecha(tu.getHorario().getFecha()), fontCell)));
                    tabla.addCell(new PdfPCell(new Phrase(String.valueOf(tu.getListaEstudiantes()), fontCell)));
                    tabla.addCell(new PdfPCell(new Phrase(tu.getTemaTuto(), fontCell)));
                    tabla.addCell(new PdfPCell(new Phrase(tu.getNombretutor(), fontCell)));

                    // Resaltar el estado "RECHAZADA" en rojo
                    PdfPCell estadoCell = new PdfPCell(new Phrase(tu.getEstado(), fontCell));
                    estadoCell.setBackgroundColor(BaseColor.RED); // Color rojo para "RECHAZADA"
                    estadoCell.setHorizontalAlignment(Element.ALIGN_CENTER);
                    tabla.addCell(estadoCell);
                }
            }
            documento.add(tabla);
        } finally {
            db.close();
        }

        // Abrir el archivo generado
        Desktop.getDesktop().open(outputFile);

        documento.close();
        JOptionPane.showMessageDialog(null, "Reporte de tutorías RECHAZADAS creado correctamente.");

    } catch (DocumentException | IOException e) {
        manejarError(e);
    }
}

    private void manejarError(Exception e) {
        System.err.println("Error generando reporte: " + e.getMessage());
        JOptionPane.showMessageDialog(null,
                "Error al generar el reporte: " + e.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE);
    }

    private void agregarEncabezado(Document documento, String titulo) throws DocumentException, IOException {
        try {
            Image header = Image.getInstance("src/Imagenes/Logo.png");
            header.scaleToFit(100, 70);
            header.setAlignment(Chunk.ALIGN_CENTER);
            documento.add(header);
        } catch (IOException ex) {
            System.err.println("No se encontró la imagen del logo.");
        }

        Paragraph parrafo = new Paragraph();
        parrafo.setAlignment(Paragraph.ALIGN_CENTER);
        parrafo.add("Reporte creado por \n KUNTUR PROYECTO \n\n");
        parrafo.setFont(FontFactory.getFont("Tahoma", 18, Font.BOLD, BaseColor.DARK_GRAY));
        parrafo.add(titulo + "\n\n");
        documento.add(parrafo);
    }
}
