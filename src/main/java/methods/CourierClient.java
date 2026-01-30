package methods;

import data.Courier;
import data.CourierCredentials;
import io.qameta.allure.Step;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class CourierClient {

    private static final String COURIER_PATH = "/courier";
    private static final String COURIER_LOGIN_PATH = "/courier/login";

    @Step("Создать курьера")
    public Response create(Courier courier) {
        return given()
                .body(courier)
                .when()
                .post(COURIER_PATH);
    }

    @Step("Логин курьера")
    public Response login(CourierCredentials credentials) {
        return given()
                .body(credentials)
                .when()
                .post(COURIER_LOGIN_PATH);
    }

    @Step("Удаление курьера")
    public Response delete(int id) {
        return given()
                .when()
                .delete(COURIER_PATH + "/" + id);
    }

}
