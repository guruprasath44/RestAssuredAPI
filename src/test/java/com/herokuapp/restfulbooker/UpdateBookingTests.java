package com.herokuapp.restfulbooker;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class UpdateBookingTests extends BaseTest {

    @Test
    public void updateBookingTest() {
        //Create Booking
        Response responseCreate = createBooking();
        responseCreate.print();

        //Get Booking id of new booking
        int bookingid = responseCreate.jsonPath().getInt("bookingid");

        //Create Json body
        JSONObject body = new JSONObject();
        body.put("firstname", " Guru");
        body.put("lastname", "Prasath");
        body.put("totalprice", 125);
        body.put("depositpaid", true);

        JSONObject bookingdates = new JSONObject();
        bookingdates.put("checkin", "2025-10-27");
        bookingdates.put("checkout", "2025-10-29");
        body.put("bookingdates", bookingdates);
        body.put("additionalneeds", "baby crib");

        //Update booking
        Response responseUpdate = RestAssured.given(spec).auth().preemptive().basic("admin", "password123").contentType(ContentType.JSON).
                body(body.toString()).put("/booking/" + bookingid);
        responseUpdate.print();

        //verifications response 200
        Assert.assertEquals(responseUpdate.getStatusCode(), 200, "Status code should be 200, but it's not");

        //verify all fields
        SoftAssert softAssert = new SoftAssert();
        String actualFirstName = responseUpdate.jsonPath().getString("firstname");
        softAssert.assertEquals(actualFirstName, "Guru", "First name in response is not expected");

        String actualLastName = responseUpdate.jsonPath().getString("lastname");
        softAssert.assertEquals(actualLastName, "Prasath", "Last name in response is not expected");

        int price = responseUpdate.jsonPath().getInt("totalprice");
        softAssert.assertEquals(price, 125, "Price in response is not expected");

        boolean deposited = responseUpdate.jsonPath().getBoolean("depositpaid");
        softAssert.assertTrue(deposited, "Deposited should be true , but not expected");

        String actualCheckin = responseUpdate.jsonPath().getString("bookingdates.checkin");
        softAssert.assertEquals(actualCheckin, "2025-10-27", "Checkin  in response is not expected");

        String actualCheckout = responseUpdate.jsonPath().getString("bookingdates.checkout");
        softAssert.assertEquals(actualCheckout, "2025-10-29", "Checkout in response is not expected");

        String additionalneeds = responseUpdate.jsonPath().getString("additionalneeds");
        softAssert.assertEquals(additionalneeds, "baby crib", "Additional needs in response is not expected");

        softAssert.assertAll();
    }
}
