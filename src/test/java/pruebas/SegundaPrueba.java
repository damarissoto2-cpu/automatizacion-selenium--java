package pruebas;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import paginas.PaginaInicio;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Segunda prueba automatizada: interacción con un enlace.
 *
 * <p>Abre la página configurada, hace clic en el enlace indicado en config.properties
 * y verifica que la navegación haya llevado a una página de {@code iana.org}.</p>
 *
 * <p>Si el sitio cambia el texto del enlace, actualiza {@code texto.enlace} en config.properties.</p>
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
     *   <li>Abre la página principal con {@link PaginaInicio#abrir()}.</li>
     *   <li>Hace clic en el enlace configurado.</li>
     *   <li>Verifica que la URL contenga "iana.org". Si no, la prueba falla y muestra la URL real.</li>
     * </ol>
     */
    @Test
    public void alHacerClicEnElEnlaceSeAbreLaPaginaDeIana() {
        PaginaInicio paginaInicio = new PaginaInicio(driver).abrir();

        paginaInicio.clicEnEnlace();

        String urlActual = paginaInicio.urlActual();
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
