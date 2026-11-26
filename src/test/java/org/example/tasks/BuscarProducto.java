
package org.example.tasks;

import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

import org.example.pages.ProductosPage;

public class BuscarProducto {

    public static Task porNombre(String producto) {

        return Task.where("{0} busca el producto " + producto,

                Click.on(ProductosPage.LINK_PRODUCTS),

                Enter.theValue(producto)
                        .into(ProductosPage.INPUT_SEARCH),

                Click.on(ProductosPage.BUTTON_SEARCH)
        );
    }
}
