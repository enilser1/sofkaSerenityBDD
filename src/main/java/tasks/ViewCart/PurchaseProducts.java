package tasks.ViewCart;

import interactions.ClicElementwithoutElement;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static ui.ViewCart.*;

public class PurchaseProducts implements Task {

    private String quantity;


    public PurchaseProducts(String quantity) {
        this.quantity=quantity;
    }


    @Override
    public <T extends Actor> void performAs(T actor) {

            actor.attemptsTo
                    ( ClicElementwithoutElement.into(OPTION_CART)
                    );
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }


    public static PurchaseProducts withQuantity(String quantity) {
        return instrumented(PurchaseProducts.class,quantity);
    }

}
