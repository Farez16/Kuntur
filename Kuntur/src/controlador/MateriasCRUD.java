package controlador;

import com.db4o.Db4o;
import com.db4o.ObjectContainer;
import com.db4o.ObjectSet;
import com.db4o.query.Query;
import java.util.ArrayList;
import java.util.List;
import modelo.Asignaciones;
import modelo.Materias;
import modelo.Tutoria;

public class MateriasCRUD {

    public MateriasCRUD() {
    }

    // Método para crear un persona en la base de datos
    public void crearMateria(Materias materia) {
        // Guardamos la persona en la base de datos
        ObjectContainer base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());
        base.store(materia);
        base.close();
    }

    // Método para comprobar si una persona existe en la base de datos por su ID
    public int comprobarMateria(String Idmateria) {
        ObjectContainer base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());
        // Crear un ejemplo de Persona con solo el ID proporcionado
        ObjectSet<Materias> resultado = base.queryByExample(new Materias(Idmateria, null, null));
        // Verificamos si el resultado está vacío
        if (resultado.isEmpty()) {
            base.close();
            return 0; // Regresamos 0 si no se encontró el producto
        } else {
            base.close();
            return 1; // Regresamos 1 si el producto fue encontrado
        }

    }

    public Materias obtenerMateria(String Idmateria) {
        ObjectContainer base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());
        try {
            // Crear el objeto ejemplo para buscar.
            Materias buscarMateria = new Materias(Idmateria, null, null);

            // Obtener los resultados de la búsqueda.
            ObjectSet<Materias> resultados = base.get(buscarMateria);

            // Si hay resultados, devolver el primer elemento.
            if (!resultados.isEmpty()) {
                return resultados.next();
            }
            return null; // Si no hay resultados, retornar null.
        } finally {
            base.close(); // Asegurarse de cerrar la base de datos.
        }
    }

    public boolean actualizarMateria(Materias materiaActualizada) {
        ObjectContainer base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());
        try {
            // Crear una persona con el ID para buscar en la base de datos
            Materias materiaBuscada = new Materias(materiaActualizada.getIdmateria(), null, null);
            ObjectSet<Materias> resultado = base.queryByExample(materiaBuscada);

            // Verificar si la persona existe
            if (resultado.isEmpty()) {
                return false; // No se encontró la persona
            } else {
                // Obtener la persona existente
                Materias materiaExistente = resultado.next();

                // Actualizar los valores de la persona existente con los del nuevo
                materiaExistente.setIdmateria(materiaActualizada.getIdmateria());
                materiaExistente.setNombremateria(materiaActualizada.getNombremateria());
                materiaExistente.setNivelEducativo(materiaActualizada.getNivelEducativo());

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
        
        if (resultado.isEmpty()) return 0; // No existe
        
        // 2. Verificar tutorías relacionadas usando el código de asignación
        Tutoria tutoriaConsulta = new Tutoria();
        tutoriaConsulta.setCodigoAsignacion(Idmateria); // Campo clave
        ObjectSet<Tutoria> tutorias = base.queryByExample(tutoriaConsulta);
        
        if (!tutorias.isEmpty()) return 2; // Tiene tutorías
        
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
    public List<Materias> buscarMaterias() {
        ObjectContainer base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());
        Materias buscarMateria = new Materias(null, null, null);
        ObjectSet resultadoBusqueda = base.get(buscarMateria);
        List<Materias> materias = new ArrayList<>();
        // Iterar sobre el ObjectSet y obtener los objetos Producto
        while (resultadoBusqueda.hasNext()) {
            materias.add((Materias) resultadoBusqueda.next());
        }

        base.close();
        return materias;
    }

    public Materias obtenerMateriaPorNombre(String nombremateria) {
        ObjectContainer base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());
        try {
            // Crear el objeto ejemplo para buscar por nombre.
            Materias buscarMateria = new Materias(null, nombremateria, null);

            // Obtener los resultados de la búsqueda.
            ObjectSet<Materias> resultados = base.get(buscarMateria);

            // Si hay resultados, devolver el primer elemento.
            if (!resultados.isEmpty()) {
                return resultados.next();
            }
            return null; // Si no hay resultados, retornar null.
        } finally {
            base.close(); // Asegurarse de cerrar la base de datos.
        }
    }

    public List<String> obtenerMateriasPorNivel(String nivelEducativo) {
        ObjectContainer base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());
        List<String> materias = new ArrayList<>();

        try {
            Query query = base.query();
            query.constrain(Materias.class);
            query.descend("nivelEducativo").constrain(nivelEducativo);

            List<Materias> resultados = query.execute();
            for (Materias materia : resultados) {
                materias.add(materia.getNombremateria());
            }
        } finally {
            base.close();
        }
        return materias;
    }

    public int contarMaterias() {
    ObjectContainer base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());

    // Consultamos todas las materias
    ObjectSet<Materias> resultado = base.query(Materias.class);

    int totalMaterias = resultado.size();
    base.close();
    return totalMaterias;
}

}
