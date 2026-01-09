import io.restassured.path.json.JsonPath;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ComplexJson {

    @Test
    public void myTest()
    {
        String respStr = "{\n" +
                "  \"dashboard\": {\n" +
                "    \"purchaseAmount\": 1162,\n" +
                "    \"website\": \"scriptinglogic.com\"\n" +
                "  },\n" +
                "  \"courses\": [\n" +
                "    {\n" +
                "      \"title\": \"Selenium Python\",\n" +
                "      \"price\": 50,\n" +
                "      \"copies\": 6\n" +
                "    },\n" +
                "    {\n" +
                "      \"title\": \"Cypress\",\n" +
                "      \"price\": 40,\n" +
                "      \"copies\": 4\n" +
                "    },\n" +
                "    {\n" +
                "      \"title\": \"RPA\",\n" +
                "      \"price\": 45,\n" +
                "      \"copies\": 10\n" +
                "    },\n" +
                "     {\n" +
                "      \"title\": \"Appium\",\n" +
                "      \"price\": 36,\n" +
                "      \"copies\": 7\n" +
                "    }\n" +
                "       \n" +
                "  ]\n" +
                "}\n";

        JsonPath jsonPath = new JsonPath(respStr);

        // 1. Print No of courses returned by API

        int totalCourses = jsonPath.getInt("courses.size()");
        System.out.println("totalCourses="+totalCourses);

        // 2. Print Purchase Amount
        int purchaseAmount = jsonPath.getInt("dashboard.purchaseAmount");
        System.out.println("purchaseAmount="+purchaseAmount);


        // 3. Print Title of the first course
        String title = jsonPath.getString("courses[0].title");
        System.out.println("title="+title);


        // 4. Print All course titles and their respective Prices
        System.out.println("\n---------------------");
        System.out.println("Title"+"\t"+"Price");
        System.out.println("---------------------");
        for (int i = 0 ; i< totalCourses ; i ++) {
            String myTitle = jsonPath.getString("courses["+i+"].title");
            String myPrice = jsonPath.getString("courses["+i+"].price");

            System.out.println(myTitle+"\t"+myPrice);
        }
        System.out.println("---------------------\n");

        // 5. Print no of copies sold by RPA Course

        int rpaCopies=0;
        for (int i = 0 ; i< totalCourses ; i ++) {

            String courseTitle = jsonPath.getString("courses["+i+"].title");

            if(courseTitle.equalsIgnoreCase("RPA"))
                rpaCopies = jsonPath.getInt("courses["+i+"].copies");

        }

        System.out.println("RPA Copies="+rpaCopies);

        // 6. Verify if Sum of all Course prices matches with Purchase Amount

        int expected = 1162 ;

        int sum = 0 ;

        for (int i = 0 ; i< totalCourses ; i ++) {
            int copies = jsonPath.getInt("courses["+i+"].copies");
            int price = jsonPath.getInt("courses["+i+"].price");

           sum = sum + (copies* price);
        }
        System.out.println("Sum="+sum);
        int actual = sum;

        Assert.assertEquals(actual,expected,"Sum is not equal");
    }
}
