package tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Scroll;

import static userinterfaces.MyAccountPage.BTN_AGREGAR;
import static userinterfaces.MyAccountPage.LBL_MACBOOK_PRO;

public class AgregarMacBookPro implements Task {
    public static AgregarMacBookPro alCarrito() {
        return Tasks.instrumented(AgregarMacBookPro.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Scroll.to(LBL_MACBOOK_PRO),
                Click.on(LBL_MACBOOK_PRO),
                Click.on(BTN_AGREGAR));

    }
}
