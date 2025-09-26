package questions.VistaCart;

import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import static ui.ViewCart.ROWS_PRODUCTS;


public class ValidateProducts implements Question<Boolean> {
    private String quantity;


    public ValidateProducts(String quantity) {
        this.quantity=quantity;
    }

    public static ValidateProducts assertion(String quantity) {
        return new ValidateProducts(quantity);
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        int i=0;
        WebElementFacade item=ROWS_PRODUCTS.resolveFor(actor);

        return quantity.equals(String.valueOf(i));

    }

}
