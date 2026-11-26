
package org.example.stepdefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.en.*;

import net.serenitybdd.core.Serenity;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import org.junit.Assert;

import java.time.Duration;

public class RegistroStepDefinitions {

    private WebDriver driver;
    private Actor usuario;
    private String correoGenerado;
    private WebDriverWait wait;

    @Before
    public void configurar() {

        driver = Serenity.getDriver();

        usuario = Actor.named("Usuario");
        usuario.can(BrowseTheWeb.with(driver));

        driver.manage().window().maximize();

        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(20)
        );
    }

    @Given("que el usuario ingresa a la opción de registro")
    public void ingresarRegistro() {

        driver.get("https://www.automationexercise.com/");

        retirarAnuncios();

        hacerClicSeguro(
                By.xpath("//a[contains(text(),'Signup / Login')]")
        );

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//h2[contains(.,'New User Signup!')]")
                )
        );
    }

    @When("completa los datos iniciales de registro")
    public void completarDatosIniciales() {

        correoGenerado = "autoweb"
                + System.currentTimeMillis()
                + "@example.com";

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        ).sendKeys("Usuario AutoWeb");

        driver.findElement(
                By.xpath("//input[@data-qa='signup-email']")
        ).sendKeys(correoGenerado);

        hacerClicSeguro(
                By.xpath("//button[@data-qa='signup-button']")
        );

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("password")
                )
        );
    }

    @When("completa la información de su cuenta")
    public void completarInformacion() {

        hacerClicSeguro(By.id("id_gender1"));

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("password")
                )
        ).sendKeys("AutoWeb123");

        new Select(
                wait.until(
                        ExpectedConditions.elementToBeClickable(
                                By.id("days")
                        )
                )
        ).selectByValue("15");

        new Select(
                wait.until(
                        ExpectedConditions.elementToBeClickable(
                                By.id("months")
                        )
                )
        ).selectByValue("6");

        new Select(
                wait.until(
                        ExpectedConditions.elementToBeClickable(
                                By.id("years")
                        )
                )
        ).selectByValue("1998");

        retirarAnuncios();

        WebElement newsletter = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.id("newsletter")
                )
        );

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});",
                newsletter
        );

        retirarAnuncios();

        if (!newsletter.isSelected()) {
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].click();",
                    newsletter
            );
        }

        escribir(By.id("first_name"), "Jymmy");
        escribir(By.id("last_name"), "Saldaña");
        escribir(By.id("address1"), "Chicama 123");

        new Select(
                wait.until(
                        ExpectedConditions.elementToBeClickable(
                                By.id("country")
                        )
                )
        ).selectByVisibleText("India");

        escribir(By.id("state"), "La Libertad");
        escribir(By.id("city"), "trujillo");
        escribir(By.id("zipcode"), "123456");
        escribir(By.id("mobile_number"), "901814896");

        retirarAnuncios();

        hacerClicSeguro(
                By.xpath("//button[@data-qa='create-account']")
        );
    }

    @Then("la cuenta debe crearse correctamente")
    public void validarCuenta() {

        boolean cuentaCreada = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//h2[@data-qa='account-created']")
                )
        ).isDisplayed();

        Assert.assertTrue(
                "La cuenta no se creó correctamente",
                cuentaCreada
        );

        hacerClicSeguro(
                By.xpath("//a[@data-qa='continue-button']")
        );

        // Esperar a que termine el regreso a la página principal.
        wait.until(
                ExpectedConditions.urlContains(
                        "automationexercise.com"
                )
        );

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.tagName("body")
                )
        );
    }

    @Then("debe aparecer el usuario autenticado")
    public void validarUsuarioAutenticado() {

        // Se comprueba la sesión con dos indicadores de autenticación.
        boolean autenticado = wait.until(driver -> {

            boolean indicadorUsuario = driver.findElements(
                    By.xpath("//a[contains(.,'Logged in as')]")
            ).stream().anyMatch(WebElement::isDisplayed);

            boolean indicadorEliminarCuenta = driver.findElements(
                    By.xpath("//a[contains(.,'Delete Account')]")
            ).stream().anyMatch(WebElement::isDisplayed);

            return indicadorUsuario || indicadorEliminarCuenta;
        });

        Assert.assertTrue(
                "La cuenta fue creada, pero no se encontró una sesión autenticada.",
                autenticado
        );

        Serenity.recordReportData()
                .withTitle("Correo generado para la prueba")
                .andContents(correoGenerado);
    }

    private void escribir(By elemento, String texto) {

        WebElement campo = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        elemento
                )
        );

        campo.clear();
        campo.sendKeys(texto);
    }

    private void hacerClicSeguro(By elemento) {

        retirarAnuncios();

        WebElement boton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        elemento
                )
        );

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});",
                boton
        );

        retirarAnuncios();

        try {

            wait.until(
                    ExpectedConditions.elementToBeClickable(
                            elemento
                    )
            ).click();

        } catch (org.openqa.selenium.ElementClickInterceptedException e) {

            retirarAnuncios();

            WebElement botonActualizado = wait.until(
                    ExpectedConditions.presenceOfElementLocated(
                            elemento
                    )
            );

            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].click();",
                    botonActualizado
            );
        }
    }

    private void retirarAnuncios() {

        ((JavascriptExecutor) driver).executeScript(
                "document.querySelectorAll(" +
                        "'iframe[id^=\"aswift_\"], " +
                        "div[id^=\"aswift_\"][id$=\"_host\"], " +
                        "ins.adsbygoogle'" +
                        ").forEach(elemento => elemento.remove());"
        );
    }
}
