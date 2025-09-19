package api.test;

import static org.testng.Assert.assertEquals;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.UserEndPoints;
import api.endpoints.UserEndPoints2;
import api.payload.User;
import io.restassured.response.Response;

public class UserTests2 {
	
	Faker faker;
	User userPayload;
	
	public Logger logger;
	
	@BeforeClass
	public void setUp() {
		
		faker = new Faker();
		userPayload = new User();
				
		userPayload.setId(faker.idNumber().hashCode());
		userPayload.setUsername(faker.name().username());
		userPayload.setFirstName(faker.name().firstName());
		userPayload.setLastName(faker.name().lastName());
		userPayload.setEmail(faker.internet().safeEmailAddress());
		userPayload.setPassword(faker.internet().password());
		userPayload.setPhone(faker.phoneNumber().cellPhone());
		
		//logs 
		
		logger = LogManager.getLogger(this.getClass());
		
		
		
				
	}
	
	@Test(description = "Verify Create User", priority = 1)
	public void testPostUser(){
		
		logger.info("********creating user**********");
		Response response = UserEndPoints2.createUser(userPayload);
		
		response.then()
		.assertThat()
		.statusCode(200)
		.log()
		.all();
		
		logger.info("********user is created successfully**********");
	}
	
	@Test(description = "Verify GET user method", priority = 2)
	public void getUserByName() {
		
		logger.info("********reading user info**********");
		Response response = UserEndPoints2.readUser(this.userPayload.getUsername());
		
		response.then()
		.assertThat()
		.statusCode(200)
		.log()
		.all();
		logger.info("********got user by name successfully**********");
			
	}
	
	@Test(description = "Verify Update User by Name method", priority = 3)
	public void updateUserByName() {
		
		logger.info("********update user info**********");
		//update data using the same payLoad - this will re-generate the data 		
		userPayload.setFirstName(faker.name().firstName());
		userPayload.setLastName(faker.name().lastName());
		userPayload.setEmail(faker.internet().safeEmailAddress());
				
		Response response = UserEndPoints2.updateUser(this.userPayload.getUsername(), userPayload);
		
		response.then()
		.assertThat()
		.statusCode(200) //chai Assertion - available in RestAssured
		.log()
		.all();
		
		//Assert.assertEquals(response.getStatusCode(), 200); --> testNG Assertion statement
		//Both are same
		
		//Checking data after update
		Response responseAfterUpdate = UserEndPoints2.readUser(this.userPayload.getUsername());
		
		responseAfterUpdate.then()
		.assertThat()
		.statusCode(200)
		.log()
		.all();
		logger.info("********updated user successfully**********");
		
		
		//System.out.printf("getfirstName",userPayload.getFirstName());
		//System.out.printf("getlastName",userPayload.getLastName());
		//System.out.printf("getEmail",userPayload.getEmail());
		
	}
	
	@Test(description = "Verify Delete User by Name", priority = 4)
	public void deleteUserByName() {
		
		logger.info("********delete user info**********");
		Response response = UserEndPoints2.deleteUser(this.userPayload.getUsername());
		
		response.then()
		.assertThat()
		.statusCode(200)
		.log()
		.all();
		logger.info("********deleted user successfully**********");
		
		
		
		
	}
	

}
