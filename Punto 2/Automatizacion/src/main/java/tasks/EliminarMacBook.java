package tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;

import static userinterfaces.MyAccountPage.BTN_CARRITO;
import static userinterfaces.MyAccountPage.BTN_REMOVER;

public class EliminarMacBook implements Task {
    public static EliminarMacBook delCarrito() {
        return Tasks.instrumented(EliminarMacBook.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Click.on(BTN_CARRITO),
                Click.on(BTN_REMOVER));
    }
}
