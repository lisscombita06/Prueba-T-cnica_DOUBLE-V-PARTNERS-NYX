package tasks;

import models.DatosOpenCart;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Scroll;

import static userinterfaces.MyAccountPage.*;

public class LlenarFormulario implements Task {
    DatosOpenCart datosOpenCart;

    public LlenarFormulario(DatosOpenCart datosRegistro) {
        this.datosOpenCart = datosRegistro;
    }

    public static LlenarFormulario deRegistro(DatosOpenCart datosRegistro) {
        return Tasks.instrumented(LlenarFormulario.class, datosRegistro);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Enter.theValue(datosOpenCart.getNombre()).into(TXT_NOMBRE),
                Enter.theValue(datosOpenCart.getApellido()).into(TXT_APELLIDO),
                Enter.theValue(datosOpenCart.getCorreo()).into(TXT_CORREO),
                Enter.theValue(datosOpenCart.getTelefono()).into(TXT_TELEFONO),
                Scroll.to(BTN_CONTINUAR),
                Enter.theValue(datosOpenCart.getClave()).into(TXT_CLAVE),
                Enter.theValue(datosOpenCart.getConfirmarClave()).into(TXT_CONFIRMAR_CLAVE),
                Click.on(BTN_CHECK_TERMINOSYCONDICIONES),
                Click.on(BTN_CONTINUAR));

    }
}
