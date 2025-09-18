package tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Scroll;

import static userinterfaces.MyAccountPage.BTN_AGREGAR;
import static userinterfaces.MyAccountPage.LBL_SAMSUNG_GALAXY;

public class AgregarSamsungGalaxy implements Task {
    public static AgregarSamsungGalaxy alCarrito() {
        return Tasks.instrumented(AgregarSamsungGalaxy.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Scroll.to(LBL_SAMSUNG_GALAXY),
                Click.on(LBL_SAMSUNG_GALAXY),
                Click.on(BTN_AGREGAR));

    }
}
