package stepdefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.PendingException;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import models.Constantes;
import models.DatosOpenCart;
import net.serenitybdd.screenplay.GivenWhenThen;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import io.cucumber.java.Before;
import questions.*;
import tasks.*;

public class StepDefinitions {

    @Before
    public void setStage() {
        OnStage.setTheStage(new OnlineCast());
    }

    @Dado("que abro la url de la pagina OpenCart")
    public void queAbroLaUrlDeLaPaginaOpenCart() {
        OnStage.theActorCalled(Constantes.Actor).wasAbleTo(Open.url("https://opencart.abstracta.us/"));
    }

    @Cuando("me registro con datos válidos")
    public void meRegistroConDatosVálidos(DataTable table) {
        OnStage.theActorInTheSpotlight().attemptsTo(AbrirFormulario.deRegistro(),
                LlenarFormulario.deRegistro(DatosOpenCart.setData(table).get(0)));
    }

    @Entonces("debo ver un mensaje de confirmación de registro")
    public void deboVerUnMensajeDeConfirmaciónDeRegistro() {
        OnStage.theActorInTheSpotlight().should(GivenWhenThen.seeThat(ValidarMensaje.deConfirmacion()));
    }

    @Y("abro el menu de My account y selecciono Login")
    public void abroElMenuDeMyAccountYSeleccionoLogin() {
        OnStage.theActorInTheSpotlight().attemptsTo(IngresarLogin.paraIniciarSesion());
    }

    @Cuando("ingreso las credenciales")
    public void ingresoLasCredenciales(DataTable table) {
        OnStage.theActorInTheSpotlight().attemptsTo(InciarSesion.enOpenCart(DatosOpenCart.setData(table).get(0)));
    }

    @Entonces("valido que inicio sesion correctamente")
    public void validoQueInicioSesionCorrectamente() {
        OnStage.theActorInTheSpotlight().should(GivenWhenThen.seeThat(ValidarInicioSesion.exitoso()));
    }

    @Cuando("ingreso las credenciales invalidas")
    public void ingresoLasCredencialesInvalidas(DataTable table) {
        OnStage.theActorInTheSpotlight().attemptsTo(InciarSesionFallido.conCredencialesInvalidas(DatosOpenCart.setData(table).get(0)));
    }

    @Entonces("debería ver un mensaje de error indicando credenciales incorrectas")
    public void deberíaVerUnMensajeDeErrorIndicandoCredencialesIncorrectas() {
        OnStage.theActorInTheSpotlight().should(GivenWhenThen.seeThat(ValidarInicioSesionFallido.conCredencialesInvalidas()));
    }

    @Y("ingreso al menu de Laptops y Notebooks")
    public void ingresoAlMenuDeLaptopsYNotebooks() {
        OnStage.theActorInTheSpotlight().attemptsTo(IngresarAlMenu.deLaptopsYNotebooks());
    }

    @Y("selecciono y agrego el producto MacBook Pro")
    public void seleccionoYAgregoElProductoMacBookPro() {
        OnStage.theActorInTheSpotlight().attemptsTo(AgregarMacBookPro.alCarrito());
    }

    @Entonces("valido que el producto se agrego al carrito exitosamente")
    public void validoQueElProductoSeAgregoAlCarritoExitosamente() {
        OnStage.theActorInTheSpotlight().attemptsTo(AbrirCarrito.deCompras());
        OnStage.theActorInTheSpotlight().should(GivenWhenThen.seeThat(ValidarProductoAgregado.exitosamente()));

    }

    @Y("realizo la busqueda del segundo producto")
    public void realizoLaBusquedaDelProductoSamsungGalaxy(DataTable table) {
        OnStage.theActorInTheSpotlight().attemptsTo(RealizarBusqueda.delProducto(DatosOpenCart.setData(table).get(0)));

    }

    @Y("selecciono y agrego al carrito el producto Samsung Galaxy")
    public void seleccionoYAgregoAlCarritoElProductoSamsungGalaxy() {
        OnStage.theActorInTheSpotlight().attemptsTo(AgregarSamsungGalaxy.alCarrito());

    }

    @Y("ingreso al carrito y elimino el producto MacBook Pro")
    public void ingresoAlCarritoYEliminoElProductoMacBookPro() {
        OnStage.theActorInTheSpotlight().attemptsTo(EliminarMacBook.delCarrito());

    }

    @Y("aumento la cantidad de productos de la Samsung Galaxy Tab")
    public void aumentoLaCantidadDeProductosDeLaSamsungGalaxyTab() {
        OnStage.theActorInTheSpotlight().attemptsTo(AumentarCantidad.delProducto());
    }

    @Y("completo el proceso de compra")
    public void completoElProcesoDeCompra() {
        OnStage.theActorInTheSpotlight().attemptsTo(RealizarCheckout.deLaCompra());
    }

    @Entonces("valido que se realizo la compra exitosamente")
    public void validoQueSeRealizoLaCompraExitosamente() {
        OnStage.theActorInTheSpotlight().should(GivenWhenThen.seeThat(ValidarCompraRealizada.exitosamente()));
    }
}
