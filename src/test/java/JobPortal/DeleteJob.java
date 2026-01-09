package JobPortal;

import io.restassured.RestAssured;

import static io.restassured.RestAssured.given;

public class DeleteJob {

    public static void main(String[] args) {

        RestAssured.baseURI = "http://localhost:9897/";

        given().log().all()
                .header("accept","application/json")
                .header("Content-Type","application/json")
                .when().delete("/normal/webapi/remove/1")
                .then().log().all().statusCode(200);
    }
}
