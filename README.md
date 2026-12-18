# Automatización de testing con Java y Selenium

Pruebas automatizadas de navegador con Selenium y JUnit 5.

## Requisitos
- Java 17 o superior
- Maven
- Google Chrome instalado

## Cómo ejecutar las pruebas

**Opción 1 (la más fácil):** haz doble clic en `ejecutar.bat`.

**Opción 2:** en la terminal, dentro de esta carpeta:
```
mvn test
```

**Opción 3:** en VS Code, abre el panel **Testing** (icono de matraz) y pulsa ▶.

Al terminar verás qué pruebas pasaron (verde) y cuáles fallaron (rojo).

## Cambiar el sitio que se prueba

Edita `src/test/resources/config.properties`:

| Valor | Qué es |
|---|---|
| `url.base` | Dirección del sitio a probar |
| `texto.enlace` | Texto exacto del enlace que usa la segunda prueba |

No hace falta tocar el código.

## Estructura del proyecto

| Carpeta o archivo | Qué contiene |
|---|---|
| `src/test/resources/config.properties` | Configuración del sitio y del entorno |
| `src/test/java/config/` | Lectura de la configuración |
| `src/test/java/paginas/` | Page Objects: una clase por página del sitio |
| `src/test/java/pruebas/` | Las pruebas (casos de prueba) |
| `ejecutar.bat` | Ejecuta todas las pruebas con doble clic |
| `.github/workflows/` | Ejecución automática en GitHub |

## Cómo agregar una prueba nueva

1. Si la página no existe en `paginas/`, crea una clase nueva con sus acciones (por ejemplo, `PaginaLogin.java`).
2. Crea una clase en `pruebas/` que use esa página y valide un resultado.
3. Ejecuta las pruebas para confirmar que pasan.

## Ver resultados en GitHub

Ve a la pestaña **Actions** del repositorio. Cada ejecución muestra si pasó, y en **Artifacts** puedes descargar los reportes.
