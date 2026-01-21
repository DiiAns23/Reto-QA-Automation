package com.reqres.automation.questions;

import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

/**
 * Question para validar el código de estado HTTP de la respuesta
 * Implementa el patrón Screenplay
 */
public class ResponseStatusCode implements Question<Integer> {

    public static ResponseStatusCode is() {
        return new ResponseStatusCode();
    }

    @Override
    public Integer answeredBy(Actor actor) {
        return SerenityRest.lastResponse().getStatusCode();
    }
}