package datos;

import com.db4o.Db4o;
import com.db4o.ObjectContainer;
import com.db4o.ObjectSet;
import com.db4o.query.Query;
import modelo.Configuracion;
import modelo.Contrasenas;
import modelo.Persona;

/**
 * Migración de contraseñas en texto plano a BCrypt.
 *
 * - main: convierte de una vez todas las contraseñas de la base (DB_PATH).
 *   Uso (desde Kuntur/): java -cp "build/classes;../Librerias/*" datos.MigrarContrasenas
 * - migrarUsuario: lo usa el login para convertir la contraseña de un usuario
 *   que inicia sesión con una contraseña antigua.
 */
public class MigrarContrasenas {

    public static void main(String[] args) {
        int migradas = 0;
        int sinCambios = 0;
        ObjectContainer base = Db4o.openFile(Configuracion.rutaBaseDatos());
        try {
            Query query = base.query();
            query.constrain(Persona.class); // administradores, tutores y estudiantes
            ObjectSet<Persona> personas = query.execute();
            for (Persona p : personas) {
                String guardada = p.getPassword();
                if (guardada == null || guardada.isEmpty() || Contrasenas.esHash(guardada)) {
                    sinCambios++;
                    continue;
                }
                p.setPassword(Contrasenas.hashear(guardada));
                base.store(p);
                migradas++;
            }
            base.commit();
        } finally {
            base.close();
        }
        System.out.println("Contraseñas migradas a BCrypt: " + migradas + " | sin cambios: " + sinCambios);
    }

    /** Guarda el hash de la contraseña de un usuario si todavía estaba en texto plano. */
    public static void migrarUsuario(Class<? extends Persona> tipo, String cedula, String contrasenaPlana) {
        ObjectContainer base = Db4o.openFile(Configuracion.rutaBaseDatos());
        try {
            Query query = base.query();
            query.constrain(tipo);
            query.descend("cedula").constrain(cedula);
            ObjectSet<Persona> resultado = query.execute();
            if (!resultado.isEmpty()) {
                Persona p = resultado.next();
                if (!Contrasenas.esHash(p.getPassword())) {
                    p.setPassword(Contrasenas.hashear(contrasenaPlana));
                    base.store(p);
                    base.commit();
                }
            }
        } finally {
            base.close();
        }
    }
}
