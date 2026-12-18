package pruebas;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PrimeraPrueba {

    private WebDriver driver;

    @BeforeEach
    public void abrirNavegador() {
        driver = new ChromeDriver();
    }

    @Test
    public void tituloDeLaPaginaEsCorrecto() {
        driver.get("https://example.com");

        String titulo = driver.getTitle();

        assertEquals("Example Domain", titulo);
    }

    @AfterEach
    public void cerrarNavegador() {
        if (driver != null) {
            driver.quit();
        }
    }
}
