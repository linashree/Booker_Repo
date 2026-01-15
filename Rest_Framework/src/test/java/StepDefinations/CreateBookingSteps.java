package StepDefinations;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import io.cucumber.java.en.*;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import Utils.GlobalData;
import PojoClasses.CreateBooking;
import Utils.JsonUtils;

public class CreateBookingSteps 
{
	
	Response response;
	CreateBooking bookingBody;
	
	
	 @And("User has valid booking payload")
	    public void user_has_valid_booking_payload() {
            
	        bookingBody = JsonUtils.toPojo("src/test/resources/testData/createBooking.json",CreateBooking.class);
	    }


	
	   @When("User sends POST request to create booking")
	    public void user_sends_post_request_to_create_booking() {

	        Response response = RestAssured
	                .given()
	                .header("Content-Type", "application/json")
	                .body(bookingBody)
	                .post("/booking");

	        CommonSteps.response = response;

	        //Saved the booking ID
	        GlobalData.bookingId = response.jsonPath().getInt("bookingid");

	        System.out.println("New Booking ID = " + GlobalData.bookingId);
	    }
	
	
	
	   @Then("Booking ID should be generated")
	    public void booking_id_should_be_generated() {
	        assertTrue(GlobalData.bookingId > 0, "Booking ID not generated");
	    }

	
	
}