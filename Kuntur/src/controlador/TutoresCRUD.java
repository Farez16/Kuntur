package controlador;

import com.db4o.Db4o;
import com.db4o.ObjectContainer;
import com.db4o.ObjectSet;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import modelo.Asignaciones;
import modelo.Tutor;

public class TutoresCRUD {

    // Constructor de la clase TutorCRUD
    public TutoresCRUD() {

    }

    // Método para crear un tutor en la base de datos
    public void crearTutor(Tutor tutor) {
        // Guardamos el tutor en la base de datos (contraseña con BCrypt)
        tutor.setPassword(modelo.Contrasenas.hashSiHaceFalta(tutor.getPassword()));
        ObjectContainer base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());
        base.store(tutor);
        base.close();
    }

    // Método para comprobar si un tutor existe en la base de datos por su ID
    public int comprobarTutor(String cedula) {
        ObjectContainer base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());
        Tutor tutor = new Tutor();
        tutor.setCedula(cedula);
        // Crear un ejemplo de Tutor con solo el ID proporcionado
        ObjectSet<Tutor> resultado = base.queryByExample(tutor);
        // Verificamos si el resultado está vacío
        if (resultado.isEmpty()) {
            base.close();
            return 0; // Regresamos 0 si no se encontró el tutor
        } else {
            base.close();
            return 1; // Regresamos 1 si el tutor fue encontrado
        }
    }

    public int actualizarTutor(Tutor tutorActualizado) {
        ObjectContainer base = null;
        try {
            base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());
            Tutor tutorBusqueda = new Tutor();
            tutorBusqueda.setCedula(tutorActualizado.getCedula());
            ObjectSet<Tutor> resultado = base.queryByExample(tutorBusqueda);

            if (resultado.isEmpty()) {
                return 0;
            }

            // Obtener el tutor existente y actualizar sus datos
            Tutor tutorExistente = resultado.next();
            tutorExistente.setNombre1(tutorActualizado.getNombre1());
            tutorExistente.setNombre2(tutorActualizado.getNombre2());
            tutorExistente.setApellido1(tutorActualizado.getApellido1());
            tutorExistente.setApellido2(tutorActualizado.getApellido2());
            tutorExistente.setSexo(tutorActualizado.getSexo());
            tutorExistente.setCorreo(tutorActualizado.getCorreo());
            tutorExistente.setEdad(tutorActualizado.getEdad());
            tutorExistente.setTelefono(tutorActualizado.getTelefono());
            tutorExistente.setProvincia(tutorActualizado.getProvincia());
            tutorExistente.setImagenBytes(tutorActualizado.getImagenBytes());
            tutorExistente.setInstitucion(tutorActualizado.getInstitucion());
            tutorExistente.setImagenBytes(tutorActualizado.getImagenBytes());

            // Asegurar que la contraseña también se actualice si se proporciona una nueva
            if (tutorActualizado.getPassword() != null && !tutorActualizado.getPassword().isEmpty()) {
                tutorExistente.setPassword(modelo.Contrasenas.hashSiHaceFalta(tutorActualizado.getPassword()));
            }

            // Guardar cambios en la base de datos
            base.store(tutorExistente);
            return 1;
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        } finally {
            if (base != null) {
                base.close();
            }
        }
    }

    public int eliminarTutor(String cedula) {
        ObjectContainer base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());
        try {
            // Verificar si el tutor existe
            Tutor plantilla = new Tutor();
            plantilla.setCedula(cedula);
            ObjectSet<Tutor> resultado = base.queryByExample(plantilla);

            if (resultado.isEmpty()) {
                return 0; // No existe
            }
            // Verificar si tiene asignaciones
            Asignaciones asignacionConsulta = new Asignaciones();
            asignacionConsulta.setCodigoTutor(cedula);
            ObjectSet<Asignaciones> asignaciones = base.queryByExample(asignacionConsulta);

            if (!asignaciones.isEmpty()) {
                return 2; // Tiene asignaciones
            }
            // Eliminar al tutor si no hay asignaciones
            Tutor tutorExistente = resultado.next();
            base.delete(tutorExistente);
            base.commit();
            return 1; // Eliminado

        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        } finally {
            base.close();
        }
    }

    public List<Tutor> listarTutores() {
        List<Tutor> tutores = new ArrayList<>();
        ObjectContainer base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());

        // Realizamos una consulta para obtener todos los Tutores guardados en la base
        ObjectSet<Tutor> resultado = base.query(Tutor.class);

        // Agregamos todos los resultados a la lista
        while (resultado.hasNext()) {
            tutores.add(resultado.next());
        }

        base.close();
        return tutores; // Retornamos la lista de tutores
    }

    public Tutor obtenerTutorPorCedula(String cedula) {
        ObjectContainer base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());
        Tutor tutor = new Tutor();
        tutor.setCedula(cedula);

        ObjectSet<Tutor> resultado = base.queryByExample(tutor);

        if (resultado.isEmpty()) {
            base.close();
            return null; // Si no se encuentra el tutor, retorna null
        }

        Tutor tutorEncontrado = resultado.next();
        base.close();
        return tutorEncontrado; // Devuelve el objeto Tutor encontrado
    }

    public int contarTutores() {
        ObjectContainer base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());

        // Consultamos todos los tutores
        ObjectSet<Tutor> resultado = base.query(Tutor.class);

        int totalTutores = resultado.size();
        base.close();
        return totalTutores;
    }

}
