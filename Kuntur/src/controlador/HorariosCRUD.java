/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import com.db4o.Db4o;
import com.db4o.ObjectContainer;
import com.db4o.ObjectSet;
import modelo.Horarios;
import java.util.Date;

public class HorariosCRUD {

    // Constructor vacío
    public HorariosCRUD() {
    }

    // Método para crear un horario en la base de datos
    public void crearHorario(String horaInicio, String horaFin, Date fecha) {
        ObjectContainer base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());
        try {
            Horarios horario = new Horarios(horaInicio, horaFin, fecha);
            base.store(horario);
            base.commit();  // Confirmar cambios
        } finally {
            base.close();
        }
    }

    // Método para obtener un horario por fecha
    public Horarios obtenerHorarioPorFecha(Date fecha) {
        ObjectContainer base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());
        Horarios ejemplo = new Horarios("", "", fecha);  // Buscar por fecha

        ObjectSet<Horarios> resultado = base.queryByExample(ejemplo);

        if (resultado.isEmpty()) {
            base.close();
            return null; // No encontrado
        } else {
            Horarios encontrado = resultado.next();
            base.close();
            return encontrado; // Retorna el horario encontrado
        }
    }

    // Método para actualizar un horario
    public int actualizarHorario(Horarios horarioActualizado) {
        ObjectContainer base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());
        ObjectSet<Horarios> resultado = base.queryByExample(new Horarios("", "", horarioActualizado.getFecha()));

        if (resultado.isEmpty()) {
            base.close();
            return 0; // Horario no encontrado
        } else {
            Horarios horarioExistente = resultado.next();
            horarioExistente.setHoraInicio(horarioActualizado.getHoraInicio());
            horarioExistente.setHoraFin(horarioActualizado.getHoraFin());
            horarioExistente.setFecha(horarioActualizado.getFecha());

            base.store(horarioExistente);
            base.commit();
            base.close();
            return 1; // Horario actualizado correctamente
        }
    }

    // Método para eliminar un horario por fecha
    public int eliminarHorario(Date fecha) {
        ObjectContainer base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());
        Horarios ejemplo = new Horarios("", "", fecha);  // Buscar por fecha

        ObjectSet<Horarios> resultado = base.queryByExample(ejemplo);

        if (!resultado.isEmpty()) {
            Horarios horarioExistente = resultado.next();
            base.delete(horarioExistente);
            base.commit();
            base.close();
            return 1; // Horario eliminado correctamente
        } else {
            base.close();
            return 0; // Horario no encontrado
        }
    }

    // Método para listar todos los horarios
    public ObjectSet<Horarios> listarHorarios() {
        ObjectContainer base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());
        ObjectSet<Horarios> resultado = base.query(Horarios.class);
        base.close();
        return resultado;
    }

    public ObjectContainer obtenerBase() {
        return Db4o.openFile(modelo.Configuracion.rutaBaseDatos());
    }
}
