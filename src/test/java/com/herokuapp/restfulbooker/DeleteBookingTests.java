package com.herokuapp.restfulbooker;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DeleteBookingTests extends BaseTest {

    @Test
    public void deleteBookingTest() {
        //Create Booking
        Response responseCreate = createBooking();
        responseCreate.print();

        //Get Booking id of new booking
        int bookingid = responseCreate.jsonPath().getInt("bookingid");

        //Update booking
        Response responseDelete = RestAssured.given(spec).auth().preemptive().basic("admin", "password123")
                .delete("/booking/" + bookingid);
        responseDelete.print();

        //verifications response 200
        Assert.assertEquals(responseDelete.getStatusCode(), 201, "Status code should be 201, but it's not");

        Response responseGet = RestAssured.get("https://restful-booker.herokuapp.com/booking/" + bookingid);
        responseGet.print();

        Assert.assertEquals(responseGet.getBody().asString(), "Not Found", "Body should be 'Not Found' ");
    }
}
