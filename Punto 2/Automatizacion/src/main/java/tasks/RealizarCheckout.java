package tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;

import static userinterfaces.MyAccountPage.*;

public class RealizarCheckout implements Task {

    public static RealizarCheckout deLaCompra() {
        return Tasks.instrumented(RealizarCheckout.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Click.on(BTN_CARRITO),
                Click.on(BTN_CHECKOUT),
                Click.on(BTN_CONTINUE_PAYMEENT_ADDRESS),
                Click.on(BTN_CONTINUE_SHIPPING_ADDRESS),
                Click.on(BTN_CONTINUE_SHIPPING_METHOD),
                Click.on(BTN_CHECK_TERMINOSYCONDICIONES),
                Click.on(BTN_CONTINUE_PAYMEENT_METHOD),
                Click.on(BTN_CONFIRM_ORDER));

    }
}
