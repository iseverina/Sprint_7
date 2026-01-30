import methods.OrderClient;
import org.junit.Before;
import org.junit.Test;
import utility.RestAssuredConfig;

import static org.hamcrest.CoreMatchers.notNullValue;
import static org.hamcrest.Matchers.greaterThan;

public class OrderListTest {
    private OrderClient orderClient;

    @Before
    public void setUp() {
        RestAssuredConfig.setup();
        orderClient = new OrderClient();
    }

    @Test
    public void getOrders() {
        orderClient.getOrders()
                .then()
                .statusCode(200)
                .body("orders", notNullValue())
                .body("orders.size()", greaterThan(0));

    }
}