package com.herokuapp.restfulbooker;

import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class GetBookingTests extends BaseTest {

    @Test(enabled = false)
    public void getBookingTest() {
        //Create Booking
        Response responseCreate = createBooking();
        responseCreate.print();

        //Set Path parameter
        spec.pathParam("bookingId", responseCreate.jsonPath().getInt("bookingid"));
        Response response = RestAssured.given(spec).get("/booking/{bookingId}");
        response.print();

        Assert.assertEquals(response.getStatusCode(), 200, "Status code should be 200, but it's not");

        SoftAssert softAssert = new SoftAssert();
        String actualFirstName = response.jsonPath().getString("firstname");
        softAssert.assertEquals(actualFirstName, "Guru", "First name in response is not expected");

        String actualLastName = response.jsonPath().getString("lastname");
        softAssert.assertEquals(actualLastName, "I", "Last name in response is not expected");

        int price = response.jsonPath().getInt("totalprice");
        softAssert.assertEquals(price, 150, "Price in response is not expected");

        boolean deposited = response.jsonPath().getBoolean("depositpaid");
        softAssert.assertEquals(deposited, true, "Deposited should be true , but not expected");

        String actualCheckin = response.jsonPath().getString("bookingdates.checkin");
        softAssert.assertEquals(actualCheckin, "2025-10-27", "Checkin  in response is not expected");

        String actualCheckout = response.jsonPath().getString("bookingdates.checkout");
        softAssert.assertEquals(actualCheckout, "2025-10-29", "Checkout in response is not expected");

        String actualadditionalneeds = response.jsonPath().getString("additionalneeds");
        softAssert.assertEquals(actualadditionalneeds, "baby crib", "Additional needs in response is not expected");

        softAssert.assertAll();

    }

    @Test
    public void getBookingXMLTest() {
        //Create Booking
        Response responseCreate = createBooking();
        responseCreate.print();

        //Set Path parameter
        spec.pathParam("bookingId", responseCreate.jsonPath().getInt("bookingid"));

        //Get Response with booking

        Header xml = new Header("Accept", "application/xml");
        spec.header(xml);

        Response response = RestAssured.given(spec).get("/booking/{bookingId}");
        response.print();

        Assert.assertEquals(response.getStatusCode(), 200, "Status code should be 200, but it's not");

        SoftAssert softAssert = new SoftAssert();
        String actualFirstName = response.xmlPath().getString("booking.firstname");
        softAssert.assertEquals(actualFirstName, "Guru", "First name in response is not expected");

        String actualLastName = response.xmlPath().getString("booking.lastname");
        softAssert.assertEquals(actualLastName, "I", "Last name in response is not expected");

        int price = response.xmlPath().getInt("booking.totalprice");
        softAssert.assertEquals(price, 150, "Price in response is not expected");

        boolean deposited = response.xmlPath().getBoolean("booking.depositpaid");
        softAssert.assertEquals(deposited, true, "Deposited should be true , but not expected");

        String actualCheckin = response.xmlPath().getString("booking.bookingdates.checkin");
        softAssert.assertEquals(actualCheckin, "2025-10-27", "Checkin  in response is not expected");

        String actualCheckout = response.xmlPath().getString("booking.bookingdates.checkout");
        softAssert.assertEquals(actualCheckout, "2025-10-29", "Checkout in response is not expected");

        String actualadditionalneeds = response.xmlPath().getString("booking.additionalneeds");
        softAssert.assertEquals(actualadditionalneeds, "baby crib", "Additional needs in response is not expected");

        softAssert.assertAll();

    }
}
