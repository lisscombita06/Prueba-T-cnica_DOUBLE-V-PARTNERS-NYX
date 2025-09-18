package tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.MoveMouse;

import static userinterfaces.MyAccountPage.BTN_LAPTOPS_NOTEBOOKS;
import static userinterfaces.MyAccountPage.LBL_LAPTOPS_NOTEBOOKS;

public class IngresarAlMenu implements Task {
    public static IngresarAlMenu deLaptopsYNotebooks() {
        return Tasks.instrumented(IngresarAlMenu.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(MoveMouse.to(LBL_LAPTOPS_NOTEBOOKS),
                Click.on(BTN_LAPTOPS_NOTEBOOKS));

    }
}
