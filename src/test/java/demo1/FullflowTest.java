package demo1;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import junit.framework.Assert;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;



public class FullflowTest {

	@Test
	public void test01()
	{
		baseURI = "https://rahulshettyacademy.com";
		 String response = given()
		.log().all()
		.queryParam("key", "qaclick123")
		.contentType(ContentType.JSON)
		.body("{\r\n"
				+ "  \"location\": {\r\n"
				+ "    \"lat\": -38.383494,\r\n"
				+ "    \"lng\": 33.427362\r\n"
				+ "  },\r\n"
				+ "  \"accuracy\": 50,\r\n"
				+ "  \"name\": \"Nesara house\",\r\n"
				+ "  \"phone_number\": \"(+91) 983 893 3937\",\r\n"
				+ "  \"address\": \"29, side layout, cohen 09\",\r\n"
				+ "  \"types\": [\r\n"
				+ "    \"shoe park\",\r\n"
				+ "    \"shop\"\r\n"
				+ "  ],\r\n"
				+ "  \"website\": \"http://google.com\",\r\n"
				+ "  \"language\": \"French-IN\"\r\n"
				+ "}")
		.when()
		.post("/maps/api/place/add/json")
		.then()
		.log().all()
		.assertThat().statusCode(200).body("scope", equalTo("APP"))
		.extract().response().asString();
		 
		 System.out.println(response);
		 JsonPath js = new JsonPath(response);
		 String placeid = js.getString("place_id");
		 System.out.println("Place ID - "+placeid);	
		 
		 //Update place
		 String newAddress = "Summer walk, India";
		 given()
		 .log().all().queryParam("key", "qaclick123").header("Content-Type","application/json")
		 .body("{\r\n"
		 		+ "  \"place_id\": \""+placeid+"\",\r\n"
		 		+ "  \"address\": \""+newAddress+"\",\r\n"
		 		+ "  \"key\": \"qaclick123\"\r\n"
		 		+ "}")
		 .when().put("/maps/api/place/update/json")
		 .then()
		 .assertThat()
		 .statusCode(200)
		 .body("msg", equalTo("Address successfully updated"));
		 
		 //Get place
		 String getPlaceResponse = given()
		 .log().all().queryParam("key", "qaclick123")
		 .queryParam("place_id", placeid)
		 .when()
		 .get("/maps/api/place/get/json")
		 .then()
		 .assertThat()
		 .log().all()
		 .statusCode(200).extract().response().asString();	
		 
		 JsonPath getjs = new JsonPath(getPlaceResponse);
		 String actualAddress = getjs.getString("address");
		 System.out.println("Actual address - "+actualAddress);
		 Assert.assertEquals(actualAddress, newAddress);
}
}

 	