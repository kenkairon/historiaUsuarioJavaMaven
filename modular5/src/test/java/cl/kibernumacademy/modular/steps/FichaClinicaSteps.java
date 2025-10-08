package cl.kibernumacademy.modular.steps;

import static org.junit.jupiter.api.Assertions.assertTrue;

import cl.kibernumacademy.modular.pages.LoginPage;
import cl.kibernumacademy.modular.pages.FichaClinicaPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import io.cucumber.datatable.DataTable;
import java.util.Map;

public class FichaClinicaSteps {
    FichaClinicaPage fichaClinicaPage;
    LoginPage loginPage;

    // Historia de Usuario numero 2

    @Given("que estoy logueado como médico")
    public void que_estoy_logueado_como_médico(){
        loginPage = new LoginPage();
        loginPage.abrir();
        loginPage.login("doctor","password");
        fichaClinicaPage = new FichaClinicaPage();
    }

    @When("ingreso los siguientes datos de la ficha")
    public void ingreso_los_siguientes_datos_de_la_ficha(DataTable dataTable){
        // Convierte la tabla en un mapa clave-valor
        Map<String, String> datos = dataTable.asMap(String.class, String.class);
        // Recorre cada campo y valor de la tabla
        for (Map.Entry<String, String> entry : datos.entrySet()) {
            // Imprime en consola el campo y valor
            System.out.println("Campo: " + entry.getKey() + "-  Valor: " + entry.getValue());
            switch (entry.getKey()) {
                case "nombre":
                    fichaClinicaPage.ingresarNombre(entry.getValue());
                    break;
                case "diagnostico":
                    fichaClinicaPage.ingresarDiagnostico(entry.getValue()); 
                    break;
                case "edad":
                    fichaClinicaPage.ingresarEdad(entry.getValue()); 
                    break;
                case "tratamiento":
                    fichaClinicaPage.ingresarTratamiento(entry.getValue());
                    break;
            }
        }
        // Envía el formulario
        fichaClinicaPage.guardarFicha();
    }

    @Then("debería visualizar el mensaje {string}")
    public void debería_visualizar_el_mensaje(String mensajeEsperado){
        String mensajeObtenido = fichaClinicaPage.obtenerRecordMessage();
        System.out.println("Mensaje obtenido: " + mensajeObtenido + " - Mensaje Esperado : "+ mensajeEsperado);
        assertTrue(mensajeObtenido.contains(mensajeEsperado));
    } 
    
    // Historia de Usuario numero 3
    
    @When("ingresa el nombre juan y ingreso la edad {string} y ingreso el diagnóstico {string} y ingreso el tratamiento {string}")
    public void ingresa_el_nombre_juan_y_ingreso_la_edad_y_ingreso_el_diagnóstico_y_ingreso_el_tratamiento(String edad, String diagnostico, String tratamiento){
        fichaClinicaPage.ingresarNombre("Juan");
        fichaClinicaPage.ingresarDiagnostico(diagnostico); 
        fichaClinicaPage.ingresarEdad(edad); 
        fichaClinicaPage.ingresarTratamiento(tratamiento);
        fichaClinicaPage.guardarFicha();
    }
    
    
    @Then("el sistema muesta el mensaje {string}")
    public void el_sistema_muestra_el_mensaje(String mensajeEsperado){
        String mensajeObtenido = fichaClinicaPage.obtenerRecordMessage();
        System.out.println("Mensaje obtenido: " + mensajeObtenido + " - Mensaje Esperado : "+ mensajeEsperado);
        assertTrue(mensajeObtenido.contains(mensajeEsperado));
    } 
}