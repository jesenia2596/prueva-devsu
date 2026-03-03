package stepdefinitions;


import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;
import tasks.AddManyProduct;

public class BuyMultipleItemsStepDefinitions {

    @When("agrega entre {int} y {int} productos al carrito")
    public void agrega_entre_y_productos_al_carrito(int min, int max) {

        OnStage.theActorInTheSpotlight().attemptsTo(AddManyProduct.toCart());

    }


}

