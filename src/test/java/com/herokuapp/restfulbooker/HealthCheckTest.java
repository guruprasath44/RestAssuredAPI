package com.herokuapp.restfulbooker;

import io.restassured.RestAssured;
import io.restassured.http.Cookie;
import io.restassured.http.Cookies;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class HealthCheckTest extends BaseTest {
    @Test
    public void healthCheckTest() {

        given().
                spec(this.spec).
                when().
                get("/ping").
                then().
                assertThat().
                statusCode(201);
    }

    @Test
    public void headersAndCookiesTest() {

        Header someHeader = new Header("some_name", "some_value");
        spec.header(someHeader);

        Cookie someCookie = new Cookie.Builder("some_name", "some_value").build();
        spec.cookie(someCookie);

        Response response = RestAssured.given(spec).
                cookies("Test cookie name", "Test cookie value").
                header("Test header name", "Test header value").log().all().get("/ping");

        //Get Header
        Headers headers = response.getHeaders();
        System.out.println("Headers: " + headers);
//        Header serverheaders1 = headers.get("Server");
//        System.out.println(serverheaders1.getName() + " : " + serverheaders1.getValue());

        String serverheaders2 = response.getHeader("Server");
        System.out.println("Server : " + serverheaders2);
        // Get Cookies

        Cookies cookies = response.getDetailedCookies();
        System.out.println("Cookies: " + cookies);
    }
}
