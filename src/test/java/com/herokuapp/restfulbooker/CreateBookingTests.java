package com.herokuapp.restfulbooker;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class CreateBookingTests extends BaseTest {

    @Test(enabled = false)
    public void createBookingTest() {
        Response response = createBooking();

        response.print();
        //get response
        //verifications response 200

        Assert.assertEquals(response.getStatusCode(), 200, "Status code should be 200, but it's not");

        //verify all fields

        SoftAssert softAssert = new SoftAssert();
        String actualFirstName = response.jsonPath().getString("booking.firstname");
        softAssert.assertEquals(actualFirstName, "Guru", "First name in response is not expected");

        String actualLastName = response.jsonPath().getString("booking.lastname");
        softAssert.assertEquals(actualLastName, "I", "Last name in response is not expected");

        int price = response.jsonPath().getInt("booking.totalprice");
        softAssert.assertEquals(price, 150, "Price in response is not expected");

        boolean deposited = response.jsonPath().getBoolean("booking.depositpaid");
        softAssert.assertTrue(deposited, "Deposited should be true , but not expected");

        String actualCheckin = response.jsonPath().getString("booking.bookingdates.checkin");
        softAssert.assertEquals(actualCheckin, "2025-10-27", "Checkin  in response is not expected");

        String actualCheckout = response.jsonPath().getString("booking.bookingdates.checkout");
        softAssert.assertEquals(actualCheckout, "2025-10-29", "Checkout in response is not expected");

        String additionalneeds = response.jsonPath().getString("booking.additionalneeds");
        softAssert.assertEquals(additionalneeds, "baby crib", "Additional needs in response is not expected");

        softAssert.assertAll();
    }

    @Test
    public void createBookingWithPOJOTest() {
        //Create body using POJOs
        Bookingdates bookingdates = new Bookingdates("2025-10-27", "2025-10-29");
        Booking booking = new Booking("Guru", "I", 200, false, bookingdates, "baby crib");
        Response response = RestAssured.given(spec).contentType(ContentType.JSON).body(booking).post("/booking");

        response.print();

        Bookingid bookingid = response.as(Bookingid.class);
        //get response
        //verifications response 200

        Assert.assertEquals(response.getStatusCode(), 200, "Status code should be 200, but it's not");

        //verify all fields
        System.out.println("Request booking: " + booking.toString());
        System.out.println("Response booking: " + bookingid.getBooking().toString());
        //verify all fields
        Assert.assertEquals(bookingid.getBooking().toString(), booking.toString());
    }


}
