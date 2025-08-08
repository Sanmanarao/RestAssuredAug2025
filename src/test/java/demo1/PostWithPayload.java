package demo1;
import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import java.io.File;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

public class PostWithPayload {
	
	@Test
	public void PostWithPayloadMethod()
	{
		baseURI = "https://petstore.swagger.io/v2";
		File jsonDataFile = new File("src/test/resources/payloads/ExamplePost.json");
		given()
			.contentType(ContentType.JSON)
			.accept(ContentType.JSON)
			.body(jsonDataFile)
		.when()
			.post("/pet")
		.then()
			.statusCode(200)
			.log().all();
	}

}
