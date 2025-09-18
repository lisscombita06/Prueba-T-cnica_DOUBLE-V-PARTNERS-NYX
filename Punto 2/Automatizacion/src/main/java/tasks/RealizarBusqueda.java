package tasks;

import models.DatosOpenCart;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Scroll;

import static userinterfaces.MyAccountPage.BTN_BUSQUEDA;
import static userinterfaces.MyAccountPage.TXT_BARRA_DE_BUSQUEDA;

public class RealizarBusqueda implements Task {
    DatosOpenCart datosOpenCart;

    public RealizarBusqueda(DatosOpenCart datosOpenCart) {
        this.datosOpenCart = datosOpenCart;
    }

    public static RealizarBusqueda delProducto(DatosOpenCart datosOpenCart) {
        return Tasks.instrumented(RealizarBusqueda.class, datosOpenCart);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Click.on(TXT_BARRA_DE_BUSQUEDA),
                Enter.theValue(datosOpenCart.getProducto()).into(TXT_BARRA_DE_BUSQUEDA),
                Click.on(BTN_BUSQUEDA));

    }
}
