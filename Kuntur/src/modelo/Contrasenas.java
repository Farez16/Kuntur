package modelo;

import org.springframework.security.crypto.bcrypt.BCrypt;

/**
 * Hash y verificación de contraseñas con BCrypt.
 * Usa solo la clase BCrypt de spring-security-crypto (sin el resto de Spring).
 */
public final class Contrasenas {

    private static final int COSTO = 10;

    private Contrasenas() {
    }

    public static String hashear(String contrasenaPlana) {
        return BCrypt.hashpw(contrasenaPlana, BCrypt.gensalt(COSTO));
    }

    /** true si el valor guardado ya es un hash BCrypt ($2a$, $2b$ o $2y$). */
    public static boolean esHash(String valorGuardado) {
        return valorGuardado != null && valorGuardado.matches("^\\$2[aby]\\$\\d{2}\\$.{53}$");
    }

    /** Devuelve el hash de la contraseña, o el mismo valor si ya es un hash o está vacío. */
    public static String hashSiHaceFalta(String valor) {
        if (valor == null || valor.isEmpty() || esHash(valor)) {
            return valor;
        }
        return hashear(valor);
    }

    /**
     * Compara la contraseña ingresada con la guardada.
     * Acepta contraseñas antiguas en texto plano para poder migrarlas al iniciar sesión.
     */
    public static boolean verificar(String contrasenaPlana, String valorGuardado) {
        if (contrasenaPlana == null || valorGuardado == null) {
            return false;
        }
        if (esHash(valorGuardado)) {
            return BCrypt.checkpw(contrasenaPlana, valorGuardado);
        }
        return valorGuardado.equals(contrasenaPlana);
    }
}
