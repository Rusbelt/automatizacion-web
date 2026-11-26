
package org.example.Tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import org.example.Pages.HomePage;
import net.serenitybdd.screenplay.waits.WaitUntil;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class RealizarCompra {

    public static Performable seleccionarCheckout() {
        return Task.where("{0} selecciona Checkout",
                Click.on(HomePage.BTN_CHECKOUT));
    }

    public static Performable ingresarDatos(String nombre, String apellido, String codigo) {
        return Task.where("{0} ingresa los datos de compra",
                Enter.theValue(nombre).into(HomePage.INP_NOMBRE),
                Enter.theValue(apellido).into(HomePage.INP_APELLIDO),
                Enter.theValue(codigo).into(HomePage.INP_CODIGO));
    }


    public static Performable finalizarCompra() {
        return Task.where("{0} finaliza la compra",
                Click.on(HomePage.BTN_CONTINUAR),
                WaitUntil.the(HomePage.BTN_FINALIZAR, isVisible())
                        .forNoMoreThan(15).seconds(),
                Click.on(HomePage.BTN_FINALIZAR));
    }


    public static Performable ingresarDatosSinNombre(String apellido, String codigo) {
        return Task.where("{0} ingresa datos incompletos",
                Enter.theValue(apellido).into(HomePage.INP_APELLIDO),
                Enter.theValue(codigo).into(HomePage.INP_CODIGO));
    }

    public static Performable continuarCompra() {
        return Task.where("{0} selecciona el boton Continue",
                Click.on(HomePage.BTN_CONTINUAR));
    }
}
