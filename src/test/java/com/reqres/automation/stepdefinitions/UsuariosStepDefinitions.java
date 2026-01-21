package com.reqres.automation.stepdefinitions;

import com.reqres.automation.interactions.*;
import com.reqres.automation.models.UserRequest;
import com.reqres.automation.questions.ResponseBodyField;
import com.reqres.automation.questions.ResponseStatusCode;
import com.reqres.automation.questions.UsersCount;
import com.reqres.automation.tasks.ListUsers;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;
import net.serenitybdd.rest.SerenityRest;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.*;

public class UsuariosStepDefinitions {

    private Actor actor;
    private UserRequest userRequest;

    @Before
    public void setup() throws InterruptedException {
        Thread.sleep(500); // 500ms de delay
        String baseUrl = System.getProperty("restapi.baseurl", "https://reqres.in/api");
        actor = Actor.named("Usuario QA");
        actor.whoCan(CallAnApi.at(baseUrl));
    }

    // ==================== BACKGROUND ====================

    @Given("que la API de ReqRes esta disponible")
    public void quelaAPIdeReqResEstaDisponible() {
        actor.attemptsTo(
                ConsumeGet.fromEndpoint("/users?page=1")
        );

        actor.should(
                seeThat("El codigo de estado es 200",
                        act -> ResponseStatusCode.is().answeredBy(act),
                        equalTo(200)
                ),
                seeThat("La respuesta contiene datos",
                        act -> ResponseBodyField.called("data").answeredBy(act),
                        notNullValue()
                )
        );
    }

    // ==================== ESCENARIO 1: LISTAR USUARIOS ====================

    @Given("que consulto el endpoint de usuarios en la pagina {int}")
    public void queConsultoElEndpointDeUsuariosEnLaPagina(Integer pageNumber) {
        actor.attemptsTo(
                ConsumeGet.fromEndpoint("/users?page=" + pageNumber)
        );
    }

    @When("obtengo la lista de usuarios")
    public void obtengoLaListaDeUsuarios() {
        actor.attemptsTo(
                ListUsers.fromPage(2)
        );
    }

    // ==================== ESCENARIO 2: REGISTRAR USUARIO ====================

    @Given("que tengo los datos de un nuevo usuario con email {string} y password {string}")
    public void queTengoLosDatosDeUnNuevoUsuario(String email, String password) {
        userRequest = UserRequest.builder()
                .email(email)
                .password(password)
                .build();
    }

    @When("envio la solicitud de registro")
    public void envioLaSolicitudDeRegistro() {
        actor.attemptsTo(
                ConsumePost.toEndpoint("/register").withBody(userRequest)
        );
    }

    // ==================== ESCENARIO 3: REGISTRO FALLIDO ====================

    @Given("que tengo un usuario sin password con email {string}")
    public void queTengoUnUsuarioSinPassword(String email) {
        userRequest = UserRequest.builder()
                .email(email)
                .build();
    }

    @When("envio la solicitud de registro incompleta")
    public void envioLaSolicitudDeRegistroIncompleta() {
        actor.attemptsTo(
                ConsumePost.toEndpoint("/register").withBody(userRequest)
        );
    }

    // ==================== ESCENARIO 4: ACTUALIZAR USUARIO ====================

    @Given("que existe un usuario con id {int}")
    public void queExisteUnUsuarioConId(Integer userId) {
        actor.attemptsTo(
                ConsumeGet.fromEndpoint("/users/" + userId)
        );

        actor.should(
                seeThat("El usuario existe",
                        act -> ResponseStatusCode.is().answeredBy(act),
                        equalTo(200)
                ),
                seeThat("Los datos del usuario existen",
                        act -> ResponseBodyField.called("data").answeredBy(act),
                        notNullValue()
                )
        );
    }

    @When("actualizo el nombre a {string} y el trabajo a {string}")
    public void actualizoElNombreYElTrabajo(String name, String job) {
        userRequest = UserRequest.builder()
                .name(name)
                .job(job)
                .build();

        actor.attemptsTo(
                ConsumePut.toEndpoint("/users/2").withBody(userRequest)
        );
    }

