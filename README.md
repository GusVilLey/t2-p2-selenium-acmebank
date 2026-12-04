# T2 Pregunta 2 — Login ACME Bank con Selenium

Pruebas funcionales web con **Selenium 4 + JUnit 5** sobre `login_acmebank.html`.
Curso: Pruebas de Software (5511) — Cibertec VI ciclo.
Alumno: **Vila Leyva, Gustavo**.

## Configuración exigida

- WebDriver para Chrome (`ChromeDriver`, Selenium Manager descarga el binario solo).
- `maximize()`, `deleteAllCookies()`, implicit wait de 10 s.
- Navegación a `login_acmebank.html` (copia local incluida en el repo).
- Cierre con `driver.quit()` en `@AfterEach`.

## Escenarios

| Escenario | Datos | Mensaje |
|---|---|---|
| 1. Login exitoso | `admin` / `12345` | `Bienvenido, admin` |
| 2. Credenciales inválidas | usuario / clave incorrectos | `Credenciales inválidas` |
| 3. Campos vacíos | sin escribir nada | `Todos los campos son obligatorios` |

## Cómo correr

```bash
mvn test
```

Las evidencias se guardan en `evidencias/*.png` vía `TakesScreenshot`.
