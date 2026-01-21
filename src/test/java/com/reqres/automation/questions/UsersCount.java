package com.reqres.automation.questions;

import io.restassured.path.json.JsonPath;
import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import java.util.List;

/**
 * Question para contar la cantidad de usuarios en la respuesta
 * Específicamente para el campo 'data' que contiene la lista de usuarios
 */
public class UsersCount implements Question<Integer> {

    public static UsersCount displayed() {
        return new UsersCount();
    }

    @Override
    public Integer answeredBy(Actor actor) {
        String responseBody = SerenityRest.lastResponse().getBody().asString();

        if (responseBody == null || responseBody.isEmpty()) {
            return 0;
        }

        JsonPath jsonPath = new JsonPath(responseBody);
        List<Object> users = jsonPath.getList("data");

        return users != null ? users.size() : 0;
    }
}