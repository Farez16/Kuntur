package controlador;

import com.db4o.Db4o;
import com.db4o.ObjectContainer;
import com.db4o.ObjectSet;
import java.util.ArrayList;
import java.util.List;
import modelo.Estudiante;
import modelo.NivelEducativoEstu;
import modelo.Tutoria;

public class EstudianteCRUD {

    private static final String RUTA_BASE_DATOS = modelo.Configuracion.rutaBaseDatos(); // Ruta relativa

    public EstudianteCRUD() {
    }

    public void crearEstudiante(Estudiante estudiante) {
        ObjectContainer base = Db4o.openFile(RUTA_BASE_DATOS);
        try {
            base.store(estudiante);
            base.commit();  // Confirmar los cambios
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            base.close();
        }
    }

    // Método para obtener un estudiante por su cédula
    public Estudiante obtenerEstudiantePorCedula(String cedula) {
        ObjectContainer base = Db4o.openFile(RUTA_BASE_DATOS);
        try {
            Estudiante plantilla = new Estudiante();
            plantilla.setCedula(cedula);
            ObjectSet<Estudiante> resultado = base.queryByExample(plantilla);

            return resultado.hasNext() ? resultado.next() : null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            base.close();
        }
    }

    // Método para comprobar si un estudiante existe en la base de datos por su cédula
    public int comprobarEstudiante(String cedula) {
        ObjectContainer base = Db4o.openFile(RUTA_BASE_DATOS);
        try {
            Estudiante estudiante = new Estudiante();
            estudiante.setCedula(cedula);
            ObjectSet<Estudiante> resultado = base.queryByExample(estudiante);

            return resultado.isEmpty() ? 0 : 1;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        } finally {
            base.close();
        }
    }

    // Método para actualizar un estudiante
    public int actualizarEstudiante(Estudiante estuActualizado) {
        ObjectContainer base = Db4o.openFile(RUTA_BASE_DATOS);
        try {
            Estudiante plantilla = new Estudiante();
            plantilla.setCedula(estuActualizado.getCedula());
            ObjectSet<Estudiante> resultado = base.queryByExample(plantilla);

            if (!resultado.isEmpty()) {
                Estudiante estuExistente = resultado.next();

                // Actualizar la imagen
                estuExistente.setImagenBytes(estuActualizado.getImagenBytes());

                estuExistente.setNombre1(estuActualizado.getNombre1());
                estuExistente.setNombre2(estuActualizado.getNombre2());
                estuExistente.setApellido1(estuActualizado.getApellido1());
                estuExistente.setApellido2(estuActualizado.getApellido2());
                estuExistente.setTelefono(estuActualizado.getTelefono());

                if (estuActualizado.getPassword() != null && !estuActualizado.getPassword().isEmpty()) {
                    estuExistente.setPassword(estuActualizado.getPassword());
                }

                base.store(estuExistente);
                base.commit();
                return 1;
            }
            return 0;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        } finally {
            base.close();
        }
    }

    // Método para eliminar un estudiante por cédula
    public int eliminarEstudiante(String cedula) {
        ObjectContainer base = Db4o.openFile(RUTA_BASE_DATOS);
        try {
            Estudiante plantilla = new Estudiante();
            plantilla.setCedula(cedula);
            ObjectSet<Estudiante> resultadoEst = base.queryByExample(plantilla);

            if (resultadoEst.isEmpty()) {
                return 0; // No existe
            }
            // Verificar tutorías asociadas
            Tutoria tutoriaPlantilla = new Tutoria();
            tutoriaPlantilla.setCedulaEstudiante(cedula);// Corrected method
            ObjectSet<Tutoria> tutorias = base.queryByExample(tutoriaPlantilla);

            if (!tutorias.isEmpty()) {
                return 2; // Tiene tutorías
            }
            base.delete(resultadoEst.next());
            base.commit();
            return 1; // Eliminado

        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        } finally {
            base.close();
        }
    }

    // Método para listar todos los estudiantes
    public List<Estudiante> listarEstudiantes() {
        List<Estudiante> estudiantes = new ArrayList<>();
        ObjectContainer base = Db4o.openFile(RUTA_BASE_DATOS);
        try {
            ObjectSet<Estudiante> resultado = base.query(Estudiante.class);
            while (resultado.hasNext()) {
                estudiantes.add(resultado.next());
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            base.close();
        }
        return estudiantes; // Retorna la lista de estudiantes
    }

    // Método para obtener la contraseña de un estudiante por su cédula
    public String obtenerPasswordPorCedula(String cedula) {
        ObjectContainer base = Db4o.openFile(RUTA_BASE_DATOS);
        try {
            Estudiante estudiante = new Estudiante();
            estudiante.setCedula(cedula);
            ObjectSet<Estudiante> resultado = base.queryByExample(estudiante);

            if (!resultado.isEmpty()) {
                Estudiante estudianteEncontrado = resultado.next();
                return estudianteEncontrado.getPassword(); // Retorna la contraseña
            }
            return null; // No encontrado
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            base.close();
        }
    }

    // Método para verificar la contraseña en la base de datos (para pruebas)
    public static void verificarContraseñaEnDB(String cedula) {
        EstudianteCRUD crud = new EstudianteCRUD();
        Estudiante e = crud.obtenerEstudiantePorCedula(cedula);
        if (e != null) {
            System.out.println("Contraseña en DB: " + e.getPassword());
        } else {
            System.out.println("Estudiante no encontrado.");
        }
    }

    public int contarEstudiantes() {
        ObjectContainer base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());

        // Consultamos todos los estudiantes
        ObjectSet<Estudiante> resultado = base.query(Estudiante.class);

        int totalEstudiantes = resultado.size();
        base.close();
        return totalEstudiantes;
    }

}
