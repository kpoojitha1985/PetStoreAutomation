package api.endpoints;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.ResourceBundle;

import api.payload.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;


//UserEndPoints.java
//created for to perform Create,Read,Update and Delete to the user API

//request body is called payload


public class UserEndPoints2 {
	//from this method we will get urls from properties
	static ResourceBundle getURL()
	{

		ResourceBundle resourceBundle=ResourceBundle.getBundle("Routes");
	return resourceBundle;
	}
	
	
	public static Response createUser(User payload)
	{
		String post_url=getURL().getString("post_url");

	Response response=given()
	.contentType(ContentType.JSON)
	.accept(ContentType.JSON)
	.body(payload)
	
	.when()
	.post(post_url)
	;

	return response;
	
	}


	public static Response readUser(String  userName)
	{
		String get_url=getURL().getString("get_url");

	Response response=given()
	.pathParam("username", userName)
	
	.when()
	.get(get_url)
	;

	return response;
	}

	public static Response updateUser(String userName,User payload)
	{
		String put_url=getURL().getString("put_url");

	Response response=given()
	.contentType(ContentType.JSON)
	.accept(ContentType.JSON)
	.body(payload)
	.pathParam("username", userName)
	
	.when()
	.put(put_url)
	;

	return response;
	
	}


	public static Response deleteUser(String userName)
	{
		String delete_url=getURL().getString("delete_url");

	Response response=given()
		.pathParam("username", userName)
	
	.when()
	.delete(Routes.delete_url)
	;

	return response;
	
	}
	
	
}
