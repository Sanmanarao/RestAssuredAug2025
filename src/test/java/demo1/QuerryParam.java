package demo1;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import junit.framework.Assert;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

public class QuerryParam {
	public void test_queryParam() {
	
	given()
	.queryParam("page", "2")
	.log().all()
.when()
	.get("https://reqres.in/api/users")
.then()
	.assertThat()
	.body("data[0].first_name", equalTo("Michael"))
	.log().all();
	}

//Data provider

@DataProvider(name="test1")
public Object[][] createTestData()
{
	return new Object[][]{
			{2,4},
			{4,6},
			{5,7}
	};
}

//Parsing values to the parameters from Dataprovider
@Test(dataProvider="test1")
public void test_Driven(int a, int b) {
	given()
	.queryParam("id", a)
	.queryParam("id", b)
	.log().all()
	.when()
	.get("https://api.restful-api.dev/objects")
	.then()
	.assertThat()
	.statusCode(200)
	.log().all();
}
}