package tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;

import static userinterfaces.MyAccountPage.BTN_MY_ACCOUNT;
import static userinterfaces.MyAccountPage.BTN_REGISTRO;

public class AbrirFormulario implements Task {
    public static AbrirFormulario deRegistro() {
        return Tasks.instrumented(AbrirFormulario.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Click.on(BTN_MY_ACCOUNT),
                Click.on(BTN_REGISTRO));
    }
}
