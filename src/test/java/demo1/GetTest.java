package demo1;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.*;
import io.restassured.response.*;

public class GetTest {

	@Test
	public void test01()
	{
Response response = RestAssured.get("https://reqres.in/api/users?page=2");
		
		System.out.println(response.statusCode());
		System.out.println(response.asPrettyString());
		System.out.println(response.getTime());
		
		int statusCode = response.statusCode();
		Assert.assertEquals(statusCode, 200);
	}
}
