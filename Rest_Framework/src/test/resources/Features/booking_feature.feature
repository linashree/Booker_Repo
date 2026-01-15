Feature:Validating Booking API

Scenario:Successfull generation of auth token
 Given User sets the Base Uri for Booking
 And User has valid credentials
 When User send POST request to generate token
 Then Response status should be 200
 And Token should be generated
 
 
Scenario: Create a new booking
    Given User sets the Base Uri for Booking
    And User has valid booking payload
    When User sends POST request to create booking
    Then Response status should be 200
    And Booking ID should be generated    
    
Scenario: Update an existing booking
    Given User sets the Base Uri for Booking
    And User has valid token
    And User has valid update payload
    When User sends PUT request to update booking
    Then Response status should be 200
    And Booking should be updated
   
Scenario: Delete an existing booking
  Given User sets the Base Uri for Booking
  And User has valid token
  When User deletes a booking
  Then Response status should be 201
  And Booking should be deleted