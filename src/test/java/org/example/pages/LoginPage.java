
package org.example.pages;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class LoginPage {

    // acceso al formulario
    public static final Target LINK_LOGIN =
            Target.the("enlace de inicio de sesión")
                    .located(By.xpath("//a[contains(text(),'Signup / Login')]"));

    // campo de correo electrónico
    public static final Target INPUT_EMAIL =
            Target.the("campo de correo electrónico")
                    .located(By.xpath("//input[@data-qa='login-email']"));

    // campo de contraseña
    public static final Target INPUT_PASSWORD =
            Target.the("campo de contraseña")
                    .located(By.xpath("//input[@data-qa='login-password']"));

    // botón de inicio de sesión
    public static final Target BUTTON_LOGIN =
            Target.the("botón de inicio de sesión")
                    .located(By.xpath("//button[@data-qa='login-button']"));

    // mensaje de error
    public static final Target MESSAGE_ERROR =
            Target.the("mensaje de credenciales incorrectas")
                    .located(By.xpath(
                            "//form[@action='/login']//p[contains(text(),'incorrect')]"
                    ));

    // mensaje de usuario autenticado
    public static final Target MESSAGE_LOGGED =
            Target.the("mensaje de usuario autenticado")
                    .located(By.xpath("//a[contains(.,'Logged in as')]"));
}
