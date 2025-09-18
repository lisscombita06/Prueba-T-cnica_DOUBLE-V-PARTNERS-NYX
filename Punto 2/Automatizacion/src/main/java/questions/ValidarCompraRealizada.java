package questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import static userinterfaces.MyAccountPage.LBL_ORDEN_REALIZADA;

public class ValidarCompraRealizada implements Question<Boolean> {
    public static Question<Boolean> exitosamente() {
        return new ValidarCompraRealizada();
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        Boolean resultado;
        if (LBL_ORDEN_REALIZADA.isVisibleFor(actor)) {
            resultado = true;
        } else {
            resultado = false;
        }
        return resultado;
    }
}
