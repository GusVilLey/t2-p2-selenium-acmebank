package com.cibertec.t2.selenium;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;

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
        driver = new ChromeDriver();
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
}
