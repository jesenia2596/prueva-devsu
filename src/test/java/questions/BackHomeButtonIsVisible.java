package questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import ui.SwagLabsPage;

public class BackHomeButtonIsVisible implements Question<Boolean> {

    public static BackHomeButtonIsVisible displayed() {
        return new BackHomeButtonIsVisible();
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        return SwagLabsPage.BACK_HOME_BUTTON
                .resolveFor(actor)
                .isVisible();
    }
}
