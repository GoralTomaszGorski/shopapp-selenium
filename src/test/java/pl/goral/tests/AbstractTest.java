package pl.goral.tests;

import org.junit.jupiter.api.BeforeEach;
import pl.goral.SeleniumTest;
import pl.goral.pages.LoginPage;

/**
 * Abstrakcyjna klasa bazowa dla testów Selenium
 * Zapewnia wspólną konfigurację i inicjalizację dla wszystkich testów UI
 */
public class AbstractTest extends SeleniumTest {

    /**
     * Strona logowania - punkt startowy dla większości testów
     */
    protected LoginPage LoginPage;

    /**
     * Metoda wykonywana przed każdym testem
     * Nawiguje do strony głównej aplikacji i inicjalizuje stronę logowania
     */
    @BeforeEach
    public void navigate() {
        driver.get("http://localhost:8081/");
        LoginPage = new LoginPage(driver);
    }
}
