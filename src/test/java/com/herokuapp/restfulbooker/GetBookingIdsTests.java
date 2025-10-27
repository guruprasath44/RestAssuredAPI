package com.herokuapp.restfulbooker;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class GetBookingIdsTests extends BaseTest {
    @Test
    public void getBookingIdsWithoutFilterTest() {

        //Get response with booking ids
        Response response = RestAssured.given(spec).get("/booking");
        response.print();
        //verify response 200
        Assert.assertEquals(response.getStatusCode(), 200, " /Status code should be 200 , but it's not");

        // verify at least 1 booking id in response
        List<Integer> bookingIds = response.jsonPath().getList("bookingid");
        Assert.assertFalse(bookingIds.isEmpty(), "BookingIds should not be empty");
    }

    @Test
    public void getBookingIdsWithFilterTest() {
        //add query parameter
        spec.queryParam("firstname", "Guru");
        spec.queryParam("lastname", "I");
        //Get response with booking ids
        Response response = RestAssured.given(spec).get("/booking");
        response.print();
        //verify response 200
        Assert.assertEquals(response.getStatusCode(), 200, " /Status code should be 200 , but it's not");

        // verify at least 1 booking id in response
        List<Integer> bookingIds = response.jsonPath().getList("bookingid");
        Assert.assertFalse(bookingIds.isEmpty(), "BookingIds should not be empty");
    }
}
