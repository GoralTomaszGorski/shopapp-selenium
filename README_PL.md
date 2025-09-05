# ShopApp - Pakiet Testów End-to-End

![Java](https://img.shields.io/badge/Java-17-blue)
![Selenium](https://img.shields.io/badge/Selenium-4.30.0-brightgreen)
![Allure](https://img.shields.io/badge/Allure-2.20.1-purple)
![JUnit 5](https://img.shields.io/badge/JUnit_5-5.9.3-red)

To repozytorium zawiera zautomatyzowany **pakiet testów end-to-end** dla aplikacji webowej full-stack **ShopApp**, napisany w **Javie 17** przy użyciu **Selenium WebDriver**, **JUnit 5** oraz **raportów Allure**. Integruje **testowanie API backendu przez OkHttp** i wykonuje **testy w różnych przeglądarkach** za pomocą **Selenium Grid**.

Te testy zapewniają, że kluczowe ścieżki użytkownika działają poprawnie i że frontend oraz backend pozostają spójne.

---

## ✅ Główne Funkcje

- 🔐 **Testy uwierzytelniania**: logowanie, wylogowanie, rejestracja, obsługa błędów  
- 🛒 **Przepływ zakupowy**: dodawanie do koszyka, lista produktów, proces checkout  
- 🔁 **Weryfikacja Frontend-Backend**: użycie OkHttp do walidacji odpowiedzi API względem stanów UI frontenu  
- 🧪 **Symulacja użytkownika End-to-End**: rzeczywiste ścieżki użytkownika od rejestracji do profilu i dostępu do kodu QR  
- 📷 **Automatyczne zrzuty ekranu** przy niepowodzeniu testów  
- 🌐 **Testy wieloprzeglądarkowe**: Chrome, Edge i Firefox za pomocą Selenium Grid w Dockerze  
- 📊 **Raporty Allure**: bogate raportowanie testów z logami krok po kroku  
- 🔀 **Losowa generacja danych testowych** przy użyciu [DataFaker](https://github.com/datafaker-net/datafaker)  
- 🔎 **Szczegółowe logi** za pomocą SLF4J + Logback  

---

## 🚀 Używane Technologie

| Narzędzie / Biblioteka | Przeznaczenie                                |
|-----------------------|----------------------------------------------|
| Selenium WebDriver    | Automatyzacja przeglądarki UI                |
| OkHttp                | Testowanie API backendu i przechwytywanie HTTP |
| JUnit 5               | Framework testowy                            |
| Allure                | Generowanie raportów testowych               |
| DataFaker             | Losowa generacja danych użytkownika          |
| Docker Compose        | Uruchamianie Selenium Grid                   |
| Chrome/ Firefox / Edge| Wykonanie wieloprzeglądarkowe               |
| SLF4J + Logback       | Logowanie z kontekstem testowym              |
| AssertJ               | Fluent assertions                            |
| Lombok                | Redukcja kodu boilerplate w DTO i modelach   |
| Jackson Databind      | Parsowanie JSON dla komunikacji z backendem  |

---

## 🧪 Przykład: Test Spójności Backend-Frontend

Jeden z najciekawszych testów sprawdza, czy logowanie przez UI pasuje do zachowania backendu. Test:

1. **Generuje użytkownika testowego** z losowymi danymi uwierzytelniającymi używając DataFaker.  
2. **Wysyła żądanie logowania przez OkHttp** do `/users/signin` i przechwytuje token.  
3. **Wykonuje logowanie przez frontend (Selenium)**.  
4. **Porównuje elementy UI (np. wyświetlana nazwa użytkownika, role)** z odpowiedzią JSON backendu.  

```java
OkHttpClient client = new OkHttpClient();
RequestBody body = RequestBody.create(jsonPayload, MediaType.parse("application/json"));
Request request = new Request.Builder().url(BASE_URL + "/users/signin").post(body).build();
Response response = client.newCall(request).execute();
String responseBody = response.body().string();
// Następnie parsujemy JSON i porównujemy spójność frontend vs backend
```

Po niepowodzeniu UI, test **automatycznie przechwytuje zrzut ekranu** i dołącza go do raportu Allure.

---

## 📂 Struktura Projektu

```
shopapp-selenium/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── pl/
│   │           └── goral/
│   │               └── App.java
│   └── test/
│       ├── java/
│       │   └── pl/
│       │       └── goral/
│       │           ├── config/          # Konfiguracja testów
│       │           ├── extensions/      # Rozszerzenia JUnit
│       │           ├── http/           # API clients i DTOs
│       │           ├── pages/          # Page Object Model
│       │           └── tests/          # Klasy testowe
│       └── resources/
│           ├── config.properties       # Konfiguracja środowiska
│           └── logback.xml            # Konfiguracja logowania
├── pom.xml                            # Zależności Maven
└── README_PL.md                       # Ta dokumentacja
```

---

## 🧰 Uruchamianie Testów

### Wymagania

- Java 17  
- Maven  
- Docker & Docker Compose  

### 1. Uruchom Selenium Grid

```bash
docker-compose up -d
```

### 2. Uruchom Testy

```bash
mvn clean test
```

### 3. Uruchom Konkretny Test (np. RegisterTest)

```bash
mvn test -Dtest=RegisterTest
```

Możesz również nadpisać właściwości testowe:

```bash
mvn test -Dcredentials.username=admin -Dcredentials.password=admin
```

---

## 📊 Raportowanie Allure

```bash
# Uruchom testy
mvn clean test

# Wygeneruj raport
allure generate target/allure-results -o target/allure-report

# Otwórz raport w przeglądarce
allure open target/allure-report
```

---

## 📸 Zrzuty Ekranu przy Niepowodzeniach

Za każdym razem, gdy test się nie powiedzie, zrzut ekranu aktualnego stanu przeglądarki jest przechwytywany i dołączany do raportu Allure. To pomaga wizualnie debugować problemy UI.

---

## 🔧 Testy Wieloprzeglądarkowe

Testy są wykonywane zarówno w **Chrome** jak i **Firefox** przez **Selenium Grid**. Możesz dostosować ustawienia przeglądarki w `docker-compose.yml` lub w klasach konfiguracyjnych testów.

---

## 👤 Dynamiczni Użytkownicy Testowi

Wszyscy użytkownicy testowi są tworzeni na bieżąco używając [DataFaker](https://github.com/datafaker-net/datafaker):

```java
RegisterRequestDto user = new RegisterRequestDto(
    faker.name().username(),
    faker.internet().password(),
    faker.internet().emailAddress(),
    faker.name().firstName(),
    faker.name().lastName(),
    List.of("ROLE_ADMIN", "ROLE_CLIENT")
);
```

To zapewnia unikalność i pomaga unikać błędów duplikatu użytkowników w testach.

---

## 🧠 Przykładowy Output Logów Testowych

```
INFO  RegisterTest#shouldSuccessfullyRegister
INFO  Używam przeglądarki Chrome
INFO  Używam użytkownika: sudie.treutel / gary.macejkovic@gmail.com
INFO  Przeszedłem do /register
INFO  Wpisałem nazwę użytkownika, email, hasło...
INFO  Zakończono test RegisterTest#shouldSuccessfullyRegister
```

Logi przechwytują również **żądania/odpowiedzi API przez OkHttp**:

```
===== ŻĄDANIE OKHTTP =====
POST http://localhost:4001/users/signin
Body: { "username": "archie.toy", "password": "086n7cpd2" }

===== ODPOWIEDŹ OKHTTP =====
200 OK
Body: { token: "...", username: "archie.toy", roles: [...] }
```

---

## 🤝 Współpraca

Zapraszam do forkowania, otwierania issues lub składania pull requestów. Sugestie ulepszeń są zawsze mile widziane!

---

## 📃 Licencja

Ten projekt jest open source i licencjonowany na licencji [MIT License](LICENSE).