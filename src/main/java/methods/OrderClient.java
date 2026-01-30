package methods;
import io.restassured.RestAssured;
import io.qameta.allure.Step;
import java.util.Map;
import io.restassured.response.Response;

public class OrderClient {
    private static final String ORDERS_PATH = "/orders";
    private static final String CANCEL_PATH = "/orders/cancel";

    @Step("Создание заказа")
    public Response create(Map<String, Object> orderBody) {
        return  RestAssured.given()
                .body(orderBody)
                .when()
                .post(ORDERS_PATH);
    }

    @Step("Получение заказа")
    public Response getOrders() {
        return RestAssured.given()
                .when()
                .get(ORDERS_PATH);
    }

    @Step("Отмена заказа")
    public Response cancelOrder(int track) {
        return RestAssured.given()
                .queryParam("track", track)
                .when()
                .put(CANCEL_PATH);
    }
}
