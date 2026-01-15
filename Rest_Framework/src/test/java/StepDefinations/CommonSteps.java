package StepDefinations;

import io.cucumber.java.en.*;
import io.restassured.response.Response;

import static org.testng.Assert.assertEquals;

import Utils.GlobalData;

public class CommonSteps {

    // Shared response for all scenarios
    public static Response response;


    /*@Given("User sets the Base Uri for Booking")
    public void user_sets_the_base_uri_for_booking() {
        RestAssured.baseURI = "https://restful-booker.herokuapp.com";
    }*/
    
    String token;
    @And("Response status should be {int}")
    public void response_status_should_be(Integer code) {
        assertEquals(response.getStatusCode(), code.intValue(),"Status code mismatch!");
    }
    
  
}