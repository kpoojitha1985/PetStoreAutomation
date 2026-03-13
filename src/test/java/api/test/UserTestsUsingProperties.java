package api.test;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.UserEndPoints;
import api.endpoints.UserEndPoints2;
import api.payload.User;
import io.restassured.response.Response;

public class UserTestsUsingProperties {

	Faker faker;
	User userPayload;

	public Logger logger;
	
	@BeforeClass
	public void setUpData() {

		faker = new Faker();
		userPayload=new User();

		userPayload.setId(faker.idNumber().hashCode());
		userPayload.setUsername(faker.name().username());
		userPayload.setFirstName(faker.name().firstName());
		userPayload.setLastName(faker.name().lastName());
		userPayload.setEmail(faker.internet().safeEmailAddress());
		userPayload.setPassword(faker.internet().password(5,10));
		userPayload.setPhone(faker.phoneNumber().cellPhone());

//information logs
		logger=LogManager.getLogger(this.getClass());

		//debug logs
		
		logger.debug("Debug info");
		
		
	}

	@Test(priority=1)
	public void testPostUser()
	{
		logger.info("------------------------> Creating User -------------------->");
		
		Response response=	UserEndPoints2.createUser(userPayload);
		//response.then().log().all();
		response.then().log().body();
		Assert.assertEquals(response.getStatusCode(), 200);
	
		logger.info("------------------------>User is  Created -------------------->");
	
	}

	@Test(priority=2)
	public void tesGetUserByName()
	{
		
		logger.info("------------------------> Get User -------------------->");
		Response response=UserEndPoints2.readUser(this.userPayload.getUsername());
//user name based we are doing operation not on id based
		//response.then().log().all();
		response.then().log().body();
		Assert.assertEquals(response.getStatusCode(), 200);
	
		logger.info("------------------------> Reading User data -------------------->");
	
	}

	@Test(priority=3)
	public void tesPutUserByName()
	{
		
		logger.info("------------------------> Update User -------------------->");
		//update using payload
		userPayload.setFirstName(faker.name().firstName());
		userPayload.setLastName(faker.name().lastName());

		Response response=UserEndPoints2.updateUser(this.userPayload.getUsername(),userPayload);
		response.then().log().body();
	//	response.then().log().body().statusCode(200);
		
		Assert.assertEquals(response.getStatusCode(), 200);

	//checking data after update
		Response responseAfterUpdateData=UserEndPoints.readUser(this.userPayload.getUsername());
//user name based we are doing operation not on id based
		Assert.assertEquals(responseAfterUpdateData.getStatusCode(), 200);
		
		
		logger.info("------------------------> Update User data -------------------->");
	}

	@Test(priority=4)
	public void testDeleteUserByName()
	{
		logger.info("------------------------> deleting User -------------------->");
		
		Response response=UserEndPoints2.deleteUser(this.userPayload.getUsername());
		response.then().log().body();
		Assert.assertEquals(response.getStatusCode(), 200);
		
		logger.info("------------------------> User data is deleted-------------------->");
	}


}
