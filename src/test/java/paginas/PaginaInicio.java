package paginas;

import config.Configuracion;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object: representa la página principal del sitio.
 *
 * <p>Las pruebas no usan directamente los selectores ni las URLs. Si cambia un botón
 * o un enlace, solo hay que modificar esta clase, y no cada prueba.</p>
 */
public class PaginaInicio {

    /** Navegador que usa esta página. */
    private final WebDriver driver;

    public PaginaInicio(WebDriver driver) {
        this.driver = driver;
    }

    /** Abre la página principal del sitio configurado en config.properties. */
    public PaginaInicio abrir() {
        driver.get(Configuracion.urlBase());
        return this;
    }

    /** Devuelve el título de la página. */
    public String titulo() {
        return driver.getTitle();
    }

    /** Hace clic en el enlace cuyo texto visible está configurado. */
    public void clicEnEnlace() {
        driver.findElement(By.linkText(Configuracion.textoEnlace())).click();
    }

    /** Devuelve la URL actual del navegador. */
    public String urlActual() {
        return driver.getCurrentUrl();
    }
}
