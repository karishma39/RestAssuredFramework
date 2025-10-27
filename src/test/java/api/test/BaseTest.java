package api.test;

import com.aventstack.extentreports.ExtentReports;
import io.restassured.RestAssured;
import org.apache.logging.log4j.Logger;
import org.testng.ITestContext;
import org.testng.annotations.*;
import utils.ExtentReportManager;

import java.io.InputStream;
import java.util.Properties;

public class BaseTest {
    protected static ExtentReports extent;
    protected Logger logger;

    @BeforeSuite
    public void setupSuite() {
        extent = ExtentReportManager.createInstance();
        RestAssured.baseURI = "https://petstore.swagger.io/v2";
        System.out.println("=== Test Suite Started ===");
    }

    @BeforeClass
    public void setupClass() {
//        logger.info("Starting test class: {}", this.getClass().getSimpleName());
    }

    @BeforeMethod
    public void setup() {
        RestAssured.baseURI = "https://petstore.swagger.io/v2";
        logger.info("Base URI set to: {}", RestAssured.baseURI);
    }

    @AfterSuite
    public void tearDownSuite() {
        if (extent != null) {
            extent.flush();
        }
        System.out.println("=== Test Suite Finished ===");
    }
}
