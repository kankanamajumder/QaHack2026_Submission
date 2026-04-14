package Automation.API;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;

public class BaseAPI {

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://demo.inventree.org/web/"; // change if using demo site
    }
}