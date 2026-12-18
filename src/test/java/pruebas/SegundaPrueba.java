package pruebas;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class SegundaPrueba {

    private WebDriver driver;

    @BeforeEach
    public void abrirNavegador() {
        driver = new ChromeDriver();
    }

    @Test
    public void alHacerClicEnElEnlaceSeAbreLaPaginaDeIana() {
        driver.get("https://example.com");

        // Busca el enlace "More information..." y hace clic en él
        driver.findElement(By.linkText("More information...")).click();

        String urlActual = driver.getCurrentUrl();

        assertTrue(urlActual.contains("iana.org"),
                "Se esperaba una URL de iana.org, pero fue: " + urlActual);
    }

    @AfterEach
    public void cerrarNavegador() {
        if (driver != null) {
            driver.quit();
        }
    }
}
