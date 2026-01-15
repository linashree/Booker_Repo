package StepDefinations;

import io.cucumber.java.en.*;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import Utils.GlobalData;
import static org.testng.Assert.*;

public class GenerateTokenSteps
{
	Response response;
	String payload;
	
	@Given("User sets the Base Uri for Booking")
	public void user_sets_the_base_uri_for_booking() {
	    // Write code here that turns the phrase above into concrete actions
		RestAssured.baseURI="https://restful-booker.herokuapp.com";
	    //throw new io.cucumber.java.PendingException();
	}

	@Given("User has valid credentials")
	public void user_has_valid_credentials() {
	    // Write code here that turns the phrase above into concrete actions
		payload="""
				{
				  "username": "admin",
				  "password": "password123"
				}
				""";
		
		
	   
	}

	@When("User send POST request to generate token")
	public void user_send_post_request_to_generate_token() {
	    // Write code here that turns the phrase above into concrete actions
		response=RestAssured.given().header("Content-Type","application/json").body(payload).post("/auth");
		GlobalData.token = response.jsonPath().getString("token"); 
		System.out.println("TOKEN SAVED: " + GlobalData.token);
		CommonSteps.response = response;
	    
	}


	@Then("Token should be generated")
	public void token_should_be_generated() {
	    // Write code here that turns the phrase above into concrete actions
		String token=response.jsonPath().getString("token");
		assertNotNull(token,"Token is null!");
		System.out.println("Generated Token: "+token);
	    
	}


	
	
	
}