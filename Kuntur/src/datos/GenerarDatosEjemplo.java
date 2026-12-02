package datos;

import controlador.AdminCRUD;
import controlador.AsignacionesCRUD;
import controlador.EstudianteCRUD;
import controlador.MateriasCRUD;
import controlador.TutoresCRUD;
import controlador.TutoriaCRUD;
import java.io.File;
import java.util.Calendar;
import java.util.Date;
import modelo.Admin;
import modelo.Asignaciones;
import modelo.Configuracion;
import modelo.Estudiante;
import modelo.Horarios;
import modelo.Materias;
import modelo.NivelEducativoEstu;
import modelo.Persona;
import modelo.Tutor;
import modelo.Tutoria;
import modelo.Validaciones;

/**
 * Crea una base de datos db4o de ejemplo con datos ficticios.
 *
 * - Nombres inventados, correos @ejemplo.com y celulares 0990000000.
 * - Las cédulas empiezan por 99 (código de provincia que no existe en Ecuador),
 *   así que no corresponden a ninguna persona, pero pasan la validación de la app.
 *
 * Uso (desde la carpeta Kuntur/, con el proyecto compilado):
 *   java -cp "build/classes;../Librerias/*" datos.GenerarDatosEjemplo [--reemplazar]
 * La base se crea en DB_PATH (por defecto data/kuntur.yap).
 */
public class GenerarDatosEjemplo {

    public static final String CEDULA_ADMIN = cedulaFicticia(1);
    public static final String CEDULA_TUTOR = cedulaFicticia(2);
    public static final String CEDULA_ESTUDIANTE = cedulaFicticia(3);
    public static final String CLAVE_ADMIN = "Admin2025";
    public static final String CLAVE_TUTOR = "Tutor2025";
    public static final String CLAVE_ESTUDIANTE = "Estudiante2025";

    private static final String CELULAR = "0990000000";

