package RESTApi;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;

import org.json.JSONObject;
import org.testng.annotations.Test;

public class Request {
	int id;

	@Test
	public void getUserTest() {

		given()
				// .baseUri("https://reqres.in/api")
				.when()
				.get("https://fake-json-api.mock.beeceptor.com/users")
				.then()
				.statusCode(200)
				.log().all();
	}
	
	@Test
	public void postuser() {
		
		
		//USING HASHMAP
		/*
		HashMap<Object, Object> data = new HashMap<>();
		data.put("name", "Katharina 2");
		data.put("company", "Empaxis");
		data.put("username", "Balistreri");
		data.put("email", "Jayda.Hodkiewicz@gmail.com");
		data.put("address", "329 Julien Cape");
		data.put("zip", "67755-2274");
		data.put("state", "Oklahoma");
		data.put("country", "Chile");
		data.put("phone", "909-245-6008 x8161");
		
		String arr[]= {"number","1"};
		data.put("num", arr); // this is to put multiple data
		*/
		
		//USING JSONObject
		/*
		JSONObject data = new JSONObject();
		data.put("name", "Katharina 2");
		data.put("company", "Empaxis");
		data.put("username", "Balistreri");
		data.put("email", "Jayda.Hodkiewicz@gmail.com");
		data.put("address", "329 Julien Cape");
		data.put("zip", "67755-2274");
		data.put("state", "Oklahoma");
		data.put("country", "Chile");
		data.put("phone", "909-245-6008 x8161");
		
		String arr[]= {"number","1"};
		data.put("num", arr);
		*/
		
		
		
		given()
		.contentType("application/json")
		.body(data.toString()) // for JASONObject we have to change it to string
		
		.when()
		.post("https://fake-json-api.mock.beeceptor.com/users")
		.jsonPath().getInt("id");
		//.then()
		//.statusCode(200)
		//.log().all();
		
		
		
	}
	
}
