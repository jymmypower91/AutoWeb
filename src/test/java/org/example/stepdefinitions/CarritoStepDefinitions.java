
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

public class CarritoStepDefinitions {

    private WebDriver driver;
    private Actor cliente;

    @Before
    public void configurar() {

        driver = Serenity.getDriver();

        cliente = Actor.named("Cliente");
        cliente.can(BrowseTheWeb.with(driver));
    }

    @Given("que el usuario tiene un producto en el carrito")
    public void usuarioConProducto() {

        driver.get("https://www.automationexercise.com/");

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(25)
        );

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.tagName("body")
                )
        );

        agregarProducto();
    }

    @When("agrega el primer producto al carrito")
    public void agregarPrimerProducto() {

        agregarProducto();
    }

    private void agregarProducto() {

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(25)
        );

        driver.get("https://www.automationexercise.com/products");

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(
                                ".features_items .product-image-wrapper"
                        )
                )
        );

        hacerClicSeguro(
                By.xpath("(//a[contains(@class,'add-to-cart')])[1]")
        );

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//u[contains(.,'View Cart')]")
                )
        );

        hacerClicSeguro(
                By.xpath("//u[contains(.,'View Cart')]/ancestor::a")
        );

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("cart_info_table")
                )
        );
    }

    @Then("el producto debe aparecer en el carrito")
    public void validarProducto() {

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(20)
        );

        wait.until(
                ExpectedConditions.numberOfElementsToBeMoreThan(
                        By.cssSelector("#cart_info_table tbody tr"),
                        0
                )
        );

        int cantidad = driver.findElements(
                By.cssSelector("#cart_info_table tbody tr")
        ).size();

        Assert.assertTrue(
                "El carrito no contiene productos.",
                cantidad > 0
        );
    }

    @When("elimina el producto seleccionado")
    public void eliminarProducto() {

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(20)
        );

        By filaProducto = By.cssSelector(
                "#cart_info_table tbody tr"
        );

        WebElement fila = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        filaProducto
                )
        );

        WebElement botonEliminar = fila.findElement(
                By.cssSelector(".cart_quantity_delete")
        );

        retirarAnuncios();

        try {
            botonEliminar.click();

        } catch (ElementClickInterceptedException e) {

            retirarAnuncios();

            WebElement botonActualizado = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.cssSelector(".cart_quantity_delete")
                    )
            );

            botonActualizado.click();
        }

        wait.until(
                ExpectedConditions.stalenessOf(fila)
        );
    }

    @Then("el carrito debe quedar vacío")
    public void validarCarritoVacio() {

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(20)
        );

        wait.until(
                ExpectedConditions.or(
                        ExpectedConditions.numberOfElementsToBe(
                                By.cssSelector(
                                        "#cart_info_table tbody tr"
                                ),
                                0
                        ),
                        ExpectedConditions.textToBePresentInElementLocated(
                                By.tagName("body"),
                                "Cart is empty!"
                        )
                )
        );

        int cantidad = driver.findElements(
                By.cssSelector("#cart_info_table tbody tr")
        ).size();

        Assert.assertEquals(
                "El carrito todavía contiene productos.",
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
