
package org.example.Pages;

import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.pages.PageObject;

@DefaultUrl("https://www.saucedemo.com/")
public class HomePage extends PageObject {

    // LOG IN

    public static final Target INP_USERNAME = Target.the("Nombre de usuario")
            .located(By.id("user-name"));

    public static final Target INP_PASSWORD = Target.the("Contraseña")
            .located(By.id("password"));

    public static final Target BTN_LOGIN = Target.the("Boton para iniciar sesion")
            .located(By.id("login-button"));

    public static final Target TXT_PRODUCTOS = Target.the("Titulo de productos")
            .located(By.cssSelector(".title"));

    public static final Target TXT_ERROR = Target.the("Mensaje de error")
            .located(By.cssSelector("[data-test='error']"));

    // CARRITO DE COMPRAS

    public static final Target BTN_AGREGAR = Target.the("Boton agregar producto")
            .located(By.id("add-to-cart-sauce-labs-backpack"));

    public static final Target BTN_CARRITO = Target.the("Carrito de compras")
            .located(By.cssSelector(".shopping_cart_link"));

    public static final Target TXT_PRODUCTO = Target.the("Nombre del producto")
            .located(By.cssSelector(".cart_item .inventory_item_name"));

    // COMPRA DE PRODUCTOS

    public static final Target BTN_CHECKOUT = Target.the("Boton Checkout")
            .located(By.id("checkout"));

    public static final Target INP_NOMBRE = Target.the("Nombre del cliente")
            .located(By.id("first-name"));

    public static final Target INP_APELLIDO = Target.the("Apellido del cliente")
            .located(By.id("last-name"));

    public static final Target INP_CODIGO = Target.the("Codigo postal")
            .located(By.id("postal-code"));

    public static final Target BTN_CONTINUAR = Target.the("Boton continuar")
            .located(By.id("continue"));

    public static final Target BTN_FINALIZAR = Target.the("Boton finalizar")
            .located(By.id("finish"));

    public static final Target TXT_CONFIRMACION = Target.the("Mensaje de confirmacion")
            .located(By.cssSelector(".complete-header"));


// ELIMINAR PRODUCTO

    public static final Target BTN_ELIMINAR = Target.the("Boton eliminar producto")
            .located(By.id("remove-sauce-labs-backpack"));

}
