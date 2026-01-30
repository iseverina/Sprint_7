import static org.hamcrest.CoreMatchers.equalTo;

import data.Courier;
import data.CourierCredentials;
import methods.CourierClient;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import utility.RestAssuredConfig;

import static org.hamcrest.Matchers.greaterThan;

public class CourierLoginTest {
    private CourierClient courierClient;
    private Integer courierId;

    private String login;
    private String password;

    @Before
    public void setUp() {
        RestAssuredConfig.setup();
        courierClient = new CourierClient();

        login = "yulia_login_" + System.currentTimeMillis();
        password = "5050";

        Courier courier = new Courier(login, password, "Yulia_courier");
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

    @After
    public void tearDown() {
        if (courierId != null) {
            courierClient.delete(courierId);
        }
    }

    @Test
    public void courierCanLogin() {
        courierClient.login(new CourierCredentials(login, password))
                .then()
                .statusCode(200)
                .body("id", greaterThan(0));
    }

    @Test
    public void courierCannotLoginWithoutLogin() {
        courierClient.login(new CourierCredentials(null, password))
                .then()
                .statusCode(400)
                .body("message", equalTo("Недостаточно данных для входа"));
    }

    @Test
    public void courierCannotLoginWithoutPassword() {
        courierClient.login(new CourierCredentials(login, null))
                .then()
                .statusCode(400)
                .body("message", equalTo("Недостаточно данных для входа"));
    }

    @Test
    public void courierCannotLoginWithWrongPassword() {
        courierClient.login(new CourierCredentials(login, "wrong_password"))
                .then()
                .statusCode(404)
                .body("message", equalTo("Учетная запись не найдена"));

    }

    @Test
    public void courierCannotLoginIfUserDoesNotExist() {
        courierClient.login(new CourierCredentials("no_such_user", password))
                .then()
                .statusCode(404)
                .body("message", equalTo("Учетная запись не найдена"));
    }
}
