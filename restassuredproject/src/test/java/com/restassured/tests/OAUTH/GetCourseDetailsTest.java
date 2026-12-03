package com.restassured.tests.OAUTH;

import static io.restassured.RestAssured.given;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.restassured.POJO.GetCourseDetails;

import io.restassured.RestAssured;

public class GetCourseDetailsTest {

    @Test
    public void getCourseDetails() {

        RestAssured.baseURI = "https://rahulshettyacademy.com/oauthapi/";

        GetCourseDetails gc = given().log().all()
                .queryParam("access_token", OAuthTest.generateAccessToken())
                .when().get("/getCourseDetails")
                .then().assertThat().statusCode(401)
                .extract().response().as(GetCourseDetails.class);

        System.out.println(gc.getInstructor());
        System.out.println(gc.getLinkedIn());

        System.out.println(gc.getCourses().getApi().get(0).getCourseTitle());

        for (int i = 0; i < gc.getCourses().getApi().size(); i++) {
            if (gc.getCourses().getApi().get(i).getCourseTitle().equalsIgnoreCase("SoapUI Webservices testing")) {
                System.out.println(gc.getCourses().getApi().get(i).getPrice());
            }
        }

        String[] courseTitles = { "Selenium Webdriver Java", "Cypress", "Protractor" };

        ArrayList<String> a = new ArrayList<String>();

        for (int i = 0; i < gc.getCourses().getWebAutomation().size(); i++) {
            a.add(gc.getCourses().getWebAutomation().get(i).getCourseTitle());
        }

        List<String> expectedCourseTitles = Arrays.asList(courseTitles);

        Assert.assertTrue(a.equals(expectedCourseTitles));

    }

}
