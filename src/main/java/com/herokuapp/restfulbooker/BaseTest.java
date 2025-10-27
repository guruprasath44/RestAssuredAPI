package com.herokuapp.restfulbooker;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.json.JSONObject;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
    protected  RequestSpecification spec ;
    @BeforeMethod
    public void setup() {
        spec = new RequestSpecBuilder().
                setBaseUri("https://restful-booker.herokuapp.com").
                build();
    }

    protected Response createBooking() {
        //Create Json body
        JSONObject body = new JSONObject();
        body.put("firstname", "Guru");
        body.put("lastname", "I");
        body.put("totalprice", 150);
        body.put("depositpaid", true);

        JSONObject bookingdates = new JSONObject();
        bookingdates.put("checkin", "2025-10-27");
        bookingdates.put("checkout", "2025-10-29");

        body.put("bookingdates", bookingdates);

        body.put("additionalneeds", "baby crib");
        Response response = RestAssured.given(spec).contentType(ContentType.JSON).
                body(body.toString()).post("/booking");
        return response;
    }


}
