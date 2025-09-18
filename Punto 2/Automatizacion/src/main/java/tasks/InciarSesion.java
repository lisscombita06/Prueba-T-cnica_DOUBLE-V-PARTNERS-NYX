package tasks;

import models.DatosOpenCart;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

import static userinterfaces.MyAccountPage.*;

public class InciarSesion implements Task {
    DatosOpenCart datosOpenCart;

    public InciarSesion(DatosOpenCart datosOpenCart) {
        this.datosOpenCart = datosOpenCart;
    }

    public static InciarSesion enOpenCart(DatosOpenCart datosOpenCart) {
        return Tasks.instrumented(InciarSesion.class, datosOpenCart);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Enter.theValue(datosOpenCart.getCorreo()).into(TXT_CORREO),
                Enter.theValue(datosOpenCart.getClave()).into(TXT_CLAVE),
                Click.on(BTN_INICIAR_SESION));

    }
}
