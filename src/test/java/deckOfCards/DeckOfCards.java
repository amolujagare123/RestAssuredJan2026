package deckOfCards;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.Assert;

import static io.restassured.RestAssured.given;

public class DeckOfCards {

    public static void main(String[] args) {

        RestAssured.baseURI = "https://deckofcardsapi.com/" ;

        String respStr = given().log().all().queryParam("deck_count", "1")
                .header("Content-Type", "application/json")
                .when().get("/api/deck/new/shuffle/")
                .then().log().all().statusCode(200).extract().asString();

        int expected = 52;

        JsonPath jsonPath = new JsonPath(respStr);

        int actual = jsonPath.getInt("remaining");

        Assert.assertEquals(actual,expected,"remaining value is different");




    }
}
