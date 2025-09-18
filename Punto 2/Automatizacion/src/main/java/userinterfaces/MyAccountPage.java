package userinterfaces;

import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.screenplay.targets.Target;

public class MyAccountPage {
    public static final Target BTN_MY_ACCOUNT = Target.the("boton para abrir menu de my account")
            .located(By.xpath("//a[@title='My Account']"));
    public static final Target BTN_LOGIN = Target.the("boton para abrir el inicio de sesion")
            .located(By.xpath("//li[@class='dropdown open']//a[contains(text(), 'Login')]"));
    public static final Target BTN_REGISTRO = Target.the("boton para ingresar al formulario de registro")
            .located(By.xpath("//a[contains(text(), 'Register')]"));
    public static final Target TXT_NOMBRE = Target.the("campo para ingresar el nombre")
            .located(By.id("input-firstname"));
    public static final Target TXT_APELLIDO = Target.the("campo para ingresar el apellido")
            .located(By.id("input-lastname"));
    public static final Target TXT_CORREO = Target.the("campo para ingresar el correo")
            .located(By.id("input-email"));
    public static final Target TXT_TELEFONO = Target.the("campo para ingresar el telefono")
            .located(By.id("input-telephone"));
    public static final Target TXT_CLAVE = Target.the("campo para ingresar el clave")
            .located(By.id("input-password"));
    public static final Target TXT_CONFIRMAR_CLAVE = Target.the("campo para ingresar el confirmar clave")
            .located(By.id("input-confirm"));
    public static final Target BTN_CHECK_TERMINOSYCONDICIONES = Target.the("boton para aceptar los terminos y condiciones")
            .located(By.xpath("//div[@class='buttons']//input[@value='1']"));
    public static final Target BTN_CONTINUAR = Target.the("boton para continuar con el registro")
            .located(By.xpath("//input[@value='Continue']"));
    public static final Target BTN_INICIAR_SESION = Target.the("boton para iniciar sesion")
            .located(By.xpath("//input[@value='Login']"));
    public static final Target LBL_CREACION_EXITOSA = Target.the("lbl que contiene el mensaje de confirmacion del registro")
            .located(By.xpath("//div[@id='content']//p[contains(text(), 'Congratulations! Your new account has been successfully created!')]"));
    public static final Target LBL_INICIO = Target.the("lbl que contiene el my account del inicio al inciar sesion")
            .located(By.xpath("//h2[contains(text(), 'My Account')]"));
    public static final Target LBL_MENSAJE_CREDENCIALES_INVALIDAS = Target.the("lbl que contiene el mensaje de credenciales invalidas")
            .located(By.xpath("//*[contains(text(), 'Warning: No match for E-Mail Address and/or Password.')]"));
    public static final Target LBL_LAPTOPS_NOTEBOOKS = Target.the("lbl del menu de Laptops & Notebooks")
            .located(By.xpath("(//a[contains(text(), 'Laptops & Notebooks')])[1]"));
    public static final Target BTN_LAPTOPS_NOTEBOOKS = Target.the("boton para ingresar al menu de Laptops & Notebooks")
            .located(By.xpath("(//a[contains(text(), 'Laptops & Notebooks')])[2]"));
    public static final Target LBL_MACBOOK_PRO = Target.the("lbl que contiene el nombre del producto de MacBook Pro")
            .located(By.xpath("//a[contains(text(), 'MacBook Pro')]"));
    public static final Target BTN_AGREGAR = Target.the("boton para agregar el producto al carrito")
            .located(By.id("button-cart"));
    public static final Target BTN_CARRITO = Target.the("boton para abrir el carrito")
            .located(By.id("cart"));
    public static final Target LBL_MACBOOK_PRO_CARRITO = Target.the("lbl que contiene el nombre del producto agregado en el carrito")
            .located(By.xpath("//div[@id='cart']//a[contains(text(), 'MacBook Pro')]"));
    public static final Target TXT_BARRA_DE_BUSQUEDA = Target.the("campo para digitar el producto a buscar")
            .located(By.xpath("//div[@id='search']//input[@name='search']"));
    public static final Target BTN_BUSQUEDA = Target.the("boton para realizar la busqueda")
            .located(By.xpath("//div[@id='search']//span//button"));
    public static final Target LBL_SAMSUNG_GALAXY = Target.the("lbl que contiene el nombre del producto agregado en el carrito")
            .located(By.xpath("//a[contains(text(), 'Samsung Galaxy Tab 10.1')]"));
    public static final Target BTN_REMOVER = Target.the("boton para remover el primer producto")
            .located(By.xpath("(//button[@title='Remove'])[1]"));
    public static final Target BTN_CHECKOUT = Target.the("boton para remover el primer producto")
            .located(By.xpath("//div[@id='cart']//*[contains(text(), ' Checkout')]"));
    public static final Target BTN_CONTINUE_PAYMEENT_ADDRESS = Target.the("boton para remover el primer producto")
            .located(By.id("button-payment-address"));
    public static final Target BTN_CONTINUE_SHIPPING_ADDRESS = Target.the("boton para remover el primer producto")
            .located(By.id("button-shipping-address"));
    public static final Target BTN_CONTINUE_SHIPPING_METHOD = Target.the("boton para remover el primer producto")
            .located(By.id("button-shipping-method"));
    public static final Target BTN_CONTINUE_PAYMEENT_METHOD = Target.the("boton para remover el primer producto")
            .located(By.id("button-payment-method"));
    public static final Target BTN_CONFIRM_ORDER = Target.the("boton para remover el primer producto")
            .located(By.id("button-confirm"));
    public static final Target LBL_ORDEN_REALIZADA = Target.the("lbl que contiene el mensaje de credenciales invalidas")
            .located(By.xpath("//p[contains(text(), 'Your order has been successfully processed!')]"));
}
