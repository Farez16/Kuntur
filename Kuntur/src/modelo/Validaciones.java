package modelo;

import com.db4o.Db4o;
import com.db4o.ObjectContainer;
import com.db4o.ObjectSet;
import controlador.HorariosCRUD;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.swing.JOptionPane;

public class Validaciones {

    public int validarAdmin(Admin admin) {
        // Validar cédula
        if (!ValidarCedula(admin.getCedula())) {
            return 1;  // Error de cédula
        }

        // Validar nombres (solo letras y no vacíos)
        if (!admin.getNombre1().matches("^[a-zA-ZÁÉÍÓÚáéíóúÑñ ]+$") || admin.getNombre1().isEmpty()
                || !admin.getNombre2().matches("^[a-zA-ZÁÉÍÓÚáéíóúÑñ ]+$") || admin.getNombre2().isEmpty()) {
            return 2;  // Error de nombres
        }

        // Validar apellidos (solo letras y no vacíos)
        if (!admin.getApellido1().matches("^[a-zA-ZÁÉÍÓÚáéíóúÑñ ]+$") || admin.getApellido1().isEmpty()
                || !admin.getApellido2().matches("^[a-zA-ZÁÉÍÓÚáéíóúÑñ ]+$") || admin.getApellido2().isEmpty()) {
            return 3;  // Error de apellidos
        }

        // Validar sexo
        if (!admin.getSexo().toUpperCase().matches("^(MASCULINO|FEMENINO)$")) {
        return 4;
        }

    // Modificar validación de provincia
        if (!admin.getProvincia().toUpperCase().matches("^[A-ZÁÉÍÓÚÑ ]+$")) {
        return 7;
        }

        // Validar edad
        if (admin.getEdad() < 18 || admin.getEdad() > 100) {
            return 5;  // Edad fuera del rango permitido
        }

        // Validar teléfono (debe tener 10 dígitos)
        if (!admin.getTelefono().matches("^\\d{10}$")) {
            return 6;  // Error de teléfono
        }
        // Validar provincia no valida
        if (admin.getProvincia() == null || admin.getProvincia().isEmpty() || admin.getProvincia().equals("-Seleccione")) {
            return 7;  // Error de provincia
        }

        // Validar contraseña (mínimo 8 caracteres, al menos una letra y un número)
        if (admin.getPassword().length() < 8 || !admin.getPassword().matches(".*[a-zA-Z].*") || !admin.getPassword().matches(".*\\d.*")) {
            return 8;  // Error de contraseña
        }

        // Validar correo electrónico
        if (!CorreoValido(admin.getCorreo())) {
            return 9;  // Error de correo electrónico
        }

        return 0; // Todo es válido
    }

    public int ValidarTutor(Tutor tutor) {

        // Validar cédula
        if (tutor.getCedula() == null || !ValidarCedula(tutor.getCedula())) {
            return 1;  // Error de cédula
        }

        // Validar nombres (solo letras y no vacíos)
        if (tutor.getNombre1() == null || tutor.getNombre1().isEmpty() || !tutor.getNombre1().matches("^[a-zA-ZÁÉÍÓÚáéíóúÑñ ]+$")
                || tutor.getNombre2() == null || tutor.getNombre2().isEmpty() || !tutor.getNombre2().matches("^[a-zA-ZÁÉÍÓÚáéíóúÑñ ]+$")) {
            return 2;  // Error de nombres
        }

        // Validar apellidos (solo letras y no vacíos)
        if (tutor.getApellido1() == null || tutor.getApellido1().isEmpty() || !tutor.getApellido1().matches("^[a-zA-ZÁÉÍÓÚáéíóúÑñ ]+$")
                || tutor.getApellido2() == null || tutor.getApellido2().isEmpty() || !tutor.getApellido2().matches("^[a-zA-ZÁÉÍÓÚáéíóúÑñ ]+$")) {
            return 3;  // Error de apellidos
        }

        // Validar sexo
        if (!tutor.getSexo().toUpperCase().matches("^(MASCULINO|FEMENINO)$")) {
        return 4;
        }
        // Validar edad (adultos entre 18 y 100 años)
        if (tutor.getEdad() < 18 || tutor.getEdad() > 100) {
            return 5;  // Edad fuera del rango permitido
        }

        // Validar teléfono (debe tener 10 dígitos)
        if (tutor.getTelefono() == null || !tutor.getTelefono().matches("^\\d{10}$")) {
            return 6;  // Error de teléfono
        }

        // Validar provincia (no vacío y válido)
        if (tutor.getProvincia() == null || tutor.getProvincia().equals("Seleccione")) {
            return 7;  // Error de provincia
        }

        // Validar contraseña (mínimo 8 caracteres, al menos una letra y un número)
        if (tutor.getPassword() == null || tutor.getPassword().length() < 8
                || !tutor.getPassword().matches(".*[a-zA-Z].*")
                || !tutor.getPassword().matches(".*\\d.*")) {
            return 8;  // Error de contraseña
        }

        // Validar institución (no vacío y válido)
        if (tutor.getInstitucion() == null || tutor.getInstitucion().equals("Seleccione")) {
            return 9;  // Error de institución
        }

        // Validar correo electrónico
        if (tutor.getCorreo() == null || !CorreoValido(tutor.getCorreo())) {
            return 10;  // Error de correo electrónico
        }

        return 0; // Todo es válido
    }