    // ==================== ESCENARIO 5: ELIMINAR USUARIO ====================

    @When("envio la solicitud de eliminacion del usuario")
    public void envioLaSolicitudDeEliminacionDelUsuario() {
        actor.attemptsTo(
                ConsumeDelete.fromEndpoint("/users/2")
        );
    }

    // ==================== THEN STEPS COMUNES ====================

    @Then("el codigo de estado de la respuesta debe ser {int}")
    public void elCodigoDeEstadoDeRespuestaDebeSer(Integer expectedStatusCode) {
        actor.should(
                seeThat("El codigo de estado HTTP",
                        act -> ResponseStatusCode.is().answeredBy(act),
                        equalTo(expectedStatusCode)
                )
        );
    }

    @Then("la respuesta debe contener al menos {int} usuario")
    public void laRespuestaDebeContenerAlMenos(Integer minUsers) {
        actor.should(
                seeThat("La cantidad de usuarios",
                        act -> UsersCount.displayed().answeredBy(act),
                        greaterThanOrEqualTo(minUsers)
                )
        );
    }

    @Then("el campo {string} no debe estar vacio")
    public void elCampoNoDebeEstarVacio(String fieldName) {
        actor.should(
                seeThat("El campo " + fieldName + " no esta vacio",
                        act -> ResponseBodyField.called(fieldName).answeredBy(act),
                        notNullValue()
                )
        );
    }

    @Then("la respuesta debe contener el campo {string}")
    public void laRespuestaDebeContenerElCampo(String fieldName) {
        actor.should(
                seeThat("El campo " + fieldName + " existe",
                        act -> ResponseBodyField.called(fieldName).answeredBy(act),
                        notNullValue()
                )
        );
    }

    @Then("la respuesta debe contener un mensaje de error")
    public void laRespuestaDebeContenerUnMensajeDeError() {
        actor.should(
                seeThat("Existe un mensaje de error",
                        act -> ResponseBodyField.called("error").answeredBy(act),
                        notNullValue()
                )
        );
    }

    @Then("el campo {string} debe contener {string}")
    public void elCampoDebeContener(String fieldName, String expectedValue) {
        actor.should(
                seeThat("El campo " + fieldName + " contiene el valor esperado",
                        act -> {
                            Object fieldValue = ResponseBodyField.called(fieldName).answeredBy(act);
                            return fieldValue != null ? fieldValue.toString() : "";
                        },
                        containsString(expectedValue)
                )
        );
    }

    @Then("la respuesta debe contener el nombre actualizado {string}")
    public void laRespuestaDebeContenerElNombreActualizado(String expectedName) {
        actor.should(
                seeThat("El nombre fue actualizado correctamente",
                        act -> ResponseBodyField.called("name").answeredBy(act),
                        equalTo(expectedName)
                )
        );
    }

    @Then("la respuesta debe contener el trabajo actualizado {string}")
    public void laRespuestaDebeContenerElTrabajoActualizado(String expectedJob) {
        actor.should(
                seeThat("El trabajo fue actualizado correctamente",
                        act -> ResponseBodyField.called("job").answeredBy(act),
                        equalTo(expectedJob)
                )
        );
    }

    @Then("la respuesta debe estar vacia")
    public void laRespuestaDebeEstarVacia() {
        actor.should(
                seeThat("La respuesta esta vacia o es minima",
                        act -> {
                            String responseBody = SerenityRest.lastResponse().getBody().asString();
                            int statusCode = SerenityRest.lastResponse().getStatusCode();

                            if (responseBody == null || responseBody.trim().isEmpty()) {
                                return true;
                            }

                            // Para DELETE exitoso (204), el body puede tener contenido mínimo
                            if (statusCode == 204 && responseBody.length() < 10) {
                                return true;
                            }

                            return responseBody.trim().isEmpty();
                        },
                        is(true)
                )
        );
    }
}