package pruebas;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import paginas.PaginaInicio;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Primera prueba automatizada con Selenium y JUnit 5.
 *
 * <p>Abre la página configurada en config.properties y verifica que el título
 * sea exactamente "Example Domain".</p>
 *
 * <p>Para ejecutarla: en VS Code, panel Testing, botón ▶; o doble clic en ejecutar.bat.</p>
 */
public class PrimeraPrueba {

    /** Controlador de Selenium que maneja el navegador Chrome. */
    private WebDriver driver;

    /**
     * Se ejecuta antes de cada prueba (anotación {@code @BeforeEach}).
     * Abre una ventana nueva de Chrome para que la prueba empiece limpia.
     */
    @BeforeEach
    public void abrirNavegador() {
        driver = new ChromeDriver();
    }

    /**
     * Prueba: el título de la página es el esperado.
     *
     * <ol>
     *   <li>Abre la página principal con {@link PaginaInicio#abrir()}.</li>
     *   <li>Lee el título de la pestaña.</li>
     *   <li>Compara el título con "Example Domain". Si no coincide, la prueba falla.</li>
     * </ol>
     */
    @Test
    public void tituloDeLaPaginaEsCorrecto() {
        PaginaInicio paginaInicio = new PaginaInicio(driver).abrir();

        assertEquals("Example Domain", paginaInicio.titulo());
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
