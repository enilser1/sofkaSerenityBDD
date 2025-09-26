package sofka.stepdefinitions;

import cucumber.api.java.es.*;
import net.serenitybdd.screenplay.actions.Open;
import tasks.ViewCart.CompleteForm;
import tasks.ViewCart.PurchaseProducts;
import tasks.ViewPrincipal.AddProducts;

import ui.VistaPrincipal;
import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;


public class CaseSteps {

    private VistaPrincipal homePage= new VistaPrincipal();

    //////////////////////

    @Dado("^Un cliente ingresa a la pagina de demoblaze$")
    public void unClienteIngresaALaPaginaDeDemoblaze() {
        theActorCalled("Sofka").wasAbleTo(Open.browserOn(homePage));
        //getDriver().manage().window().maximize();
    }


    @Cuando("^agrego al carrito (.*) producto\\(s\\)$")
    public void agregoAlCarritoProductoS(String cantidad) throws Throwable {

        int posicionAleatoria = 0;
        int cantidades=Integer.parseInt(cantidad);
        for (int i = 1; i <= cantidades; i++) {
            posicionAleatoria = (int) (Math.random() * 9)+1;
            theActorInTheSpotlight().wasAbleTo(
                    AddProducts.conCantidad(String.valueOf(posicionAleatoria))

            );
        }
    }


    @Y("^visualizo carrito con (.*) producto\\(s\\) para aceptar compra$")
    public void visualizoCarritoConProductoSParaAceptarCompra(String quantity) {

        theActorInTheSpotlight().wasAbleTo(
                PurchaseProducts.withQuantity( quantity)

        );

    }

    @Y("^relleno el formulario de compra con (.*), (.*), (.*), (.*), (.*) and (.*)$")
    public void rellenoElFormularioDeCompraConAnd(String name, String country, String city, String card, String month, String year) throws Throwable {
        theActorInTheSpotlight().wasAbleTo(
                CompleteForm.withInputs( name,  country,  city,  card,  month,  year)

        );
    }

    @Entonces("^finalizo compra con exito$")
    public void finalizoCompraConExito() {

    }





}
