# Explicación del proyecto de automatización con Selenium y Java

## 1. Qué es este proyecto

Es un proyecto en **Java** que usa **Selenium** para automatizar pruebas en un navegador.

- **Selenium**: abre Chrome y hace acciones como un usuario: entrar a una página, hacer clic, leer un texto o comprobar el título.
- **JUnit**: es el programa que ejecuta esas acciones como pruebas y dice si **pasaron** (verde) o **fallaron** (rojo).
- **Maven**: es el encargado de descargar las librerías (Selenium y JUnit) y de compilar y ejecutar el proyecto.

## 2. Archivos del proyecto

| Archivo | Para qué sirve |
|---|---|
| `pom.xml` | Lista de librerías y versión de Java que usa el proyecto. |
| `src/test/java/pruebas/PrimeraPrueba.java` | Abre `example.com` y verifica que el título sea "Example Domain". |
| `src/test/java/pruebas/SegundaPrueba.java` | Abre `example.com`, hace clic en "More information..." y verifica que llegue a `iana.org`. |
| `README.md` | Explica los requisitos y cómo ejecutar el proyecto. |

## 3. Control de versiones con Git y GitHub

- **Commit**: guarda una versión del proyecto con un mensaje que describe el cambio. Funciona como un "punto de guardado".
- **Push**: envía los commits al repositorio en GitHub.
- **Remoto**: es la dirección del repositorio en GitHub. El proyecto tiene dos:
  - `origin` → `Damaris-SC/automatizacion-selenium--java` (no tenemos permiso para modificarlo).
  - `fork` → `damarissoto2-cpu/automatizacion-selenium--java` (tu cuenta personal, aquí se sube el trabajo).

Commits que se subieron al fork:
1. `Agrega base de proyecto Selenium y primera prueba`
2. `Agrega segunda prueba: clic en enlace`

## 4. Qué pasa cuando ejecutas las pruebas

1. **Compilar**: Java traduce el código a un formato que la computadora puede ejecutar.
2. **Descargar librerías**: Maven descarga Selenium y JUnit la primera vez.
3. **Abrir Chrome**: Selenium controla el navegador.
4. **Ejecutar las pruebas**: cada prueba hace sus acciones y revisa el resultado.
5. **Mostrar el resultado**: el panel **Testing** marca en verde las pruebas que pasan y en rojo las que fallan.

Las advertencias del tipo "Unable to find CDP implementation" son normales: Selenium no encontró una versión exacta de su módulo para tu versión de Chrome, pero las pruebas pueden seguir funcionando.

## 5. Cómo volver a ejecutar las pruebas

- En VS Code: abre el icono de **matraz** (Testing) y pulsa **Run All Tests** (▶).
- En la terminal, dentro de la carpeta del proyecto: `mvn test`.

## 6. Cómo subir cambios nuevos

Desde la terminal de VS Code, dentro de la carpeta del proyecto:

```
git add .
git commit -m "Descripción del cambio"
git push fork main
```

Siempre usa `fork` (tu cuenta personal) para subir cambios.
