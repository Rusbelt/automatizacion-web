
package org.example.Questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import org.example.Pages.HomePage;

public class ResponseCode {

    public static Question<String> productsMessage() {
        return Text.of(HomePage.TXT_PRODUCTOS);
    }

    public static Question<String> errorMessage() {
        return Text.of(HomePage.TXT_ERROR);
    }

    public static Question<String> productName() {
        return Text.of(HomePage.TXT_PRODUCTO);
    }

    public static Question<String> confirmationMessage() {
        return Text.of(HomePage.TXT_CONFIRMACION);
    }

    public static Question<Integer> cantidadProductos() {
        return actor -> HomePage.TXT_PRODUCTO.resolveAllFor(actor).size();
    }
}
