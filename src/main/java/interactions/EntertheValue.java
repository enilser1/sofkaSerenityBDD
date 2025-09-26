package interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.targets.Target;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class EntertheValue implements Interaction {

    private Target target;
    private String text;

    public EntertheValue(Target target, String text){
        this.target=target;
        this.text=text;
    }
    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo
                ( Enter.theValue(text).into(target)
                );

    }

    public static EntertheValue into(Target target, String text) {
        return instrumented(EntertheValue.class,target,text);
    }
}
