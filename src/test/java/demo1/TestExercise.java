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

public class TestExercise {

	@Test
	public void exercise()
	{
		given()
		.log().all()
		.when()
			.get("https://api.restful-api.dev/objects")
		.then()
			.assertThat()
			.statusCode(200)
			.log().all();
	}
	
	//Response Specification Builder
		ResponseSpecification checkStatusAndContentType = new ResponseSpecBuilder()
													.expectStatusCode(200)
													.expectContentType(ContentType.JSON).build();

@Test
public void test_usingRespSpec() {
	String response = 
			given()
			.log().all()
	.when()
		.get("https://api.restful-api.dev/objects")
	.then()
		.assertThat()
		.spec(checkStatusAndContentType)
		.extract()
		.response()
		.asString();
	
	
	System.out.println("RESPONSE - "+response);
	
	JsonPath js = new JsonPath(response);
	List<String> ids = js.getList("id");
	System.out.println("List of ids - "+ids);
	//Output - List of ids - [1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13]
	
	List<String> names = js.getList("name");
	System.out.println("List of names - "+names);
	//Output - List of names - [Google Pixel 6 Pro, Apple iPhone 12 Mini, 256GB, Blue, Apple iPhone 12 Pro Max, Apple iPhone 11, 64GB, Samsung Galaxy Z Fold2, Apple AirPods, Apple MacBook Pro 16, Apple Watch Series 8, Beats Studio3 Wireless, Apple iPad Mini 5th Gen, Apple iPad Mini 5th Gen, Apple iPad Air, Apple iPad Air]
	
	
	int count = names.size();
	System.out.println("Total number of phones is "+count);
	// Output - Total number of phones is 13
}
	
	//Using Data provider

	@DataProvider(name="idData")
	public Object[][] getIdData()
	{
	        // This must be declared inside the method
	        Response response = RestAssured.get("https://api.restful-api.dev/objects");
	        // Extract 'id' field 
	        List<String> ids = response.jsonPath().getList("id");

	        // Convert List<String> to Object[][]
	        Object[][] data = new Object[ids.size()][1];
	        for (int i = 0; i < ids.size(); i++) {
	            data[i][0] = ids.get(i);
	        }
	        return data;
	}
	//{
		//JsonPath js = new JsonPath(response);
		//List<String> ids = js.getList("id");
		//Object[][] data =new Object[ids.size()][1];
		
		//for (int i=0;i<ids.size();i++) {
			//data[i][0]=ids.get(i);
		//}
		//return data;

	//Parsing values to the parameters from Dataprovider
	@Test(dataProvider="idData")
	public void test_Driven(String id) {
		 given()
		.queryParam("id", id)
		.log().all()
		.when()
		.get("https://api.restful-api.dev/objects")
		.then()
		.assertThat()
		.statusCode(200)
		.log().all();
	}

}
