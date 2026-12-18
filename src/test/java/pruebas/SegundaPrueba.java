package pruebas;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Segunda prueba automatizada: interacción con un enlace.
 *
 * <p>Abre {@code https://example.com}, hace clic en el enlace "Learn more"
 * y verifica que la navegación haya llevado a una página de {@code iana.org}.</p>
 *
 * <p>Nota: el texto del enlace depende del sitio. Si example.com cambia su redacción,
 * hay que actualizar el texto en {@code By.linkText}.</p>
 */
public class SegundaPrueba {

    /** Controlador de Selenium que maneja el navegador Chrome. */
    private WebDriver driver;

    /**
     * Se ejecuta antes de cada prueba (anotación {@code @BeforeEach}).
     * Abre una ventana nueva de Chrome.
     */
    @BeforeEach
    public void abrirNavegador() {
        driver = new ChromeDriver();
    }

    /**
     * Prueba: al hacer clic en el enlace, el navegador llega a iana.org.
     *
     * <ol>
     *   <li>Navega a {@code https://example.com}.</li>
     *   <li>Busca el enlace cuyo texto visible es "Learn more" y hace clic.</li>
     *   <li>Lee la URL actual del navegador.</li>
     *   <li>Verifica que la URL contenga "iana.org". Si no, la prueba falla y muestra la URL real.</li>
     * </ol>
     */
    @Test
    public void alHacerClicEnElEnlaceSeAbreLaPaginaDeIana() {
        driver.get("https://example.com");

        // Busca el enlace por su texto visible y hace clic en él
        driver.findElement(By.linkText("Learn more")).click();

        String urlActual = driver.getCurrentUrl();

        assertTrue(urlActual.contains("iana.org"),
                "Se esperaba una URL de iana.org, pero fue: " + urlActual);
    }

    /**
     * Se ejecuta después de cada prueba (anotación {@code @AfterEach}).
     * Cierra el navegador aunque la prueba haya fallado.
     */
    @AfterEach
    public void cerrarNavegador() {
        if (driver != null) {
            driver.quit();
        }
    }
}
