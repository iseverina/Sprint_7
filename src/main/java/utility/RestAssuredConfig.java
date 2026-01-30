package utility;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;

import static io.restassured.http.ContentType.JSON;

public class RestAssuredConfig {

    public static final String BASE_URI = "https://qa-scooter.praktikum-services.ru";
    public static final String BASE_PATH = "/api/v1";

    public static RequestSpecification baseSpec() {
        return new RequestSpecBuilder()
                .setBaseUri(BASE_URI)
                .setBasePath(BASE_PATH)
                .setContentType(JSON)
                .addFilter(new AllureRestAssured())
                .build();
    }

    public static void setup() {
        RestAssured.requestSpecification = baseSpec();
    }
}