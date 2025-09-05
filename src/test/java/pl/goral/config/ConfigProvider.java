package pl.goral.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Optional;
import java.util.Properties;

/**
 * Dostawca konfiguracji dla testów
 * Ładuje ustawienia z pliku config.properties i pozwala na nadpisanie przez system properties
 */
public class ConfigProvider {

    private static final Properties props = new Properties();

    static {
        try (InputStream input = ConfigProvider.class
                .getClassLoader()
                .getResourceAsStream("config.properties")) {
            if (input == null) {
                throw new RuntimeException("Nie można znaleźć pliku config.properties w resources");
            }
            props.load(input);
        } catch (IOException ex) {
            throw new RuntimeException("Błąd podczas ładowania config.properties", ex);
        }
    }

    /**
     * Pobiera wartość konfiguracji po nazwie
     * Najpierw sprawdza system properties, następnie plik config.properties
     * 
     * @param name nazwa właściwości konfiguracyjnej
     * @return wartość konfiguracji lub null jeśli nie znaleziono
     */
    public static String get(String name) {
        return Optional.ofNullable(System.getProperty(name))
                .orElse(props.getProperty(name));
    }
}

