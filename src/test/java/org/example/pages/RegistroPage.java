
package org.example.pages;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class RegistroPage {

    public static final Target INPUT_NAME =
            Target.the("nombre del usuario")
                    .located(By.xpath("//input[@data-qa='signup-name']"));

    public static final Target INPUT_EMAIL =
            Target.the("correo de registro")
                    .located(By.xpath("//input[@data-qa='signup-email']"));

    public static final Target BUTTON_SIGNUP =
            Target.the("botón de registro")
                    .located(By.xpath("//button[@data-qa='signup-button']"));

    public static final Target TITLE_MR =
            Target.the("título Mr")
                    .located(By.id("id_gender1"));

    public static final Target INPUT_PASSWORD =
            Target.the("contraseña")
                    .located(By.id("password"));

    public static final Target INPUT_DAY =
            Target.the("día de nacimiento")
                    .located(By.id("days"));

    public static final Target INPUT_MONTH =
            Target.the("mes de nacimiento")
                    .located(By.id("months"));

    public static final Target INPUT_YEAR =
            Target.the("año de nacimiento")
                    .located(By.id("years"));

    public static final Target CHECK_NEWSLETTER =
            Target.the("suscripción al boletín")
                    .located(By.id("newsletter"));

    public static final Target INPUT_FIRSTNAME =
            Target.the("nombre")
                    .located(By.id("first_name"));

    public static final Target INPUT_LASTNAME =
            Target.the("apellido")
                    .located(By.id("last_name"));

    public static final Target INPUT_ADDRESS =
            Target.the("dirección")
                    .located(By.id("address1"));

    public static final Target INPUT_COUNTRY =
            Target.the("país")
                    .located(By.id("country"));

    public static final Target INPUT_STATE =
            Target.the("estado")
                    .located(By.id("state"));

    public static final Target INPUT_CITY =
            Target.the("ciudad")
                    .located(By.id("city"));

    public static final Target INPUT_ZIPCODE =
            Target.the("código postal")
                    .located(By.id("zipcode"));

    public static final Target INPUT_MOBILE =
            Target.the("teléfono")
                    .located(By.id("mobile_number"));

    public static final Target BUTTON_CREATE_ACCOUNT =
            Target.the("crear cuenta")
                    .located(By.xpath("//button[@data-qa='create-account']"));
}
