package demo1;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import junit.framework.Assert;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;


public class Matchers {
	//Checking the count or size
	@Test
	public void test_size() {
		given()
		.when()
			.get("https://reqres.in/api/users?page=2")
		.then()
			.assertThat()
			.body("data.first_name",hasSize(6) )
			.log().all();
	}
	
	//To Check value present in headers
	@Test
	public void test_responseHeaderdata() {
		given()
			.when()
				.get("https://reqres.in/api/users?page=2")
			.then()
				.assertThat()
				.statusCode(200)
			.and()
				.contentType(ContentType.JSON)
			.and()
				.header("Connection", equalTo("keep-alive"))
			.log().all();
	}

}