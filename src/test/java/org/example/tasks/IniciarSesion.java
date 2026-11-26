package org.example.tasks;

import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

import org.example.pages.LoginPage;

public class IniciarSesion {

    public static Task conCredenciales(String correo, String password) {

        return Task.where("{0} inicia sesión con sus credenciales",

                Click.on(LoginPage.LINK_LOGIN),

                Enter.theValue(correo)
                        .into(LoginPage.INPUT_EMAIL),

                Enter.theValue(password)
                        .into(LoginPage.INPUT_PASSWORD),

                Click.on(LoginPage.BUTTON_LOGIN)
        );
    }
}
