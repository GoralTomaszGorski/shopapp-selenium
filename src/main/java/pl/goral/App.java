package pl.goral;

/**
 * Główna aplikacja ShopApp Selenium Tests
 * Aplikacja testowa do automatyzacji testów e-commerce
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println("Witaj w ShopApp Selenium Tests!");
        System.out.println("Ta aplikacja służy do automatyzacji testów end-to-end sklepu internetowego.");
        System.out.println("Uruchom testy za pomocą: mvn test");
        
        if (args.length > 0 && "--info".equals(args[0])) {
            wyswietlInformacje();
        }
    }
    
    /**
     * Wyświetla informacje o projekcie testowym
     */
    private static void wyswietlInformacje() {
        System.out.println("\n=== INFORMACJE O PROJEKCIE ===");
        System.out.println("Projekt: ShopApp End-to-End Tests");
        System.out.println("Autor: Tomasz Góral");
        System.out.println("Technologie: Java 17, Selenium WebDriver, JUnit 5, Allure");
        System.out.println("Opis: Zautomatyzowane testy aplikacji sklepu internetowego");
        System.out.println("================================");
    }
}
