import methods.OrderClient;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import utility.RestAssuredConfig;

import static org.hamcrest.Matchers.greaterThan;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RunWith(Parameterized.class)
public class OrderCreateParamTest {

    private final List<String> color;
    private OrderClient orderClient;
    private Integer track;

    public OrderCreateParamTest(List<String> color) {
        this.color = color;
    }

    @Parameterized.Parameters(name = "color{0}")
    public static Object[][] data() {
        return new Object[][]{
                {List.of("BLACK")},
                {List.of("GREY")},
                {List.of("BLACK", "GREY")},
                {null}
        };
    }


    @Before
    public void setUp() {
        RestAssuredConfig.setup();
        orderClient = new OrderClient();
        track = null;
    }

    @After
    public void tearDown() {
        if (track != null) {
            orderClient.cancelOrder(track);

        }
    }

    @Test
    public void canCreateOrderWithDifColors() {
        Map<String, Object> body = new HashMap<>();
        body.put("firstName", "Maria");
        body.put("lastName", "Popova");
        body.put("address", "Soviet st, no 1");
        body.put("metroStation", 6);
        body.put("phone", "+79990000000");
        body.put("rentTime", 3);
        body.put("deliveryDate", "2026-01-30");

        if (color != null) {
            body.put("color", color);
        }

        track = orderClient.create(body)
                .then()
                .statusCode(201)
                .body("track", greaterThan(0))
                .extract()
                .path("track");
    }
}


