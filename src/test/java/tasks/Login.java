package tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Open;
import ui.SwagLabsPage;

public class Login implements Task {

    public static Login withValidCredentials() {

        return Tasks.instrumented(Login.class);
    }


    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Open.url("https://www.saucedemo.com"),
                Enter.theValue("standard_user").into(SwagLabsPage.INPUT_USER),
                Enter.theValue("secret_sauce").into(SwagLabsPage.INPUT_PASSWORD),
                Click.on(SwagLabsPage.INPUT_BUTTON_LOGIN)
        );
    }
}


