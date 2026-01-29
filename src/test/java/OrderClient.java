import io.qameta.allure.Step;
import io.restassured.response.Response;

import java.util.Map;

import static io.restassured.RestAssured.given;

public class OrderClient {
    private static final String ORDERS_PATH = "/orders";

    @Step("Создание заказа")
    public Response create(Map<String, Object> orderBody) {
        return given()
                .body(orderBody)
                .when()
                .post(ORDERS_PATH);
    }

    @Step("Получение заказа")
    public Response getOrders() {
        return given()
                .when()
                .get(ORDERS_PATH);
    }
}
