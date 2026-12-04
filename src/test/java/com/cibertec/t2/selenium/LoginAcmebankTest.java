package com.cibertec.t2.selenium;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * BLOQUE A - Configuración del WebDriver.
 */
class LoginAcmebankTest {

    private static final String RUTA_HTML = Path.of("login_acmebank.html")
            .toAbsolutePath().toUri().toString();
    private static final Path EVIDENCIAS = Path.of("evidencias");

    private WebDriver driver;

    @BeforeEach
    void configurar() throws Exception {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--no-first-run", "--no-default-browser-check",
                "--disable-dev-shm-usage", "--no-sandbox",
                "--remote-allow-origins=*");
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(RUTA_HTML);
        Files.createDirectories(EVIDENCIAS);
    }

    @Test
    @DisplayName("Configuracion: abre la pagina del login")
    void abrePaginaLogin() {
        assertTrue(driver.getTitle().contains("ACME Bank"));
    }

    @Test
    @DisplayName("Escenario 1: login exitoso con admin / 12345")
    void loginExitoso() throws Exception {
        driver.findElement(By.id("username")).sendKeys("admin");
        driver.findElement(By.id("password")).sendKeys("12345");
        driver.findElement(By.id("loginBtn")).click();

        assertEquals("Bienvenido, admin",
                driver.findElement(By.id("mensaje")).getText());
        capturar("01-login-exitoso");
    }

    @Test
    @DisplayName("Escenario 2: credenciales invalidas")
    void credencialesInvalidas() throws Exception {
        driver.findElement(By.id("username")).sendKeys("usuario");
        driver.findElement(By.id("password")).sendKeys("clave");
        driver.findElement(By.id("loginBtn")).click();

        assertEquals("Credenciales inválidas",
                driver.findElement(By.id("mensaje")).getText());
        capturar("02-credenciales-invalidas");
    }

    @Test
    @DisplayName("Escenario 3: campos vacios")
    void camposVacios() throws Exception {
        driver.findElement(By.id("loginBtn")).click();

        assertEquals("Todos los campos son obligatorios",
                driver.findElement(By.id("mensaje")).getText());
        capturar("03-campos-vacios");
    }

    @AfterEach
    void cerrar() {
        if (driver != null) {
            driver.quit();
        }
    }

    private void capturar(String nombre) throws Exception {
        File origen = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        Files.copy(origen.toPath(), EVIDENCIAS.resolve(nombre + ".png"),
                StandardCopyOption.REPLACE_EXISTING);
    }
}
