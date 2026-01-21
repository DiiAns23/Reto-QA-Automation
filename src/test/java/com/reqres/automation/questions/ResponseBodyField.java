package com.reqres.automation.questions;

import io.restassured.path.json.JsonPath;
import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

/**
 * Question para obtener el valor de un campo específico del JSON de respuesta
 * Utiliza JsonPath para extraer los valores
 */
public class ResponseBodyField implements Question<Object> {

    private final String fieldPath;

    public ResponseBodyField(String fieldPath) {
        this.fieldPath = fieldPath;
    }

    public static ResponseBodyField called(String fieldPath) {
        return new ResponseBodyField(fieldPath);
    }

    @Override
    public Object answeredBy(Actor actor) {
        String responseBody = SerenityRest.lastResponse().getBody().asString();

        if (responseBody == null || responseBody.isEmpty()) {
            return null;
        }

        JsonPath jsonPath = new JsonPath(responseBody);
        return jsonPath.get(fieldPath);
    }
}