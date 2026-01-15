package StepDefinations;

import io.cucumber.java.en.*;
import io.restassured.RestAssured;
import io.restassured.response.Response;

import static org.testng.Assert.assertEquals;

import Utils.GlobalData;

public class DeleteBookingSteps
{
	int deleteBookingId;
	String payload;
	
	@When("User deletes a booking")
	public void user_deletes_a_booking() {
	    // Write code here that turns the phrase above into concrete actions
	    
	    payload = """
	            {
	              "firstname": "DeleteUser",
	              "lastname": "Sample",
	              "totalprice": 999,
	              "depositpaid": true,
	              "bookingdates": {
	                "checkin": "2024-01-01",
	                "checkout": "2024-01-03"
	              },
	              "additionalneeds": "None"
	            }
	            """;
	    
	    Response createResp = RestAssured
                .given()
                .header("Content-Type", "application/json")
                .body(payload)
                .post("/booking");

        deleteBookingId = createResp.jsonPath().getInt("bookingid");
	    
        System.out.println("Booking ID created for DELETE test = " + deleteBookingId);

      
        Response deleteResp = RestAssured
                .given()
                .header("Content-Type", "application/json")
                .header("Cookie", "token=" + GlobalData.token)
                .delete("/booking/" + deleteBookingId);

        CommonSteps.response = deleteResp;
	    
	    
	}
	
	@Then("Booking should be deleted")
	public void booking_should_be_deleted() {
	    // Write code here that turns the phrase above into concrete actions
		
		// Check GET after delete
        Response getResp = RestAssured
                .given()
                .get("/booking/" + deleteBookingId);

        assertEquals(getResp.getStatusCode(), 404, "Booking was not deleted!");

        System.out.println("Booking deleted successfully!");
	}
	
	
}