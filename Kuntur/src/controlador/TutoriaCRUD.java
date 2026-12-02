package controlador;

import com.db4o.Db4o;
import com.db4o.ObjectContainer;
import com.db4o.ObjectSet;
import com.db4o.query.Query;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import modelo.Tutoria;
import modelo.Horarios;

public class TutoriaCRUD {

    // Constructor de la clase TutoriaCRUD
    public TutoriaCRUD() {
    }

    // Método para crear una tutoría en la base de datos
    public void crearTutoria(Tutoria tutoria) {
        ObjectContainer base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());
        base.store(tutoria); // Guardamos la tutoría
        base.commit();  // Confirmamos cambios
        base.close();
    }

    // Busca tutorías solo por idTutoria (consulta SODA).
    // Un objeto de ejemplo con campos "" no sirve: db4o usa esos "" como filtros.
    private static ObjectSet<Tutoria> buscarPorId(ObjectContainer base, String idTutoria) {
        Query query = base.query();
        query.constrain(Tutoria.class);
        query.descend("idTutoria").constrain(idTutoria);
        return query.execute();
    }

    // Método para comprobar si una tutoría existe en la base de datos por su ID
    public int comprobarTutoria(String idTutoria) {
        ObjectContainer base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());
        try {
            return buscarPorId(base, idTutoria).isEmpty() ? 0 : 1;
        } finally {
            base.close();
        }
    }

    /**
     * Siguiente ID libre con formato TUTO-n: el mayor número existente + 1.
     * Así no se repite un ID aunque se hayan eliminado tutorías.
     */
    public String generarSiguienteId() {
        ObjectContainer base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());
        try {
            int mayor = 0;
            Query query = base.query();
            query.constrain(Tutoria.class);
            ObjectSet<Tutoria> todas = query.execute();
            for (Tutoria t : todas) {
                String id = t.getIdTutoria();
                if (id != null && id.startsWith("TUTO-")) {
                    try {
                        mayor = Math.max(mayor, Integer.parseInt(id.substring(5).trim()));
                    } catch (NumberFormatException e) {
                        // ID con otro formato: se ignora
                    }
                }
            }
            return "TUTO-" + (mayor + 1);
        } finally {
            base.close();
        }
    }

    public int actualizarTutoria(Tutoria tutoriaActualizada) {
        ObjectContainer base = null;
        try {
            base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());

            // Buscar la tutoría utilizando solo el ID
            ObjectSet<Tutoria> resultado = buscarPorId(base, tutoriaActualizada.getIdTutoria());

            if (resultado.isEmpty()) {
                System.out.println("No se encontró la tutoría con ID: " + tutoriaActualizada.getIdTutoria());
                return 0; // No se encontró la tutoría
            }

            // Obtener la tutoría existente y actualizarla
            Tutoria tutoriaExistente = resultado.next();
            tutoriaExistente.setHorario(tutoriaActualizada.getHorario());
            tutoriaExistente.setObservacion(tutoriaActualizada.getObservacion());
            tutoriaExistente.setCalificacionEstu(tutoriaActualizada.getCalificacionEstu());
            tutoriaExistente.setEstado(tutoriaActualizada.getEstado());
            tutoriaExistente.setNombreMateria(tutoriaActualizada.getNombreMateria());
            tutoriaExistente.setListaEstudiantes(tutoriaActualizada.getListaEstudiantes());
            tutoriaExistente.setTemaTuto(tutoriaActualizada.getTemaTuto());
            tutoriaExistente.setNivelEducativo(tutoriaActualizada.getNivelEducativo());
            tutoriaExistente.setDescripcion(tutoriaActualizada.getDescripcion());
            tutoriaExistente.setAsistencia(tutoriaActualizada.getAsistencia());

            // Guardar los cambios en la base de datos
            base.store(tutoriaExistente);
            base.commit();  // Confirmar los cambios
            System.out.println("Tutoría actualizada exitosamente.");
            return 1; // Tutoría actualizada exitosamente

        } catch (Exception e) {
            e.printStackTrace();
            return -1; // Error inesperado
        } finally {
            if (base != null) {
                base.close();
            }
        }
    }

    public int eliminarTutoria(Tutoria tutoria) {
        ObjectContainer base = null;
        try {
            base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());

            // Buscar la tutoría utilizando el objeto recibido
            ObjectSet<Tutoria> resultado = base.queryByExample(tutoria);

            if (resultado.isEmpty()) {
                System.out.println("No se encontró la tutoría: " + tutoria);
                return 0; // No se encontró la tutoría
            }

            // Obtener la tutoría existente y eliminarla
            Tutoria tutoriaExistente = resultado.next();
            base.delete(tutoriaExistente);
            base.commit();  // Confirmar los cambios
            System.out.println("Tutoría eliminada exitosamente.");
            return 1; // Tutoría eliminada exitosamente

        } catch (Exception e) {
            e.printStackTrace();
            return -1; // Error inesperado
        } finally {
            if (base != null) {
                base.close();
            }
        }
    }

    // Método para listar todas las tutorías
    public List<Tutoria> listarTutorias() {
        List<Tutoria> tutorias = new ArrayList<>();
        ObjectContainer base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());

        // Consultamos todas las tutorías
        ObjectSet<Tutoria> resultado = base.query(Tutoria.class);

        while (resultado.hasNext()) {
            tutorias.add(resultado.next());
        }

        base.close();
        return tutorias;
    }

    // Método para obtener una tutoría por su ID
    public Tutoria obtenerTutoriaPorId(String idTutoria) {
        // Abre la base de datos
        ObjectContainer base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());

        try {
            // Crea un objeto Tutoria solo con el idTutoria para hacer la búsqueda
            Tutoria tutoriaEjemplo = new Tutoria();
            tutoriaEjemplo.setIdTutoria(idTutoria);

            // Realiza la búsqueda en la base de datos
            ObjectSet<Tutoria> resultado = base.queryByExample(tutoriaEjemplo);

            // Si no se encuentra la tutoría, retorna null
            if (resultado.isEmpty()) {
                return null;
            }

            // Si se encuentra, devuelve la tutoría
            return resultado.next();

        } finally {
            // Asegúrate de cerrar la base de datos en el bloque finally
            base.close();
        }
    }
    // Método para comprobar si ya existe una tutoría con los mismos parámetros

    public boolean verificarDuplicadoTutoria(String nombreMateria, String horaInicio, String horaFin, Date fecha) {
        ObjectContainer base = null;
        try {
            // Abrir la base de datos
            base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());

            // Crear un objeto de tutoría con los parámetros relevantes
            Tutoria tutoriaEjemplo = new Tutoria(null, new Horarios(horaInicio, horaFin, fecha), null, "", "", "", nombreMateria, null, "", "", "", "", "", "");

            // Realizar la consulta para buscar tutorías que coincidan con el ejemplo
            ObjectSet<Tutoria> resultado = base.queryByExample(tutoriaEjemplo);

            // Si ya existen resultados, significa que hay una tutoría duplicada
            return !resultado.isEmpty();
        } catch (Exception e) {
            e.printStackTrace();
            return false;  // Si ocurre un error, se asume que no hay duplicado
        } finally {
            // Cerrar la base de datos sin necesidad de verificar si está cerrada
            if (base != null) {
                base.close();
            }
        }
    }

    public boolean verificarDisponibilidadTutor(String nombreTutor, String horaInicio, String horaFin, Date fecha) {
        ObjectContainer base = null;
        try {
            base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());

            // Consultar todas las tutorías del tutor
            ObjectSet<Tutoria> tutorias = base.query(Tutoria.class);

            for (Tutoria tutoria : tutorias) {
                // Si el tutor ya tiene una tutoría en el mismo horario, retornamos false
                if (tutoria.getListaEstudiantes().contains(nombreTutor)) {
                    if (tutoria.getHorario().getFecha().equals(fecha)) {
                        if (horaInicio.compareTo(tutoria.getHorario().getHoraFin()) < 0 && horaFin.compareTo(tutoria.getHorario().getHoraInicio()) > 0) {
                            return false; // El tutor ya tiene una tutoría en ese horario
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (base != null) {
                base.close();
            }
        }
        return true; // El tutor está disponible
    }

    public Tutoria buscarTutoria(String materia, String tema, String nivel, String horaInicio, String horaFin, String estado) {
        List<Tutoria> tutorias = new TutoriaCRUD().listarTutorias(); // Obtener la lista de todas las tutorías

        for (Tutoria t : tutorias) {
            // Convertir la fecha de la tutoría a String para compararla con la fecha seleccionada
            String fechaTutoria = t.getHorario().getFecha().toString(); // O usar el formato adecuado si es necesario

            // Comparar los valores
            if (t.getNombreMateria().equals(materia)
                    && t.getTemaTuto().equals(tema)
                    && t.getNivelEducativo().equals(nivel)
                    && t.getHorario().getHoraInicio().equals(horaInicio)
                    && t.getHorario().getHoraFin().equals(horaFin)
                    && t.getEstado().equals(estado)) {
                return t; // Retorna la tutoría que coincide
            }
        }
        return null; // Retorna null si no se encuentra ninguna coincidencia
    }

    public void actualizarCalificacionYObservacion(String idTutoria, String calificacion, String observacion, String estado) {
        ObjectContainer base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());

        try {
            // Buscar la tutoría por ID
            Tutoria tutoriaEjemplo = new Tutoria();
            tutoriaEjemplo.setIdTutoria(idTutoria);
            ObjectSet<Tutoria> resultado = base.queryByExample(tutoriaEjemplo);

            if (!resultado.isEmpty()) {
                Tutoria tutoria = resultado.next();
                tutoria.setCalificacionEstu(calificacion);
                tutoria.setObservacion(observacion);
                tutoria.setEstado(estado);  // Cambiar estado a "CALIFICADO"

                base.store(tutoria); // Guardar cambios en la base de datos
            }
        } finally {
            base.close();
        }
    }

    public boolean actualizarEstadoTutoria(Tutoria tutoria) {
        ObjectContainer base = null;
        try {
            // Abrir la base de datos
            base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());

            // Buscar la tutoría por su ID
            Query query = base.query();
            query.constrain(Tutoria.class);
            query.descend("idTutoria").constrain(tutoria.getIdTutoria());

            ObjectSet<Tutoria> resultados = query.execute();

            if (!resultados.isEmpty()) {
                Tutoria tutorEncontrado = resultados.next(); // Obtener la tutoría encontrada

                // Actualizar el estado de la tutoría
                tutorEncontrado.setEstado(tutoria.getEstado());

                // Actualizar la asistencia seleccionada
                tutorEncontrado.setAsistencia(tutoria.getAsistencia());

                // Si el estado es "RECHAZADA", actualizar la descripción
                if ("RECHAZADA".equals(tutoria.getEstado())) {
                    tutorEncontrado.setDescripcion(tutoria.getDescripcion());
                }

                // Guardar los cambios en la base de datos
                base.store(tutorEncontrado);
                base.commit(); // Confirmar la transacción

                return true;
            } else {
                return false; // No se encontró la tutoría
            }
        } catch (Exception e) {
            e.printStackTrace();
            if (base != null) {
                base.rollback(); // Deshacer la transacción en caso de error
            }
            return false;
        } finally {
            if (base != null) {
                base.close(); // Cerrar la conexión
            }
        }
    }
    // Método para filtrar tutorías por rango de fechas

    public List<Tutoria> filtrarTutoriasPorFechas(LocalDate fechaInicio, LocalDate fechaFin) {
        List<Tutoria> todasTutorias = listarTutorias();
        return todasTutorias.stream()
                .filter(tutoria -> {
                    LocalDate fechaTutoria = tutoria.getHorario().getFecha().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
                    return (fechaTutoria.isEqual(fechaInicio) || fechaTutoria.isAfter(fechaInicio))
                            && (fechaTutoria.isEqual(fechaFin) || fechaTutoria.isBefore(fechaFin));
                })
                .collect(Collectors.toList());
    }

    public int buscarTutoriaPorNombreTutorYNombreMateria(String nombreTutor, String nombreMateria) {
        List<Tutoria> tutorias = new TutoriaCRUD().listarTutorias(); // Obtener la lista de todas las tutorías

        for (Tutoria t : tutorias) {
            // Comparar el nombre del tutor y el nombre de la materia
            if (t.getNombretutor().equalsIgnoreCase(nombreTutor) && t.getNombreMateria().equalsIgnoreCase(nombreMateria)) {
                return 1; // Retorna 1 si encuentra la tutoría
            }
        }
        return 0; // Retorna 0 si no encuentra ninguna coincidencia
    }

    public int buscarTutoriaPorNombreTutor(String nombreTutor) {
        List<Tutoria> tutorias = new TutoriaCRUD().listarTutorias(); // Obtener la lista de todas las tutorías

        for (Tutoria t : tutorias) {
            // Comparar el nombre del tutor y el nombre de la materia
            if (t.getNombretutor().equalsIgnoreCase(nombreTutor)) {
                return 1; // Retorna 1 si encuentra la tutoría
            }
        }
        return 0; // Retorna 0 si no encuentra ninguna coincidencia
    }

    public int buscarTutoriaPorNombreEstudiante(String nombreEstudiante) {
        List<Tutoria> tutorias = new TutoriaCRUD().listarTutorias(); // Obtener la lista de todas las tutorías

        for (Tutoria t : tutorias) {
            // Comparar el nombre del tutor y el nombre de la materia
            if (t.getListaEstudiantes().equalsIgnoreCase(nombreEstudiante)) {
                return 1; // Retorna 1 si encuentra la tutoría
            }
        }
        return 0; // Retorna 0 si no encuentra ninguna coincidencia
    }

    public int contarTutoriasAceptadas(String nomTutor) {
        int contador = 0;
        ObjectContainer base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());

        // Consultamos todas las tutorías
        ObjectSet<Tutoria> resultado = base.query(Tutoria.class);

        // Contamos las que tienen estado "aceptado"
        for (Tutoria tutoria : resultado) {
            if ("ACEPTADA".equalsIgnoreCase(tutoria.getEstado()) && nomTutor.equals(tutoria.getNombretutor())) {
                contador++;
            }
        }

        base.close();
        return contador;
    }
    
    public int contarTutoriasPendientes(String nomTutor) {
    int contador = 0;
    ObjectContainer base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());

    // Consultamos todas las tutorías
    ObjectSet<Tutoria> resultado = base.query(Tutoria.class);

    // Contamos las que tienen estado "PENDIENTE" o "CALIFICADA" y coinciden con el nombre del tutor
    for (Tutoria tutoria : resultado) {
        if (("PENDIENTE".equals(tutoria.getEstado())) && nomTutor.equals(tutoria.getNombretutor())) {
            contador++;
        }
    }

    base.close();
    return contador;
}

    public int contarTutoriasCalificadas(String nomTutor) {
        int contador = 0;
        ObjectContainer base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());

        // Consultamos todas las tutorías
        ObjectSet<Tutoria> resultado = base.query(Tutoria.class);

        // Contamos las que tienen estado "aceptado"
        for (Tutoria tutoria : resultado) {
            if (("CALIFICADO".equals(tutoria.getEstado())) && nomTutor.equals(tutoria.getNombretutor())) {
                contador++;
            }
        }

        base.close();
        return contador;
    }
    
    public int contarTutoriasFinales(String nomTutor) {
    int contador = 0;
    ObjectContainer base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());

    // Consultamos todas las tutorías
    ObjectSet<Tutoria> resultado = base.query(Tutoria.class);

    // Contamos las que tienen estado "PENDIENTE" o "CALIFICADA" y coinciden con el nombre del tutor
    for (Tutoria tutoria : resultado) {
        if (("FINALIZADA".equals(tutoria.getEstado()) || "CALIFICADA".equals(tutoria.getEstado())) 
            && nomTutor.equals(tutoria.getNombretutor())) {
            contador++;
        }
    }

    base.close();
    return contador;
}

}
