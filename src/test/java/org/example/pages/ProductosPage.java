
package org.example.pages;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class ProductosPage {

    public static final Target LINK_PRODUCTS =
            Target.the("enlace productos")
                    .located(By.xpath("//a[@href='/products']"));

    public static final Target INPUT_SEARCH =
            Target.the("campo de búsqueda")
                    .located(By.id("search_product"));

    public static final Target BUTTON_SEARCH =
            Target.the("botón buscar")
                    .located(By.id("submit_search"));

    public static final Target TITLE_SEARCHED_PRODUCTS =
            Target.the("título productos encontrados")
                    .located(By.xpath(
                            "//h2[contains(.,'SEARCHED PRODUCTS')]"
                    ));

    public static final Target PRODUCT_LIST =
            Target.the("lista de productos")
                    .located(By.cssSelector(".features_items .product-image-wrapper"));
}
