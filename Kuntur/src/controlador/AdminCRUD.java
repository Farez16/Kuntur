package controlador;

import com.db4o.Db4o;
import com.db4o.ObjectContainer;
import com.db4o.ObjectSet;
import java.util.ArrayList;
import java.util.List;
import modelo.Admin;

public class AdminCRUD {

    // Constructor de la clase PersonaCRUD
    public AdminCRUD() {

    }

    // Método para crear un persona en la base de datos
    public void crearAdmin(Admin admin) {
    admin.setNombre1(admin.getNombre1().toUpperCase());
    admin.setNombre2(admin.getNombre2().toUpperCase());
    admin.setApellido1(admin.getApellido1().toUpperCase());
    admin.setApellido2(admin.getApellido2().toUpperCase());
    admin.setSexo(admin.getSexo().toUpperCase());
    admin.setProvincia(admin.getProvincia().toUpperCase());
    admin.setPassword(modelo.Contrasenas.hashSiHaceFalta(admin.getPassword()));
        ObjectContainer base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());
        base.store(admin);
        base.close();
    }

    // Método para comprobar si un admin existe en la base de datos por su ID
    public int comprobarAdmin(String cedula) {
        ObjectContainer base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());
        Admin admin = new Admin();
        admin.setCedula(cedula);
        // Crear un ejemplo de Persona con solo el ID proporcionado
        ObjectSet<Admin> resultado = base.queryByExample(admin);
        // Verificamos si el resultado está vacío
        if (resultado.isEmpty()) {
            base.close();
            return 0; // Regresamos 0 si no se encontró la persona
        } else {
            base.close();
            return 1; // Regresamos 1 si la persona fue encontrada
        }
    }

    public int actualizarAdmin(Admin adminActualizado) {
        ObjectContainer base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());
        // Buscamos al admin en la base de datos usando el ID (cédula)
        ObjectSet<Admin> resultado = base.queryByExample(adminActualizado);
        // Si no se encuentra el admin, retornamos 0
        if (resultado.isEmpty()) {
            base.close();
            return 0; // Admin no encontrado
        } else {
            // Si lo encontramos, actualizamos sus datos
            Admin adminExistente = resultado.next(); // Tomamos el primer resultado de la consulta
            adminExistente.setNombre1(adminActualizado.getNombre1()); // Actualizamos los datos
            adminExistente.setNombre2(adminActualizado.getNombre2());
            adminExistente.setApellido1(adminActualizado.getApellido1());
            adminExistente.setApellido2(adminActualizado.getApellido2());
            adminExistente.setSexo(adminActualizado.getSexo());
            adminExistente.setCorreo(adminActualizado.getCorreo());
            adminExistente.setEdad(adminActualizado.getEdad());
            adminExistente.setTelefono(adminActualizado.getTelefono());
            adminExistente.setProvincia(adminActualizado.getProvincia());
            adminActualizado.setNombre1(adminActualizado.getNombre1().toUpperCase());
            adminActualizado.setNombre2(adminActualizado.getNombre2().toUpperCase());
            adminActualizado.setApellido1(adminActualizado.getApellido1().toUpperCase());
            adminActualizado.setApellido2(adminActualizado.getApellido2().toUpperCase());
            adminActualizado.setSexo(adminActualizado.getSexo().toUpperCase());
            adminActualizado.setProvincia(adminActualizado.getProvincia().toUpperCase());
            // Guardamos los cambios en la base de datos
            base.store(adminExistente);
            base.close();
            return 1; // Admin actualizado correctamente
        }
    }

    public int eliminarAdmin(String cedula) {
        // Usamos el método comprobarAdmin para verificar si el Admin existe
        int adminExiste = comprobarAdmin(cedula);

        // Si el admin no existe, retornamos 0
        if (adminExiste == 0) {
            return 0; // Admin no encontrado
        } else {
            ObjectContainer base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());
            Admin admin = new Admin();
            admin.setCedula(cedula); // Buscamos al Admin por su cédula
            ObjectSet<Admin> resultado = base.queryByExample(admin);

            // Si lo encontramos, lo eliminamos
            if (!resultado.isEmpty()) {
                Admin adminExistente = resultado.next(); // Obtenemos el admin encontrado
                base.delete(adminExistente); // Eliminarlo de la base de datos
                base.close();
                return 1; // Admin eliminado correctamente
            } else {
                base.close();
                return 0; // Admin no encontrado
            }
        }
    }

    public List<Admin> listarAdmins() {
        List<Admin> admins = new ArrayList<>();
        ObjectContainer base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());

        // Realizamos una consulta para obtener todos los Admins guardados en la base
        ObjectSet<Admin> resultado = base.query(Admin.class);

        // Agregamos todos los resultados a la lista
        while (resultado.hasNext()) {
            admins.add(resultado.next());
        }

        base.close();
        return admins; // Retornamos la lista de admins
    }

    public String obtenerPasswordPorCedula(String cedula) {
        ObjectContainer base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());
        Admin admin = new Admin();
        admin.setCedula(cedula);

        // Realizamos la consulta para encontrar el admin por cédula
        ObjectSet<Admin> resultado = base.queryByExample(admin);

        // Verificamos si se encontró el admin
        if (resultado.isEmpty()) {
            base.close();
            return null; // Regresamos null si no se encuentra el admin
        } else {
            Admin adminEncontrado = resultado.next(); // Obtenemos el primer resultado
            base.close();
            return adminEncontrado.getPassword(); // Devolvemos la contraseña
        }
    }
     public Admin obtenerAdminPorCedula(String cedula) {
        ObjectContainer base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());
        Admin admin = new Admin();
        admin.setCedula(cedula);

        ObjectSet<Admin> resultado = base.queryByExample(admin);

        if (resultado.isEmpty()) {
            base.close();
            return null; // Si no se encuentra el admin, retorna null
        }

        Admin adminEncontrado = resultado.next();
        base.close();
        return adminEncontrado; // Devuelve el objeto Admin encontrado
    }


}
