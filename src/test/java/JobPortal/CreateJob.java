package JobPortal;

import io.restassured.RestAssured;

import static io.restassured.RestAssured.given;

public class CreateJob {

    public static void main(String[] args) {

        RestAssured.baseURI = "http://localhost:9897/";

        given().log().all()
                .header("accept","application/json")
                .header("Content-Type","application/json")
                .body("{\n" +
                        "    \"jobId\": 2,\n" +
                        "    \"jobTitle\": \"Backend Developer\",\n" +
                        "    \"jobDescription\": \"To design and develop scalable REST APIs\",\n" +
                        "    \"experience\": [\n" +
                        "        \"Amazon\",\n" +
                        "        \"Microsoft\",\n" +
                        "        \"Netflix\"\n" +
                        "    ],\n" +
                        "    \"project\": [\n" +
                        "        {\n" +
                        "            \"projectName\": \"E-Commerce Platform\",\n" +
                        "            \"technology\": [\n" +
                        "                \"Java\",\n" +
                        "                \"Spring Boot\",\n" +
                        "                \"MySQL\"\n" +
                        "            ]\n" +
                        "        }\n" +
                        "    ]\n" +
                        "}\n")
                .when().post("/normal/webapi/add")
                .then().log().all().statusCode(201);
    }
}
