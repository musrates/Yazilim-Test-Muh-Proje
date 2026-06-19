package com.musa.test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class BookingApiTest {

    private static int bookingId;

    @BeforeAll
    public static void setup() {
        // Base URI tanımı
        RestAssured.baseURI = "https://restful-booker.herokuapp.com";
    }

    @Test
    @Order(1)
    public void testCreateBooking() {
        // Request Body (JSON) hazırlığı
        Map<String, Object> bookingDates = new HashMap<>();
        bookingDates.put("checkin", "2026-07-10");
        bookingDates.put("checkout", "2026-07-20");

        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("firstname", "Musa");
        requestBody.put("lastname", "Adiguzel");
        requestBody.put("totalprice", 1250);
        requestBody.put("depositpaid", true);
        requestBody.put("bookingdates", bookingDates);
        requestBody.put("additionalneeds", "Yapay Zeka Destekli Test Sunumu Icin Projeksiyon");

        // POST İsteği ve Kontroller
        Response response = given()
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when()
                .post("/booking")
                .then()
                .log().all() // Gelen cevabı konsola yazdır
                // 1. Status Code Kontrolü
                .statusCode(200)
                // 2. Response Time Kontrolü (3000 ms altında olmalı)
                .time(lessThan(3000L))
                // 3. Response Body Kontrolleri
                .body("bookingid", notNullValue())
                .body("booking.firstname", equalTo("Musa"))
                .body("booking.lastname", equalTo("Adiguzel"))
                .body("booking.totalprice", equalTo(1250))
                .body("booking.depositpaid", equalTo(true))
                .body("booking.additionalneeds", equalTo("Yapay Zeka Destekli Test Sunumu Icin Projeksiyon"))
                .extract().response();

        // Sonraki GET isteğinde kullanmak üzere bookingId değerini saklıyoruz.
        bookingId = response.path("bookingid");
        System.out.println("Olusturulan Booking ID: " + bookingId);
    }

    @Test
    @Order(2)
    public void testGetBookingDetails() {
        // GET İsteği ve Kontroller
        given()
                .pathParam("id", bookingId)
                .when()
                .get("/booking/{id}")
                .then()
                .log().all() // Gelen cevabı konsola yazdır
                // 1. Status Code Kontrolü
                .statusCode(200)
                // 2. Response Time Kontrolü (2500 ms altında olmalı)
                .time(lessThan(2500L))
                // 3. Response Body Kontrolleri
                .body("firstname", equalTo("Musa"))
                .body("lastname", equalTo("Adiguzel"))
                .body("bookingdates.checkin", equalTo("2026-07-10"))
                .body("bookingdates.checkout", equalTo("2026-07-20"));
    }
}