    public int ValidarEstudiante(Estudiante estudiante) {

        // Validar cédula
        if (!ValidarCedula(estudiante.getCedula())) {
            return 1;  // Error de cédula
        }

        // Validar nombres (solo letras y no vacíos)
        if (!estudiante.getNombre1().matches("^[a-zA-ZÁÉÍÓÚáéíóúÑñ ]+$") || estudiante.getNombre1().isEmpty()
                || !estudiante.getNombre2().matches("^[a-zA-ZÁÉÍÓÚáéíóúÑñ ]+$") || estudiante.getNombre2().isEmpty()) {
            return 2;  // Error de nombres
        }

        // Validar apellidos (solo letras y no vacíos)
        if (!estudiante.getApellido1().matches("^[a-zA-ZÁÉÍÓÚáéíóúÑñ ]+$") || estudiante.getApellido1().isEmpty()
                || !estudiante.getApellido2().matches("^[a-zA-ZÁÉÍÓÚáéíóúÑñ ]+$") || estudiante.getApellido2().isEmpty()) {
            return 3;  // Error de apellidos
        }

        // Validar sexo
        if (!estudiante.getSexo().toUpperCase().matches("^(MASCULINO|FEMENINO)$")) {
        return 4;
        }

        // Validar edad (ahora validamos directamente el atributo edad)
        if (estudiante.getEdad() < 5 || estudiante.getEdad() > 100) {  // Ajuste para el rango de edad
            return 5;  // Edad fuera del rango permitido
        }

        // Validar teléfono (debe tener 10 dígitos)
        if (!estudiante.getTelefono().matches("^\\d{10}$")) {
            return 6;  // Error de teléfono
        }

        // Validar provincia (no vacío)
        if (estudiante.getProvincia().isEmpty()) {
            return 7;  // Error de provincia
        }

        // Validar nivel educativo (solo los valores permitidos)
        if (estudiante.getNivelEducativo().equals("Seleccione")) {

            return 8;  // Error de nivel educativo
        }
        // Validar contraseña (mínimo 8 caracteres, al menos una letra y un número)
        if (estudiante.getPassword().length() < 8 || !estudiante.getPassword().matches(".*[a-zA-Z].*") || !estudiante.getPassword().matches(".*\\d.*")) {
            return 9;  // Error de contraseña
        }

        // Validar correo electrónico
        if (!CorreoValido(estudiante.getCorreo())) {
            return 10;  // Error de correo electrónico
        }

        return 0; // Todo es válido
    }

    //Metodo para Validar Materias
    public int validarMateria(String Idmateria, String nombremateria, String nivelEducativo) {
        if (!Idmateria.matches("^MAT-\\d+$")) {
            return 1;
        }
        if (!nombremateria.matches("^[a-zA-ZÁÉÍÓÚáéíóúÑñ ]+$") || nombremateria.isEmpty()) {
            return 2;
        }
        if (nivelEducativo.equals("SELECCIONE")) {
            return 3;
        }

        return 0;
    }

    public static boolean ValidarCedula(String cedula) {
        int suma = 0;

        if (cedula == null || cedula.length() != 10 || !cedula.matches("\\d+")) {
            return false;
        }

        int a[] = new int[cedula.length() / 2];
        int b[] = new int[cedula.length() / 2];
        int c = 0;
        int d = 1;

        for (int i = 0; i < cedula.length() / 2; i++) {
            a[i] = Integer.parseInt(String.valueOf(cedula.charAt(c)));
            c = c + 2;

            if (i < (cedula.length() / 2) - 1) {
                b[i] = Integer.parseInt(String.valueOf(cedula.charAt(d)));
                d = d + 2;
            }
        }

        for (int i = 0; i < a.length; i++) {
            a[i] = a[i] * 2;
            if (a[i] > 9) {
                a[i] = a[i] - 9;
            }
            suma = suma + a[i] + b[i];
        }

        int aux = suma / 10;
        int dec = (aux + 1) * 10;

        int ultimoDigito = Integer.parseInt(String.valueOf(cedula.charAt(cedula.length() - 1)));

        if ((dec - suma) == ultimoDigito) {
            return true;
        } else if (suma % 10 == 0 && ultimoDigito == 0) {
            return true;
        } else {
            return false;
        }
    }

