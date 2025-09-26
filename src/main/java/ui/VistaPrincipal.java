package ui;

import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.annotations.DefaultUrl;
import net.thucydides.core.pages.PageObject;

@DefaultUrl("https://www.demoblaze.com/")
public class VistaPrincipal extends PageObject {


    public static final Target LINK_PRODUCT = Target.the("link of product").locatedBy("(//*[contains(@class,'card-img')])[{0}]");
    public static final Target BUTTON_ADDCART = Target.the("button AddCart").locatedBy("//*[contains(@onclick,'addToCart')]");
    public static final Target OPTION_HOME = Target.the("option Home").locatedBy("//*[contains(@class,'nav-link')]");



}