    public static void main(String[] args) {
        File archivo = new File(Configuracion.rutaBaseDatos());
        boolean reemplazar = args.length > 0 && args[0].equals("--reemplazar");
        if (archivo.exists()) {
            if (!reemplazar) {
                System.out.println("Ya existe " + archivo.getAbsolutePath()
                        + ". Usa --reemplazar para borrarla y crear una nueva.");
                return;
            }
            if (!archivo.delete()) {
                System.out.println("No se pudo borrar " + archivo.getAbsolutePath());
                return;
            }
        }

        // ---------- Usuarios ----------
        Admin admin = persona(new Admin(), CEDULA_ADMIN, "ADMIN", "PRINCIPAL", "DEMO", "EJEMPLO",
                "FEMENINO", "admin@ejemplo.com", 35, CLAVE_ADMIN);
        new AdminCRUD().crearAdmin(admin);

        String[][] tutores = {
            // cédula, nombre1, nombre2, apellido1, apellido2, sexo, correo, edad, clave, institución
            {CEDULA_TUTOR, "TUTOR", "PRINCIPAL", "DEMO", "EJEMPLO", "MASCULINO", "tutor@ejemplo.com", "40", CLAVE_TUTOR, "UNIDAD EDUCATIVA DEMO"},
            {cedulaFicticia(4), "TUTORA", "SEGUNDA", "EJEMPLO", "DEMO", "FEMENINO", "tutora2@ejemplo.com", "33", "Tutora2025", "UNIDAD EDUCATIVA DEMO"},
            {cedulaFicticia(5), "TUTOR", "TERCERO", "PRUEBA", "DEMO", "MASCULINO", "tutor3@ejemplo.com", "45", "Tutor2026", "COLEGIO EJEMPLO"},
        };
        TutoresCRUD tutoresCRUD = new TutoresCRUD();
        for (String[] t : tutores) {
            Tutor tutor = persona(new Tutor(), t[0], t[1], t[2], t[3], t[4], t[5], t[6], Integer.parseInt(t[7]), t[8]);
            tutor.setInstitucion(t[9]);
            tutoresCRUD.crearTutor(tutor);
        }

        String[][] estudiantes = {
            // cédula, nombre1, nombre2, apellido1, apellido2, sexo, correo, edad, clave, nivel
            {CEDULA_ESTUDIANTE, "ESTUDIANTE", "PRINCIPAL", "DEMO", "EJEMPLO", "FEMENINO", "estudiante@ejemplo.com", "16", CLAVE_ESTUDIANTE, "BACHILLERATO"},
            {cedulaFicticia(6), "ESTUDIANTE", "DOS", "EJEMPLO", "DEMO", "MASCULINO", "estudiante2@ejemplo.com", "15", "Clave2025", "BACHILLERATO"},
            {cedulaFicticia(7), "ESTUDIANTE", "TRES", "PRUEBA", "DEMO", "FEMENINO", "estudiante3@ejemplo.com", "12", "Clave2025", "EDUCACION GENERAL BASICA"},
            {cedulaFicticia(8), "ESTUDIANTE", "CUATRO", "MUESTRA", "DEMO", "MASCULINO", "estudiante4@ejemplo.com", "11", "Clave2025", "EDUCACION GENERAL BASICA"},
            {cedulaFicticia(9), "ESTUDIANTE", "CINCO", "FICTICIO", "DEMO", "FEMENINO", "estudiante5@ejemplo.com", "17", "Clave2025", "BACHILLERATO"},
            {cedulaFicticia(10), "ESTUDIANTE", "SEIS", "INVENTADO", "DEMO", "MASCULINO", "estudiante6@ejemplo.com", "13", "Clave2025", "EDUCACION GENERAL BASICA"},
        };
        EstudianteCRUD estudianteCRUD = new EstudianteCRUD();
        for (String[] e : estudiantes) {
            Estudiante est = persona(new Estudiante(), e[0], e[1], e[2], e[3], e[4], e[5], e[6], Integer.parseInt(e[7]), e[8]);
            est.setNivelEducativo(new NivelEducativoEstu(e[9]));
            estudianteCRUD.crearEstudiante(est);
        }

        // ---------- Materias y asignaciones ----------
        String[][] materias = {
            {"MAT-1", "MATEMATICAS", "BACHILLERATO"},
            {"MAT-2", "FISICA", "BACHILLERATO"},
            {"MAT-3", "LENGUA Y LITERATURA", "EDUCACION GENERAL BASICA"},
            {"MAT-4", "CIENCIAS NATURALES", "EDUCACION GENERAL BASICA"},
        };
        MateriasCRUD materiasCRUD = new MateriasCRUD();
        for (String[] m : materias) {
            materiasCRUD.crearMateria(new Materias(m[0], m[1], m[2]));
        }

        String tutor1 = nombreTutor(tutores[0]);
        String tutor2 = nombreTutor(tutores[1]);
        String tutor3 = nombreTutor(tutores[2]);
        String[][] asignaciones = {
            {"ASIG-1", "MATEMATICAS", tutor1},
            {"ASIG-2", "FISICA", tutor1},
            {"ASIG-3", "LENGUA Y LITERATURA", tutor2},
            {"ASIG-4", "CIENCIAS NATURALES", tutor3},
            {"ASIG-5", "MATEMATICAS", tutor3},
        };
        AsignacionesCRUD asignacionesCRUD = new AsignacionesCRUD();
        for (String[] a : asignaciones) {
            // Igual que la app: (código de asignación, nombre de la materia, nombre del tutor)
            asignacionesCRUD.crearAsignacion(new Asignaciones(a[0], a[1], a[2]));
        }

        // ---------- Tutorías en distintos estados ----------
        String est1 = nombreEstudiante(estudiantes[0]);
        String est2 = nombreEstudiante(estudiantes[1]);
        String est3 = nombreEstudiante(estudiantes[2]);
        String est5 = nombreEstudiante(estudiantes[4]);
        TutoriaCRUD tutoriaCRUD = new TutoriaCRUD();
        //            id,       días, inicio,  fin,     tutor,  estado,       materia,               estudiante, tema,                         nivel
        tutoria(tutoriaCRUD, "TUTO-1", 3, "08:00", "09:00", tutor1, "PENDIENTE", "MATEMATICAS", est1, "ECUACIONES CUADRATICAS", "BACHILLERATO");
        tutoria(tutoriaCRUD, "TUTO-2", 4, "10:00", "11:00", tutor1, "ACEPTADA", "FISICA", est2, "LEYES DE NEWTON", "BACHILLERATO");
        tutoria(tutoriaCRUD, "TUTO-3", 5, "14:00", "15:00", tutor2, "RECHAZADA", "LENGUA Y LITERATURA", est3, "COMPRENSION LECTORA", "EDUCACION GENERAL BASICA");
        Tutoria fin = nuevaTutoria("TUTO-4", -7, "09:00", "10:00", tutor1, "FINALIZADA", "MATEMATICAS", est1, "DERIVADAS", "BACHILLERATO");
        fin.setAsistencia("ASISTIÓ");
        fin.setDescripcion("SE REVISARON EJERCICIOS DE DERIVADAS (DATOS DE EJEMPLO)");
        tutoriaCRUD.crearTutoria(fin);

        Tutoria cal = nuevaTutoria("TUTO-5", -14, "15:00", "16:00", tutor3, "CALIFICADO", "MATEMATICAS", est5, "FUNCIONES LINEALES", "BACHILLERATO");
        cal.setAsistencia("ASISTIÓ");
        cal.setDescripcion("SE PRACTICARON GRAFICAS DE FUNCIONES (DATOS DE EJEMPLO)");
        cal.setCalificacionEstu("9");
        cal.setObservacion("BUENA EXPLICACION (DATOS DE EJEMPLO)");
        tutoriaCRUD.crearTutoria(cal);

        tutoria(tutoriaCRUD, "TUTO-6", 6, "16:00", "17:00", tutor3, "PENDIENTE", "CIENCIAS NATURALES", nombreEstudiante(estudiantes[3]), "EL SISTEMA SOLAR", "EDUCACION GENERAL BASICA");

        System.out.println("Base de ejemplo creada en " + archivo.getAbsolutePath());
        System.out.println("Usuarios de prueba (cédula / contraseña):");
        System.out.println("  Administrador: " + CEDULA_ADMIN + " / " + CLAVE_ADMIN);
        System.out.println("  Tutor:         " + CEDULA_TUTOR + " / " + CLAVE_TUTOR);
        System.out.println("  Estudiante:    " + CEDULA_ESTUDIANTE + " / " + CLAVE_ESTUDIANTE);
    }

