package Automation.API;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class PartAPI extends BaseAPI {

    static int partId;

    // ✅ 1. Create Part
    @Test(priority = 1)
    public void createPartTest() {

        String payload = "{\n" +
                "  \"name\": \"Hackathon Part\",\n" +
                "  \"description\": \"Created via API\",\n" +
                "  \"active\": true\n" +
                "}";

        Response response =
                given()
                        .auth().preemptive().basic("engineer", "partsonly")
                        .contentType(ContentType.JSON)
                        .body(payload)
                        .when()
                        .post("/api/part/")
                        .then()
                        .extract().response();

        System.out.println("Response: " + response.asString());

        Assert.assertEquals(response.getStatusCode(), 201);

        partId = response.jsonPath().getInt("pk");
        System.out.println("Created Part ID: " + partId);
    }

    // ✅ 2. Get Part by ID
    @Test(priority = 2, dependsOnMethods = "createPartTest")
    public void getPartTest() {

        Response response =
                given()
                        .auth().preemptive().basic("engineer", "partsonly")
                        .when()
                        .get("/api/part/" + partId)
                        .then()
                        .extract().response();

        System.out.println("GET Response: " + response.asString());

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertNotNull(response.jsonPath().getString("name"));
    }

    // ✅ 3. Negative Test – Invalid ID
    @Test(priority = 3)
    public void getInvalidPartTest() {

        Response response =
                given()
                        .auth().preemptive().basic("engineer", "partsonly")
                        .when()
                        .get("/api/part/999999")
                        .then()
                        .extract().response();

        Assert.assertEquals(response.getStatusCode(), 404);
    }

    // ✅ 4. Validation Test – Missing Name
    @Test(priority = 4)
    public void createPartWithoutNameTest() {

        String payload = "{ \"description\": \"Invalid Part\" }";

        Response response =
                given()
                        .auth().preemptive().basic("engineer", "partsonly")
                        .contentType(ContentType.JSON)
                        .body(payload)
                        .when()
                        .post("/api/part/")
                        .then()
                        .extract().response();

        Assert.assertEquals(response.getStatusCode(), 400);
    }
}