package modelo;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Lee la configuración local (por ejemplo, el código para registrar administradores).
 * Orden de búsqueda: variable de entorno y, si no existe, el archivo
 * config.properties en la carpeta desde donde se ejecuta la aplicación.
 * Ver config.example.properties.
 */
public final class Configuracion {

    private static final String ARCHIVO = "config.properties";
    private static final Properties PROPIEDADES = cargarArchivo();

    private Configuracion() {
    }

    public static String get(String clave, String valorPorDefecto) {
        String valor = System.getenv(clave);
        if (valor == null || valor.isEmpty()) {
            valor = PROPIEDADES.getProperty(clave);
        }
        return (valor == null || valor.isEmpty()) ? valorPorDefecto : valor;
    }

    public static String get(String clave) {
        return get(clave, "");
    }

    /**
     * Carpeta donde se guardan los reportes PDF. Se lee de REPORTES_DIR; por defecto
     * &lt;carpeta del usuario&gt;/Kuntur/Reportes, que se crea si no existe (funciona en cualquier PC).
     */
    public static String carpetaReportes() {
        String porDefecto = System.getProperty("user.home") + java.io.File.separator + "Kuntur"
                + java.io.File.separator + "Reportes";
        java.io.File carpeta = new java.io.File(get("REPORTES_DIR", porDefecto));
        if (!carpeta.exists()) {
            carpeta.mkdirs();
        }
        return carpeta.getAbsolutePath();
    }

    /**
     * Ruta del archivo db4o. Se lee de DB_PATH; por defecto data/kuntur.yap
     * (relativa a la carpeta desde donde se ejecuta la app). Crea la carpeta si falta.
     */
    public static String rutaBaseDatos() {
        java.io.File archivo = new java.io.File(get("DB_PATH", "data/kuntur.yap"));
        java.io.File carpeta = archivo.getAbsoluteFile().getParentFile();
        if (carpeta != null && !carpeta.exists()) {
            carpeta.mkdirs();
        }
        return archivo.getPath();
    }

    private static Properties cargarArchivo() {
        Properties props = new Properties();
        try (InputStream in = new FileInputStream(ARCHIVO)) {
            props.load(in);
        } catch (IOException e) {
            // Sin archivo: se usan solo variables de entorno.
        }
        return props;
    }
}
