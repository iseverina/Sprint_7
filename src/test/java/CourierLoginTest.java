import static org.hamcrest.CoreMatchers.equalTo;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import static org.hamcrest.Matchers.greaterThan;

public class CourierLoginTest {
    private CourierClient courierClient;
    private Integer courierId;

    @Before
    public void setUp() {
        RestAssuredConfig.setup();
        courierClient = new CourierClient();
    }

    @After
    public void tearDown() {
        if (courierId != null) {
            courierClient.delete(courierId);
        }
    }

    @Test
    public void courierCanLogin() {
        String login = "yulia_login" + System.currentTimeMillis();
        String password = "5050";

        Courier courier = new Courier(login, password, "Yulia_courier");
        courierClient.create(courier).then().statusCode(201);

        CourierCredentials credentials = new CourierCredentials(login, password);

        courierClient.login(credentials)
                .then()
                .statusCode(200)
                .body("id", greaterThan(0))
                .extract()
                .path("id");
    }

    @Test
    public void courierCannotLoginWithoutLogin() {
        CourierCredentials credentials = new CourierCredentials(null, "5050");
        courierClient.login(credentials)
                .then()
                .statusCode(400)
                .body("message", equalTo("Недостаточно данных для входа"));
    }

    @Test
    public void courierCannotLoginWithoutPassword() {
        CourierCredentials credentials = new CourierCredentials("yulia_login", null);
        courierClient.login(credentials)
                .then()
                .statusCode(400)
                .body("message", equalTo("Недостаточно данных для входа"));
    }

    @Test
    public void courierCannotLoginWithWrongPassword() {
        String login = "yulia_wrong" + System.currentTimeMillis();
        String password = "4040";

        Courier courier = new Courier(login, password, "Yulia_courier");
        courierClient.create(courier).then().statusCode(201);

        CourierCredentials credentials = new CourierCredentials(login, "6060");

        courierClient.login(credentials)
                .then()
                .statusCode(404)
                .body("message", equalTo("Учетная запись не найдена"));

        courierId = courierClient.login(new CourierCredentials(login, password))
                .then()
                .statusCode(200)
                .body("id", greaterThan(0))
                .extract()
                .path("id");
    }

    @Test
    public void courierCannotLoginIfUserDoesNotExist() {
        CourierCredentials credentials =
                new CourierCredentials("no_such_user", "5050");

        courierClient.login(credentials)
                .then()
                .statusCode(404)
                .body("message", equalTo("Учетная запись не найдена"));
    }
}
