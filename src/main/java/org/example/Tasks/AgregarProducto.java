
package org.example.Tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import org.example.Pages.HomePage;

public class AgregarProducto {

    public static Performable alCarrito() {
        return Task.where("{0} agrega un producto al carrito",
                Click.on(HomePage.BTN_AGREGAR));
    }

    public static Performable abrirCarrito() {
        return Task.where("{0} abre el carrito",
                Click.on(HomePage.BTN_CARRITO));
    }

    public static Performable eliminarProducto() {
        return Task.where("{0} elimina un producto del carrito",
                Click.on(HomePage.BTN_ELIMINAR));
    }
}
