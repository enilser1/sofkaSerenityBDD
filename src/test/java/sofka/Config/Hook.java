package sofka.Config;


import cucumber.api.java.After;
import cucumber.api.java.Before;
import io.github.bonigarcia.wdm.WebDriverManager;
import net.serenitybdd.*;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.thucydides.core.annotations.Managed;
import org.openqa.selenium.WebDriver;

import static net.serenitybdd.screenplay.actors.OnStage.setTheStage;

public class Hook {

    @Managed(driver = "chrome")
    WebDriver driver;

    @After
    public void tearDown(){
        if (driver != null){
            driver.quit();
        }
    }

    @Before
    public void setUp() {

            WebDriverManager.chromedriver().clearDriverCache().setup();
            setTheStage(new OnlineCast());

    }
}
