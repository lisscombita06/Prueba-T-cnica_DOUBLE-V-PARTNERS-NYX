package questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import static userinterfaces.MyAccountPage.LBL_INICIO;

public class ValidarInicioSesion implements Question<Boolean> {
    public static ValidarInicioSesion exitoso() {
        return new ValidarInicioSesion();
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        Boolean resultado;

        if (LBL_INICIO.isVisibleFor(actor)) {
            resultado = true;
        } else {
            resultado = false;
        }
        return resultado;
    }
}
