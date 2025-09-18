package questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import static userinterfaces.MyAccountPage.LBL_MENSAJE_CREDENCIALES_INVALIDAS;

public class ValidarInicioSesionFallido implements Question<Boolean> {
    public static ValidarInicioSesionFallido conCredencialesInvalidas() {
        return new ValidarInicioSesionFallido();
    }
    @Override
    public Boolean answeredBy(Actor actor) {
        Boolean resultado;
        if (LBL_MENSAJE_CREDENCIALES_INVALIDAS.isVisibleFor(actor)) {
            resultado = true;
        } else {
            resultado = false;
        }
        return resultado;
    }
}
