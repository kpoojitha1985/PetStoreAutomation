package api.test;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

import api.endpoints.UserEndPoints;
import api.payload.User;
import api.utilities.DataProviders;
import io.restassured.response.Response;

public class DataDrivenTests {

	
	User userPayload;
	
	public Logger logger;
	//logs
		//	logger=LogManager.getLogger(this.getClass());

	@Test(priority=1, dataProvider="Data",dataProviderClass=DataProviders.class)
	public void testPostUser(String userId,String UserName, String FirstName,String LastName,String Email,String Passward,String Phone)
	{
		userPayload=new User();
		
		userPayload.setId(Integer.parseInt(userId));
		userPayload.setUsername(UserName);
		userPayload.setFirstName(FirstName);
		userPayload.setLastName(LastName);
		userPayload.setEmail(Email);
		userPayload.setPassword(Passward);
		userPayload.setPhone(Phone);

		Response response=	UserEndPoints.createUser(userPayload);
		//response.then().log().all();
		//response.then().log().body();
		Assert.assertEquals(response.getStatusCode(), 200);
	}

	@Test(priority=2, dataProvider="UserNames",dataProviderClass=DataProviders.class)
	
	public void testGetUserByName(String userName)
	{
		Response response=UserEndPoints.readUser(userName);
		Assert.assertEquals(response.getStatusCode(), 200);
	
	}
	
	@Test(priority=3, dataProvider="DataUpdate",dataProviderClass=DataProviders.class)
	
	public void testPutUserByName(String FirstName,String LastName)
	{
		userPayload.setFirstName(FirstName);
		userPayload.setLastName(LastName);
		Response response=UserEndPoints.updateUser(this.userPayload.getUsername(),userPayload);
		response.then().log().body();
		
		Assert.assertEquals(response.getStatusCode(), 200);
	}	

@Test(priority=4, dataProvider="UserNames",dataProviderClass=DataProviders.class)
	
	public void testDeleteUserByName(String userName)
	{
		Response response=UserEndPoints.deleteUser(userName);
		Assert.assertEquals(response.getStatusCode(), 200);
	
	}

}
