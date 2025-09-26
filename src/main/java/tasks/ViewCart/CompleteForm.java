package tasks.ViewCart;

import interactions.ClicElementwithoutElement;
import interactions.EntertheValue;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static ui.ViewCart.*;

public class CompleteForm implements Task {


    private String name;
    private String country;
    private String city;
    private String creditCard;
    private String month;
    private String year;

    public CompleteForm( String name, String country, String city, String card, String month, String year) {
        this.name=name;
        this.country=country;
        this.city=city;
        this.creditCard=card;
        this.month=month;
        this.year=year;
    }


    @Override
    public <T extends Actor> void performAs(T actor) {

            actor.attemptsTo
                    (
                            ClicElementwithoutElement.into(BUTTON_PLACEORDER),
                            EntertheValue.into(INPUT_NAME,name),
                            EntertheValue.into(INPUT_COUNTRY,country),
                            EntertheValue.into(INPUT_CITY,city),
                            EntertheValue.into(INPUT_CREDITCARD,creditCard),
                            EntertheValue.into(INPUT_MONTH,month),
                            EntertheValue.into(INPUT_YEAR,year),
                            ClicElementwithoutElement.into(BUTTON_PURCHASE)
                    );
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }


    public static CompleteForm withInputs( String name, String country, String city, String card, String month, String year) {
        return instrumented(CompleteForm.class,  name,  country,  city,  card,  month, year);
    }

}
