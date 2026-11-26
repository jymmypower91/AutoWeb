
package org.example.tasks;

import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

import org.example.pages.CarritoPage;

public class AgregarAlCarrito {

    public static Task primerProducto() {

        return Task.where("{0} agrega el primer producto al carrito",

                Click.on(CarritoPage.BUTTON_ADD_PRODUCT),

                Click.on(CarritoPage.BUTTON_CONTINUE),

                Click.on(CarritoPage.LINK_CART)
        );
    }
}
