package tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;

import static userinterfaces.MyAccountPage.BTN_AGREGAR;

public class AumentarCantidad implements Task {
    public static AumentarCantidad delProducto() {
        return Tasks.instrumented(AumentarCantidad.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Click.on(BTN_AGREGAR));
    }
}
