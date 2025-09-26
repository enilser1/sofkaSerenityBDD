package interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.targets.Target;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class ClicElementwithElement implements Interaction {

    private Target target;
    private String text;

    public ClicElementwithElement(Target target,String text){
        this.target=target;
        this.text=text;
    }
    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo
                ( Click.on(target.of(text))
                );

    }

    public static ClicElementwithElement into(Target target,String text) {
        return instrumented(ClicElementwithElement.class,target,text);
    }
}
