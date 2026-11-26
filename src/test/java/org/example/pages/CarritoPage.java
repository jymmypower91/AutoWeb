
package org.example.pages;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class CarritoPage {

    public static final Target LINK_CART =
            Target.the("enlace carrito")
                    .located(By.xpath("//a[@href='/view_cart']"));

    public static final Target BUTTON_ADD_PRODUCT =
            Target.the("botón agregar producto")
                    .located(By.xpath(
                            "(//a[contains(@class,'add-to-cart')])[1]"
                    ));

    public static final Target BUTTON_CONTINUE =
            Target.the("continuar comprando")
                    .located(By.xpath(
                            "//button[contains(.,'Continue Shopping')]"
                    ));

    public static final Target BUTTON_VIEW_CART =
            Target.the("ver carrito")
                    .located(By.xpath(
                            "//u[contains(.,'View Cart')]"
                    ));

    public static final Target CART_PRODUCTS =
            Target.the("productos del carrito")
                    .located(By.cssSelector("#cart_info_table tbody tr"));

    public static final Target BUTTON_REMOVE =
            Target.the("eliminar producto")
                    .located(By.cssSelector(".cart_quantity_delete"));
}
