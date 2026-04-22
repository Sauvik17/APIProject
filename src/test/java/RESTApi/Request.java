package RESTApi;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

public class Request {

	@Test
    public void getUserTest() {

        given()
            //.baseUri("https://reqres.in/api")
        .when()
            .get("https://fake-json-api.mock.beeceptor.com/users")
        .then()
            .statusCode(200);
    }
}
