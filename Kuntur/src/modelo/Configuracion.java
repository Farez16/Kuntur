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
