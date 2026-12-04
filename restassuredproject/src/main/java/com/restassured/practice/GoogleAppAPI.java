package com.restassured.practice;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import com.restassured.utilities.Payloads;
import com.restassured.utilities.ReusableMethods;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class GoogleAppAPI {

    public static void main(String[] args) {


        System.out.print("\nAdding new place to the API");

        RequestSpecification req = new RequestSpecBuilder()
                .setBaseUri("https://rahulshettyacademy.com")
                .addQueryParam("key", "qaclick123")
                .addHeader("Content-Type", "application/json")
                .build();

        ResponseSpecification res = new ResponseSpecBuilder()
                .expectStatusCode(200)
                .expectContentType(ContentType.JSON)
                .build();

        String response = given().log().all().spec(req)
                .body(Payloads.AddPlace())
                .when().post("/maps/api/place/add/json")
                .then().assertThat().spec(res)
                .extract().response().asString();

        System.out.print(response);

        String placeID = ReusableMethods.rawToJson(response, "place_id");
        System.out.print("Newly added PlaceID is: " + placeID);

        System.out.print("\nRetrieving the address of the newly added place using GET API");

        String getResponse = given().log().all().spec(req)
                .queryParam("place_id", placeID)
                .when().get("/maps/api/place/get/json")
                .then().assertThat().spec(res)
                .extract().response().asString();

        String address = ReusableMethods.rawToJson(getResponse, "address");
        System.out.print("Retrieved Address is: " + address);

        System.out.print("\nUpdating the address of the newly added place using PUT API");

        given().log().all().spec(req)
                .queryParam("place_id", placeID)
                .body(Payloads.UpdatePlace(placeID, "70 Summer walk, USA"))
                .when().put("/maps/api/place/update/json")
                .then().assertThat().log().all()..spec(res)
                .body("msg", equalTo("Address successfully updated"));

        System.out.print("\nRetrieving the address of the newly added place using GET API");

        String getResponse2 = given().log().all().spec(req)
                .queryParam("place_id", placeID)
                .when().get("/maps/api/place/get/json")
                .then().assertThat()..spec(res)
                .extract().response().asString();

        String address2 = ReusableMethods.rawToJson(getResponse2, "address");
        System.out.print("Retrieved Address is: " + address2);
    }
}
