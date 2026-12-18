package config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Lee la configuración del entorno de pruebas desde {@code config.properties}.
 *
 * <p>Prioridad de los valores: primero una variable de entorno con el mismo nombre
 * (por ejemplo {@code URL_BASE}); si no existe, el valor del archivo.</p>
 */
public final class Configuracion {

    private static final Properties PROPIEDADES = cargar();

    private Configuracion() {
        // Clase de utilidad: no se crean objetos
    }

    /** Devuelve la URL del sitio a probar. */
    public static String urlBase() {
        return obtener("url.base");
    }

    /** Devuelve el texto del enlace que usa la segunda prueba. */
    public static String textoEnlace() {
        return obtener("texto.enlace");
    }

    private static String obtener(String clave) {
        String variable = System.getenv(clave.toUpperCase().replace('.', '_'));
        if (variable != null && !variable.isBlank()) {
            return variable;
        }
        return PROPIEDADES.getProperty(clave);
    }

    private static Properties cargar() {
        Properties propiedades = new Properties();
        try (InputStream entrada = Configuracion.class.getClassLoader()
                .getResourceAsStream("config.properties")) {
            if (entrada == null) {
                throw new IllegalStateException("No se encontró config.properties en src/test/resources");
            }
            propiedades.load(entrada);
        } catch (IOException e) {
            throw new IllegalStateException("No se pudo leer config.properties", e);
        }
        return propiedades;
    }
}
