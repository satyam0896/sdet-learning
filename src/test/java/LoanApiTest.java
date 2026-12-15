import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class LoanApiTest {


    @Test
    public void testBasic(){

        given().baseUri("example.com").
                when().get("/api/loans/12345").
                then().statusCode(200).
        body("loanId",equalTo("12345")).
                body("status",equalTo("ACTIVE")).
                body("outstandingAmount",equalTo(75000));
    }
}
