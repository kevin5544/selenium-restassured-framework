package kevin.example.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class ConfigReader {

    private static final Properties props = new Properties();

    static {
        try (InputStream input = ConfigReader.class.getClassLoader()
                .getResourceAsStream("config.properties")) {
            if (input == null) {
                throw new RuntimeException("No se encontró config.properties en src/test/resources");
            }
            props.load(input);
        } catch (IOException e) {
            throw new RuntimeException("No se pudo leer config.properties", e);
        }
    }

    private ConfigReader() {
    }

    public static String get(String key) {
        String valor = System.getProperty(key, props.getProperty(key));
        if (valor == null) {
            throw new RuntimeException("Falta la propiedad '" + key + "' en config.properties");
        }
        return valor.trim();
    }

    public static int getInt(String key) {
        return Integer.parseInt(get(key));
    }

    public static boolean getBoolean(String key) {
        return Boolean.parseBoolean(get(key));
    }
}