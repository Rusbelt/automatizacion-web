
package org.example.Tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import org.example.Pages.HomePage;

public class IniciarSesion {

    public static Performable ingresarCredenciales(String username, String password) {
        return Task.where("{0} ingresa sus credenciales",
                Enter.theValue(username).into(HomePage.INP_USERNAME),
                Enter.theValue(password).into(HomePage.INP_PASSWORD));
    }

    public static Performable seleccionarLogin() {
        return Task.where("{0} selecciona el boton Login",
                Click.on(HomePage.BTN_LOGIN));
    }
}
