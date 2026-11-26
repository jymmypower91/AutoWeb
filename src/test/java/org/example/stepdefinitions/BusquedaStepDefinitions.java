
package org.example.stepdefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import net.serenitybdd.core.Serenity;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BusquedaStepDefinitions {

    private WebDriver driver;
    private Actor cliente;

    @Before
    public void configurar() {
        driver = Serenity.getDriver();
        cliente = Actor.named("Cliente");
        cliente.can(BrowseTheWeb.with(driver));
    }


    @Given("que el usuario está en la página principal")
    public void abrirPagina() {

        driver.get("https://www.automationexercise.com/");

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(25)
        );

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.tagName("body")
                )
        );
    }

    @When("busca el producto {string}")
    public void buscarProducto(String producto) {

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(25)
        );

        driver.get("https://www.automationexercise.com/products");

        WebElement buscador = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("search_product")
                )
        );

        buscador.clear();
        buscador.sendKeys(producto);

        retirarAnuncios();
        hacerClicSeguro(By.id("submit_search"));

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".features_items")
                )
        );
    }

    @Then("debe visualizar los productos encontrados")
    public void validarProductosEncontrados() {

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(25)
        );

        wait.until(
                ExpectedConditions.numberOfElementsToBeMoreThan(
                        By.cssSelector(
                                ".features_items .product-image-wrapper"
                        ),
                        0
                )
        );

        int cantidad = driver.findElements(
                By.cssSelector(
                        ".features_items .product-image-wrapper"
                )
        ).size();

        Assert.assertTrue(
                "No se encontraron productos.",
                cantidad > 0
        );
    }

    @Then("no debe visualizar productos relacionados")
    public void validarSinResultados() {

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(25)
        );

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".features_items")
                )
        );

        int cantidad = driver.findElements(
                By.cssSelector(
                        ".features_items .product-image-wrapper"
                )
        ).size();

        Assert.assertEquals(
                "Se encontraron productos cuando no deberían existir.",
                0,
                cantidad
        );
    }

    private void retirarAnuncios() {

        ((JavascriptExecutor) driver).executeScript(
                "document.querySelectorAll(" +
                        "'ins.adsbygoogle.adsbygoogle-noablate, " +
                        "iframe[id^=\"aswift_\"], " +
                        "div[id^=\"aswift_\"][id$=\"_host\"]'" +
                        ").forEach(elemento => elemento.remove());"
        );
    }

    private void hacerClicSeguro(By elemento) {

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(15)
        );

        retirarAnuncios();

        WebElement boton = wait.until(
                ExpectedConditions.elementToBeClickable(elemento)
        );

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});",
                boton
        );

        retirarAnuncios();

        try {
            wait.until(
                    ExpectedConditions.elementToBeClickable(elemento)
            ).click();

        } catch (ElementClickInterceptedException e) {

            retirarAnuncios();

            wait.until(
                    ExpectedConditions.elementToBeClickable(elemento)
            ).click();
        }
    }
}
