package tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;

import static userinterfaces.MyAccountPage.BTN_CARRITO;

public class AbrirCarrito implements Task {
    public static AbrirCarrito deCompras() {
        return Tasks.instrumented(AbrirCarrito.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Click.on(BTN_CARRITO));
    }
}
