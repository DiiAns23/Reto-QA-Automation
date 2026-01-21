package com.reqres.automation.tasks;

import com.reqres.automation.interactions.ConsumeGet;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

import static net.serenitybdd.screenplay.Tasks.instrumented;

/**
 * Task para listar usuarios de una página específica
 * Encapsula la lógica de negocio para obtener usuarios
 */
public class ListUsers implements Task {

    private final int pageNumber;

    public ListUsers(int pageNumber) {
        this.pageNumber = pageNumber;
    }

    public static ListUsers fromPage(int pageNumber) {
        return instrumented(ListUsers.class, pageNumber);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                ConsumeGet.fromEndpoint("/users?page=" + pageNumber)
        );
    }
}