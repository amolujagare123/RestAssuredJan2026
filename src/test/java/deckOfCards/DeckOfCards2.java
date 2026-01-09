package deckOfCards;

import io.restassured.RestAssured;

import static io.restassured.RestAssured.given;

public class DeckOfCards2 {

    public static void main(String[] args) {

        RestAssured.baseURI = "https://deckofcardsapi.com/";

        given().log().all().queryParam("count","2")
                .when().get("/api/deck/h2pn5hej1swk/draw/")
                .then().log().all().statusCode(200);
    }
}
