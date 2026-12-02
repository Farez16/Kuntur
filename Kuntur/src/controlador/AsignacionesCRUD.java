package controlador;

import com.db4o.Db4o;
import com.db4o.ObjectContainer;
import com.db4o.ObjectSet;
import com.db4o.query.Query;
import java.util.ArrayList;
import java.util.List;
import modelo.Asignaciones;
import modelo.Tutoria;

public class AsignacionesCRUD {

    public void crearAsignacion(Asignaciones materia) {
        // Guardamos la persona en la base de datos
        ObjectContainer base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());
        base.store(materia);
        base.close();
    }

    public int comprobarMateria(String Idmateria) {
        ObjectContainer base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());
        // Crear un ejemplo de Persona con solo el ID proporcionado
        ObjectSet<Asignaciones> resultado = base.queryByExample(new Asignaciones(Idmateria, null, null));
        // Verificamos si el resultado está vacío
        if (resultado.isEmpty()) {
            base.close();
            return 0; // Regresamos 0 si no se encontró el producto
        } else {
            base.close();
            return 1; // Regresamos 1 si el producto fue encontrado
        }

    }

    public Asignaciones obtenerMateria(String Idmateria) {
        ObjectContainer base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());
        try {
            // Crear el objeto ejemplo para buscar.
            Asignaciones buscarMateria = new Asignaciones(Idmateria, null, null);

            // Obtener los resultados de la búsqueda.
            ObjectSet<Asignaciones> resultados = base.get(buscarMateria);

            // Si hay resultados, devolver el primer elemento.
            if (!resultados.isEmpty()) {
                return resultados.next();
            }
            return null; // Si no hay resultados, retornar null.
        } finally {
            base.close(); // Asegurarse de cerrar la base de datos.
        }
    }

    public boolean actualizarMateria(Asignaciones materiaActualizada) {
        ObjectContainer base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());
        try {
            // Crear una persona con el ID para buscar en la base de datos
            Asignaciones materiaBuscada = new Asignaciones(materiaActualizada.getCodigoAsignacion(), null, null);
            ObjectSet<Asignaciones> resultado = base.queryByExample(materiaBuscada);

            // Verificar si la persona existe
            if (resultado.isEmpty()) {
                return false; // No se encontró la persona
            } else {
                // Obtener la persona existente
                Asignaciones materiaExistente = resultado.next();

                // Actualizar los valores de la persona existente con los del nuevo
                materiaExistente.setCodigoAsignacion(materiaActualizada.getCodigoAsignacion());
                materiaExistente.setCodigoMateria(materiaActualizada.getCodigoMateria());
                materiaExistente.setCodigoTutor(materiaActualizada.getCodigoTutor());

                // Guardar los cambios en la base de datos
                base.store(materiaExistente);
                return true; // Producto actualizado exitosamente
            }
        } finally {
            base.close(); // Asegurarse de cerrar la base de datos
        }
    }

    public int eliminarMateria(String Idmateria) {
        ObjectContainer base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());
        try {
            // 1. Verificar si la asignación existe
            Asignaciones plantilla = new Asignaciones(Idmateria, null, null);
            ObjectSet<Asignaciones> resultado = base.queryByExample(plantilla);

            if (resultado.isEmpty()) {
                return 0; // No existe
            }
            // 2. Verificar tutorías relacionadas usando el código de asignación
            Tutoria tutoriaConsulta = new Tutoria();
            tutoriaConsulta.setCodigoAsignacion(Idmateria); // Campo clave
            ObjectSet<Tutoria> tutorias = base.queryByExample(tutoriaConsulta);

            if (!tutorias.isEmpty()) {
                return 2; // Tiene tutorías
            }
            // 3. Eliminar si no hay dependencias
            base.delete(resultado.next());
            base.commit();
            return 1; // Eliminación exitosa

        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        } finally {
            base.close();
        }
    }

    public List<Asignaciones> buscarMaterias() {
        ObjectContainer base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());
        Asignaciones buscarMateria = new Asignaciones(null, null, null);
        ObjectSet resultadoBusqueda = base.get(buscarMateria);
        List<Asignaciones> materias = new ArrayList<>();
        // Iterar sobre el ObjectSet y obtener los objetos Producto
        while (resultadoBusqueda.hasNext()) {
            materias.add((Asignaciones) resultadoBusqueda.next());
        }

        base.close();
        return materias;
    }

    public List<Asignaciones> listarAsignaciones() {
        List<Asignaciones> tutores = new ArrayList<>();
        ObjectContainer base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());

        // Realizamos una consulta para obtener todos los Tutores guardados en la base
        ObjectSet<Asignaciones> resultado = base.query(Asignaciones.class);

        // Agregamos todos los resultados a la lista
        while (resultado.hasNext()) {
            tutores.add(resultado.next());
        }

        base.close();
        return tutores; // Retornamos la lista de tutores
    }

    public List<String> obtenerTutoresPorMateria(String materia) {
        ObjectContainer base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());
        List<String> tutores = new ArrayList<>();

        try {
            Query query = base.query();
            query.constrain(Asignaciones.class);
            query.descend("codigoMateria").constrain(materia);

            List<Asignaciones> asignaciones = query.execute();
            for (Asignaciones asignacion : asignaciones) {
                tutores.add(asignacion.getCodigoTutor());
            }
        } finally {
            base.close();
        }
        return tutores;
    }

    public int buscarAsignacionPorNombre(String nombreMateria) {
        List<Asignaciones> materias = new AsignacionesCRUD().listarAsignaciones(); // Obtener la lista de todas las materias

        for (Asignaciones materia : materias) {
            if (materia.getCodigoMateria().equalsIgnoreCase(nombreMateria)) {
                return 1; // Retorna 1 si encuentra la materia
            }
        }
        return 0; // Retorna 0 si no encuentra ninguna coincidencia
    }

    public int contarAsignaciones() {
        ObjectContainer base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());

        // Consultamos todas las asignaciones
        ObjectSet<Asignaciones> resultado = base.query(Asignaciones.class);

        int totalAsignaciones = resultado.size();
        base.close();
        return totalAsignaciones;
    }

}
