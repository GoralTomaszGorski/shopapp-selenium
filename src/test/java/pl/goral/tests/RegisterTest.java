package pl.goral.tests;

import org.junit.jupiter.api.Test;
import pl.goral.SeleniumTest;
import pl.goral.http.dto.RegisterRequestDto;
import pl.goral.pages.LoginPage;
import pl.goral.pages.RegisterPage;

import static pl.goral.generators.UserGenerator.getRandomUser;

/**
 * Testy funkcjonalności rejestracji użytkowników
 * Sprawdza czy proces tworzenia nowego konta działa poprawnie
 */
public class RegisterTest extends SeleniumTest {

    /**
     * Test pomyślnej rejestracji nowego użytkownika
     * Weryfikuje kompletny przepływ rejestracji i wyświetlenie komunikatu o sukcesie
     */
    @Test
    public void shouldSuccessfullyRegister() {
        // Tworzenie losowych danych użytkownika dla testu
        RegisterRequestDto user = getRandomUser();

        // Przeprowadzenie procesu rejestracji i weryfikacja komunikatu sukcesu
        new RegisterPage(driver)
                .openPage()
                .attemptRegister(user, LoginPage.class)
                .getToast()
                .verifySuccessMessage("Registration successful! You can now log in.");
    }
}
