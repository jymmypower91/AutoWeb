
package org.example.stepdefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import net.serenitybdd.core.Serenity;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Click;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.example.pages.LoginPage;
import org.example.tasks.IniciarSesion;

import org.junit.Assert;

import java.time.Duration;

public class LoginStepDefinitions {

    private Actor usuario;
    private WebDriver driver;

    @Before
    public void configurarNavegador() {

        driver = Serenity.getDriver();

        usuario = Actor.named("Jymmy123");

        usuario.can(BrowseTheWeb.with(driver));

        driver.manage().window().maximize();
    }

    @Given("que el usuario está en la página de inicio de sesión")
    public void usuarioEnPaginaLogin() {

        usuario.attemptsTo(
                Open.url("https://www.automationexercise.com/")
        );

        usuario.attemptsTo(
                Click.on(LoginPage.LINK_LOGIN)
        );
    }

    @When("ingresa el correo {string}")
    public void ingresarCorreo(String correo) {

        usuario.attemptsTo(
                Enter.theValue(correo)
                        .into(LoginPage.INPUT_EMAIL)
        );
    }

    @When("ingresa la contraseña {string}")
    public void ingresarPassword(String password) {

        usuario.attemptsTo(
                Enter.theValue(password)
                        .into(LoginPage.INPUT_PASSWORD)
        );
    }

    @When("presiona el botón de inicio de sesión")
    public void presionarLogin() {

        usuario.attemptsTo(
                Click.on(LoginPage.BUTTON_LOGIN)
        );
    }

    @Then("debe visualizar el mensaje de credenciales incorrectas")
    public void validarMensajeError() {

        WebDriverWait wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(15)
        );

        boolean mensajeVisible = wait.until(d ->
                d.findElement(By.xpath(
                        "//form[@action='/login']//p[contains(text(),'incorrect')]"
                )).isDisplayed()
        );

        Assert.assertTrue(
                "No se mostró el mensaje de credenciales incorrectas",
                mensajeVisible
        );
    }
}
