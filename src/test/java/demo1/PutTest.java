package demo1;
import java.io.File;
import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;


public class PutTest {
	
	@Test
	public void PutTestMethod()
	{
		baseURI = "https://petstore.swagger.io/v2";
		File jsonDataFile = new File("src/test/resources/payloads/ExamplePut.json");
		given()
			.contentType(ContentType.JSON)
			.accept(ContentType.JSON)
			.header("ContentType", "application/json")
			.body(jsonDataFile)
		.when()
			.post("/pet")
		.then()
			.statusCode(200)
			.log().all();
	}

}
