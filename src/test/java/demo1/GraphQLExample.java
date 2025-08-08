package demo1;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.ResponseSpecification;
import junit.framework.Assert;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.List;

public class GraphQLExample {
	
	@Test
	public void testQuery() {
		baseURI = "https://rahulshettyacademy.com/gq/graphql";
		given()
			.header("content-type","application/json")
			.body("{\"query\":\"query{\\n  character(characterId: 14864){\\n    name\\n    type\\n    status\\n    species\\n    gender\\n    location{\\n      name\\n    }\\n  }\\n}\",\"variables\":null}\r\n"
					+ "")
		.when()
			.post()
		.then()
			.assertThat()
			.statusCode(200)
			.log().all();
	}
 
}
