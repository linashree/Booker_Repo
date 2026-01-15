package StepDefinations;
import static org.testng.Assert.assertEquals;

import Utils.GlobalData;
import io.cucumber.java.en.*;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import PojoClasses.CreateBooking;
import Utils.JsonUtils;

public class UpdateBookingSteps
{
	String token;
	CreateBooking updateBody;
	Response response;

@Given("User has valid token")
public void user_has_valid_token() {
    // Write code here that turns the phrase above into concrete actions
   token=GlobalData.token;
   System.out.println("Using Token: "+token);
}



@Given("User has valid update payload")
public void user_has_valid_update_payload() {

    updateBody = JsonUtils.toPojo(
            "src/test/resources/testData/updateBooking.json",
            CreateBooking.class
    );
}

@When("User sends PUT request to update booking")
public void user_sends_put_request_to_update_booking() {

    int bookingId = GlobalData.bookingId;

    Response response = RestAssured
            .given()
            .header("Content-Type", "application/json")
            .header("Accept", "application/json")
            .header("Cookie", "token=" + GlobalData.token)
            .body(updateBody)
            .put("/booking/" + bookingId);

    CommonSteps.response = response;
}

	
	
@Then("Booking should be updated")
public void booking_should_be_updated() {

    String firstname = CommonSteps.response.jsonPath().getString("firstname");
    String lastname  = CommonSteps.response.jsonPath().getString("lastname");

    assertEquals(firstname, "LinaUpdated", "NotUpdated!");
    assertEquals(lastname, "GUpdated", "NotUpdated!");

    System.out.println("Booking updated successfully!");
}

	
	
}