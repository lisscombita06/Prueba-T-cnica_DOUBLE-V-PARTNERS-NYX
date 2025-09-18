package questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import static userinterfaces.MyAccountPage.LBL_CREACION_EXITOSA;

public class ValidarMensaje implements Question<Boolean> {
    public static ValidarMensaje deConfirmacion() {
        return new ValidarMensaje();
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        Boolean resultado;
        if (LBL_CREACION_EXITOSA.isVisibleFor(actor)) {
            resultado = true;
        } else {
            resultado = false;
        }
        return resultado;
    }
}
