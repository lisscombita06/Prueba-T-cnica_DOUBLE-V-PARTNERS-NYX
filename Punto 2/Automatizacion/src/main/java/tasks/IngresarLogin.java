package tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;

import static userinterfaces.MyAccountPage.BTN_LOGIN;
import static userinterfaces.MyAccountPage.BTN_MY_ACCOUNT;

public class IngresarLogin implements Task {
    public static IngresarLogin paraIniciarSesion() {
        return Tasks.instrumented(IngresarLogin.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Click.on(BTN_MY_ACCOUNT),
                Click.on(BTN_LOGIN));
    }
}
