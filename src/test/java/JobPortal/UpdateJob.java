package JobPortal;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.Assert;

import static io.restassured.RestAssured.given;

public class UpdateJob {

    public static void main(String[] args) {

        RestAssured.baseURI = "http://localhost:9897/";

        String respStr = given().log().all()
                .header("accept", "application/json")
                .header("Content-Type", "application/json")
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
                        "                \".net\",\n" +
                        "                \"MVC\",\n" +
                        "                \"MS-SQL\"\n" +
                        "            ]\n" +
                        "        }\n" +
                        "    ]\n" +
                        "}\n")
                .when().put("/normal/webapi/update")
                .then().log().all().statusCode(200).extract().asString();

        System.out.println(respStr);


        String expected = "Backend Developer";

        JsonPath jsonPath = new JsonPath(respStr);

        String actualJobTitle = jsonPath.getString("jobTitle");

        System.out.println("myJobTitle="+actualJobTitle);

        Assert.assertEquals(actualJobTitle,expected,"Job title does not match");




    }
}
