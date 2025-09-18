package questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import static userinterfaces.MyAccountPage.LBL_MACBOOK_PRO_CARRITO;

public class ValidarProductoAgregado implements Question<Boolean> {
    public static Question<Boolean> exitosamente() {
        return new ValidarProductoAgregado();
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        Boolean resultado;
        if (LBL_MACBOOK_PRO_CARRITO.isVisibleFor(actor)) {
            resultado = true;
        } else {
            resultado = false;
        }
        return resultado;
    }
}