    /** Cédula de 10 dígitos con provincia 99 (inexistente) y dígito verificador que acepta la app. */
    static String cedulaFicticia(int numero) {
        String base = "99" + String.format("%07d", numero);
        for (int d = 0; d <= 9; d++) {
            if (Validaciones.ValidarCedula(base + d)) {
                return base + d;
            }
        }
        throw new IllegalStateException("No se encontró dígito verificador para " + base);
    }

    private static <T extends Persona> T persona(T p, String cedula, String nombre1, String nombre2,
            String apellido1, String apellido2, String sexo, String correo, int edad, String clave) {
        p.setCedula(cedula);
        p.setNombre1(nombre1);
        p.setNombre2(nombre2);
        p.setApellido1(apellido1);
        p.setApellido2(apellido2);
        p.setSexo(sexo);
        p.setCorreo(correo);
        p.setEdad(edad);
        p.setTelefono(CELULAR);
        p.setProvincia("AZUAY");
        p.setPassword(clave);
        return p;
    }

    private static String nombreTutor(String[] t) {
        return t[1] + " " + t[3];
    }

    private static String nombreEstudiante(String[] e) {
        return e[1] + " " + e[3];
    }

    private static Tutoria tutoria(TutoriaCRUD crud, String id, int diasDesdeHoy, String inicio, String fin,
            String tutor, String estado, String materia, String estudiante, String tema, String nivel) {
        Tutoria t = nuevaTutoria(id, diasDesdeHoy, inicio, fin, tutor, estado, materia, estudiante, tema, nivel);
        crud.crearTutoria(t);
        return t;
    }

    /** Misma forma en que la app crea una solicitud de tutoría (Ventana_Tutorias_Estudiante). */
    private static Tutoria nuevaTutoria(String id, int diasDesdeHoy, String inicio, String fin,
            String tutor, String estado, String materia, String estudiante, String tema, String nivel) {
        Calendar c = Calendar.getInstance();
        c.add(Calendar.DAY_OF_YEAR, diasDesdeHoy);
        Date fecha = c.getTime();
        return new Tutoria(id, new Horarios(inicio, fin, fecha), tutor, "", "0", estado, materia,
                estudiante, tema, nivel, "", "", "", "");
    }
}
