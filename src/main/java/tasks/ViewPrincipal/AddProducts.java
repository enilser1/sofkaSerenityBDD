package tasks.ViewPrincipal;

import interactions.ClicElementwithElement;
import interactions.ClicElementwithoutElement;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.questions.WebElementQuestion.the;
import static ui.VistaPrincipal.*;

public class AddProducts implements Task {

    private String product;

    public AddProducts(String product){
        this.product=product;
    }


    @Override
    public <T extends Actor> void performAs(T actor) {


        actor.attemptsTo
                ( ClicElementwithElement.into(LINK_PRODUCT,product),
                        ClicElementwithoutElement.into(BUTTON_ADDCART)
                );
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        /*WebDriver driver = Serenity.getWebdriverManager().getCurrentDriver();
        Alert getAlert=driver.switchTo().alert();
        getAlert.accept();*/

        actor.attemptsTo
                (
                        ClicElementwithElement.into(OPTION_HOME,product)
                );


        /*WebDriver driver = Serenity.getWebdriverManager().getCurrentDriver();
        Actions action = new Actions(driver);
        action.sendKeys(Keys.ESCAPE).perform();*/


        /*JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].value = arguments[0].value + arguments[1];", Keys.ENTER);
*/
    }


    public static AddProducts conCantidad(String product) {
        return instrumented(AddProducts.class,product);
    }

}