    public int validarHorarioTutoria(Horarios horarioTutoria, HorariosCRUD horariosCRUD) {
        ObjectContainer db = horariosCRUD.obtenerBase();

        // Validar que la hora de inicio no sea igual a la hora de fin
        if (horarioTutoria.getHoraInicio().equals(horarioTutoria.getHoraFin())) {
            return 3;  // Error: La hora de inicio no puede ser igual a la hora de fin
        }

        // Validar que la hora de inicio no sea mayor que la de fin
        if (horarioTutoria.getHoraInicio().compareTo(horarioTutoria.getHoraFin()) >= 0) {
            return 4;  // Error: La hora de inicio no puede ser mayor o igual a la hora de fin
        }

        // Validar que el horario no esté vacío
        if (horarioTutoria.getHoraInicio().isEmpty() || horarioTutoria.getHoraFin().isEmpty()) {
            return 1;  // Error: Horarios vacíos
        }

        // Verificar que la fecha y los horarios no se superpongan con tutorías existentes
        // Buscar todas las tutorías existentes en la base de datos
        ObjectSet<Horarios> tutoriasExistentes = db.query(Horarios.class);

        for (Horarios tutoria : tutoriasExistentes) {
            // Comprobar si la fecha es la misma y si los horarios se superponen
            if (tutoria.getFecha().equals(horarioTutoria.getFecha())) {
                // Si la hora de inicio de la nueva tutoría está dentro del rango de alguna tutoría existente
                if (horarioTutoria.getHoraInicio().compareTo(tutoria.getHoraFin()) < 0
                        && horarioTutoria.getHoraFin().compareTo(tutoria.getHoraInicio()) > 0) {
                    db.close();
                    return 2;  // Error: Horario superpuesto con otra tutoría
                }
            }
        }

        db.close();
        return 0;  // Horario válido
    }

    public boolean ValidarMateriaIdNombre(String nombremateria, String nivelEducativo) {
        boolean materiaExiste = false;
        ObjectContainer base = null;

        try {
            base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());
            Materias materiaConsulta = new Materias(null, nombremateria, nivelEducativo);
            ObjectSet<Materias> materiasExistentes = base.queryByExample(materiaConsulta);

            for (Materias materia : materiasExistentes) {
                if (materia.getNombremateria().equalsIgnoreCase(nombremateria)
                        && materia.getNivelEducativo().equalsIgnoreCase(nivelEducativo)) {
                    materiaExiste = true;
                    break;
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al acceder a la base de datos.", "Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            if (base != null) {
                base.close(); // Cerrar manualmente la base de datos
            }
        }

        return materiaExiste;
    }
    // Método para validar formato de correo electrónico

    public boolean CorreoValido(String correo) {
        if (correo == null || correo.isEmpty()) {
            return false;
        }
        String patronCorreo = "^[\\w._%+-]+@[\\w.-]+\\.[a-zA-Z]{2,}$";
        Pattern pattern = Pattern.compile(patronCorreo);
        Matcher matcher = pattern.matcher(correo);
        return matcher.matches();
    }

    public boolean existeAsignacion(String idMateria, String idTutor) {
        ObjectContainer base = null;

        try {
            base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());

            // 1. Crear un objeto Asignacion con los IDs a buscar
            Asignaciones asignacionConsulta = new Asignaciones(null, idMateria, idTutor);

            // 2. Buscar si existe una asignación igual en la base de datos
            ObjectSet<Asignaciones> asignacionesExistentes = base.queryByExample(asignacionConsulta);

            // 3. Devolver true si se encuentra alguna asignación, false en caso contrario
            return !asignacionesExistentes.isEmpty();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al acceder a la base de datos: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace(); // Imprime la traza del error para depuración
            return false; // En caso de error, asumimos que no existe la asignación (o puedes manejarlo diferente)
        } finally {
            if (base != null) {
                base.close();
            }
        }

    }

}
