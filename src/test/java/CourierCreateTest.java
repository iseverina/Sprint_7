import data.Courier;
import data.CourierCredentials;
import methods.CourierClient;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import utility.RestAssuredConfig;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.Matchers.greaterThan;

public class CourierCreateTest {

    private CourierClient courierClient;
    private Integer courierId;

    @Before
    public void setUp() {
        RestAssuredConfig.setup();
        courierClient = new CourierClient();
        courierId = null;
    }

    @After
    public void tearDown() {
        if (courierId != null) {
            courierClient.delete(courierId);
        }
    }

    @Test
    public void courierCanBeCreated() {
        String login = "yulia_" + System.currentTimeMillis();
        String password = "1234";

        Courier courier = new Courier(login, password, "Yulia");

        courierClient.create(courier)
                .then()
                .statusCode(201)
                .body("ok", equalTo(true));

        courierId = courierClient.login(new CourierCredentials(login, password))
                .then()
                .statusCode(200)
                .body("id", greaterThan(0))
                .extract()
                .path("id");
    }

    @Test
    public void courierDuplicateLogin() {
        String login = "yulia_dup_" + System.currentTimeMillis();
        String password = "1234";

        Courier courier = new Courier(login, password, "Yulia");

        courierClient.create(courier)
                .then()
                .statusCode(201)
                .body("ok", equalTo(true));

        courierClient.create(courier)
                .then()
                .statusCode(409)
                .body("code", equalTo(409))
                .body("message", equalTo("Этот логин уже используется. Попробуйте другой."));

        courierId = courierClient.login(new CourierCredentials(login, password))
                .then()
                .statusCode(200)
                .extract()
                .path("id");
    }

    @Test
    public void courierCannotBeCreatedWithoutLogin() {
        Courier courier = new Courier(null, "4321", "Maria");

        courierClient.create(courier)
                .then()
                .statusCode(400)
                .body("message", equalTo("Недостаточно данных для создания учетной записи"));
    }

    @Test
    public void courierCannotBeCreatedWithoutPassword() {
        Courier courier = new Courier("chmonya", null, "Koshka");

        courierClient.create(courier)
                .then()
                .statusCode(400)
                .body("message", equalTo("Недостаточно данных для создания учетной записи"));
    }
}
