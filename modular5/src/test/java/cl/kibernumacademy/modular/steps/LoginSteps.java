package cl.kibernumacademy.modular.steps;

import static org.junit.jupiter.api.Assertions.assertTrue;

import cl.kibernumacademy.modular.pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

public class LoginSteps {
    LoginPage loginPage;

    // Historia de Usuario numero 1

    @Given("que estoy en la página de login")
    public void que_estoy_en_la_página_de_login(){
        loginPage = new LoginPage();
        loginPage.abrir();
    }

    @When("ingreso el usuario {string} y la contraseña {string}")
    public void ingreso_el_usuario_y_la_contraseña(String usuario, String password){
        loginPage.login(usuario, password);
    }

    @Then("debería acceder a la página de ficha clínica")
    public void debería_acceder_a_la_página_de_ficha_clínica(){
        boolean url = loginPage.estaEnFichaClinica();
        assertTrue(url); 
    } 


    //Login fallido
    // @When("ingreso el usuario {string} y la contraseña {string}")
    // public void ingreso_el_usuario_y_la_contraseña(String usuario, String password){
    //     loginPage.login(usuario, password);
    // }

    @Then("debería ver el mensaje {string}")
    public void debería_ver_el_mensaje(String mensajeEsperado){
        String mensajeError = loginPage.obtenerError();
        assertTrue(mensajeError.contains(mensajeEsperado));
    } 
    
    
}
