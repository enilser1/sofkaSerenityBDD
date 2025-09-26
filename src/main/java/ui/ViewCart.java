package ui;


import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.pages.PageObject;


public class ViewCart extends PageObject {




    public static final Target ROWS_PRODUCTS = Target.the("rows of Products").locatedBy("//*[contains(@onclick,'deleteItem')]");

    public static final Target BUTTON_PLACEORDER = Target.the("button Place Order").locatedBy("//*[contains(@data-target,'#orderModal')]");
    public static final Target OPTION_CART = Target.the("option Cart").locatedBy("//*[contains(@id,'cartur')]");

    public static final Target INPUT_NAME = Target.the("input Name").locatedBy("//*[@id='name']");
    public static final Target INPUT_COUNTRY = Target.the("input Country").locatedBy("//*[contains(@id,'country')]");
    public static final Target INPUT_CITY = Target.the("input City").locatedBy("//*[contains(@id,'city')]");
    public static final Target INPUT_CREDITCARD = Target.the("input Credit Card").locatedBy("//*[contains(@id,'card')]");
    public static final Target INPUT_MONTH = Target.the("input Month").locatedBy("//*[contains(@id,'month')]");
    public static final Target INPUT_YEAR = Target.the("input Year").locatedBy("//*[contains(@id,'year')]");

    public static final Target BUTTON_PURCHASE = Target.the("button Purchase").locatedBy("//*[contains(@onclick,'purchaseOrder()')]");

}
