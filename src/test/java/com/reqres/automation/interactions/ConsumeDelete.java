package com.reqres.automation.interactions;

import io.restassured.http.ContentType;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.rest.interactions.Delete;

import static net.serenitybdd.screenplay.Tasks.instrumented;

/**
 * Interacción para consumir endpoints con método DELETE
 * Incluye headers para bypass de Cloudflare
 */
public class ConsumeDelete implements Interaction {

    private final String endpoint;
    private static final
    String TOKEN = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiIxMjM0NTY3ODkwIiwibmFtZSI6IkpvaG4gRG9lIiwiYWRtaW4iOnRydWUsImlhdCI6MTUxNjIzOTAyMn0.KMUFsIDTnFmyG3nMiGM6H9FNFUROf3wh7SmqJp-QV30";

    public ConsumeDelete(String endpoint) {
        this.endpoint = endpoint;
    }

    public static ConsumeDelete fromEndpoint(String endpoint) {
        return instrumented(ConsumeDelete.class, endpoint);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Delete.from(endpoint)
                        .with(request -> request
                                .contentType(ContentType.JSON)
                                .accept(ContentType.JSON)
                                .header("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36")
                                .header("Accept-Language", "en-US,en;q=0.9")
                                .header("Cache-Control", "no-cache")
                                .header("Authorization", TOKEN)
                                .relaxedHTTPSValidation()
                                .log().all()
                        )
        );
    }
}