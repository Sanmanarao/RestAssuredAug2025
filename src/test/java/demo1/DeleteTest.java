package demo1;
import java.io.File;
import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

public class DeleteTest {
	
	@Test
	public void DeleteTestMethod()
	{
		given()
		.accept(ContentType.JSON)
		.header("api_key","special-key")
		.when()
		.delete("https://petstore.swagger.io/v2/pet/11")
		.then()
		.statusCode(200)
		.log().all();
	}
}
