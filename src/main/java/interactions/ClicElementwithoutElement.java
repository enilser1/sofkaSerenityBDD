package interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.targets.Target;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static ui.VistaPrincipal.BUTTON_ADDCART;
import static ui.VistaPrincipal.LINK_PRODUCT;

public class ClicElementwithoutElement implements Interaction {

    private Target target;

    public ClicElementwithoutElement(Target target){
        this.target=target;
    }
    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo
                ( Click.on(target)
                );

    }

    public static ClicElementwithoutElement into(Target target) {
        return instrumented(ClicElementwithoutElement.class,target);
    }
}
