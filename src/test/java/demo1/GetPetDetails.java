package demo1;
import org.testng.annotations.Test;
import io.restassured.*;
import io.restassured.response.*;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

public class GetPetDetails {
	
	@Test
	public void test02()
	{
		given()
		.when()
		.get("https://petstore.swagger.io/v2/pet/findByStatus?status=pending")
		.then()
		.statusCode(200)
		.body("status", everyItem(equalTo("pending"))); 
		System.out.println("SUCCESS");
	}
}
