
package org.example.stepdefinitions;

import io.cucumber.java.Before;
import net.serenitybdd.core.Serenity;
import org.openqa.selenium.WebDriver;

public class Hooks {

    @Before
    public void configurarNavegador() {

        WebDriver driver = Serenity.getDriver();

        driver.manage().window().maximize();
    }
}
