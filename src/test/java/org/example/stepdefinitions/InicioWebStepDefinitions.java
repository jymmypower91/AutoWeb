
package org.example.stepdefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import net.serenitybdd.core.Serenity;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Open;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class InicioWebStepDefinitions {

    private Actor usuario;
    private WebDriver driver;

    @Before
    public void configurarNavegador() {

        driver = Serenity.getDriver();

        usuario = Actor.named("Usuario");

        usuario.can(BrowseTheWeb.with(driver));

        driver.manage().window().maximize();
    }

    @Given("que el usuario abre el navegador")
    public void queElUsuarioAbreElNavegador() {

        Assert.assertNotNull(
                "El navegador no se pudo iniciar",
                driver
        );
    }

    @When("ingresa a la tienda virtual")
    public void ingresaALaTiendaVirtual() {

        usuario.attemptsTo(
                Open.url("https://www.automationexercise.com/")
        );
    }

    @Then("debe visualizar la página principal correctamente")
    public void debeVisualizarLaPaginaPrincipalCorrectamente() {

        WebDriverWait wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(20)
        );

        wait.until(d -> d.findElement(By.tagName("body")).isDisplayed());

        Assert.assertTrue(
                "La URL de la tienda no es correcta",
                driver.getCurrentUrl().contains("automationexercise.com")
        );

        Assert.assertTrue(
                "El título de la página no es correcto",
                driver.getTitle().contains("Automation Exercise")
        );
    }
}
