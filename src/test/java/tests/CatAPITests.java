package tests;

import API.BreedsAPI;
import API.ImagesAPI;
import API.VotesAPI;
import Helpers.SchemaValidator;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.ByteArrayInputStream;
import java.util.List;
import java.util.Map;

public class CatAPITests extends BaseTest {

    // Test Breeds API with data-driven parameters from CSV file
    @Feature("Breeds API")
    @Story("Data-Driven Testing")
    @Description("Data-driven tests for Breeds API endpoints from CSV data")
    @Test(dataProvider = "breedTestData", description = "Test Breeds API with data from CSV")
    public void testBreedsWithData(String testId, String limit, String expectedStatus,
                                 String description, String testType) {

        // Log test type based on positive or negative test case
        if ("positive".equals(testType)) {
            Allure.step("Positive Test: " + description);
        } else {
            Allure.step("Negative Test: " + description);
        }

        // Make API call and get response
        logTestStep("Making GET request to /breeds with limit: " + limit);
        Response response = breedsAPI.getBreeds(Integer.parseInt(limit));

        // Verify the response status code matches expected value
        logTestStep("Validating response status code");
        int expectedStatusCode = Integer.parseInt(expectedStatus);
        Assert.assertEquals(response.getStatusCode(), expectedStatusCode,
            "Expected status code " + expectedStatusCode + " for test " + testId);

        // For successful responses, validate schema and structure
        if (expectedStatusCode == 200 && !response.getBody().asString().isEmpty()) {
            logTestStep("Validating response schema");
            SchemaValidator.assertSchemaValid(response, "schemas/breed_schema.json",
                "Breeds response schema validation failed for test " + testId);

            // Check that required fields are present in response
            logTestStep("Validating response structure");
            String responseBody = response.getBody().asString();
            Assert.assertTrue(responseBody.contains("\"id\""),
                "Response should contain 'id' field for test " + testId);
            Assert.assertTrue(responseBody.contains("\"name\""),
                "Response should contain 'name' field for test " + testId);
        }

        logTestStep("Test completed successfully for: " + testId);
        Allure.addAttachment("Response Body", "application/json",
                new ByteArrayInputStream(response.getBody().asString().getBytes()).toString());
    }

    // Test Images API with data-driven parameters from CSV file
    @Feature("Images API")
    @Story("Data-Driven Testing")
    @Description("Data-driven tests for Images API endpoints from CSV data")
    @Test(dataProvider = "imageTestData", description = "Test Images API with data from CSV")
    public void testImagesWithData(String testId, String limit, String breedId, String expectedStatus,
                                String description, String testType) {

        // Log test type based on positive or negative test case
        if ("positive".equals(testType)) {
            Allure.step("Positive Test: " + description);
        } else {
            Allure.step("Negative Test: " + description);
        }

        // Build appropriate API call based on whether breedId is provided
        logTestStep("Making GET request to /images/search with limit: " + limit +
                   (breedId.isEmpty() ? "" : " and breed_id: " + breedId));

        Response response;
        if (breedId.isEmpty()) {
            // Search images without breed filter
            response = imagesAPI.searchImages(Integer.parseInt(limit));
        } else {
            // Search images with breed filter
            response = imagesAPI.searchImages(Integer.parseInt(limit), breedId);
        }

        // Verify the response status code matches expected value
        logTestStep("Validating response status code");
        int expectedStatusCode = Integer.parseInt(expectedStatus);
        Assert.assertEquals(response.getStatusCode(), expectedStatusCode,
            "Expected status code " + expectedStatusCode + " for test " + testId);

        // For successful responses, validate schema and structure
        if (expectedStatusCode == 200 && !response.getBody().asString().isEmpty()) {
            logTestStep("Validating response schema");
            SchemaValidator.assertSchemaValid(response, "schemas/image_schema.json",
                "Images response schema validation failed for test " + testId);

            // Check that required fields are present in response
            logTestStep("Validating response structure");
            String responseBody = response.getBody().asString();
            Assert.assertTrue(responseBody.contains("\"id\""),
                "Response should contain 'id' field for test " + testId);
            Assert.assertTrue(responseBody.contains("\"url\""),
                "Response should contain 'url' field for test " + testId);
        }

        logTestStep("Test completed successfully for: " + testId);
        Allure.addAttachment("Response Body", "application/json",
                new ByteArrayInputStream(response.getBody().asString().getBytes()).toString());
    }

    // Test Votes API with data-driven parameters from CSV file
    @Feature("Votes API")
    @Story("Data-Driven Testing")
    @Description("Data-driven tests for Votes API endpoints from CSV data")
    @Test(dataProvider = "voteTestData", description = "Test Votes API with data from CSV")
    public void testVotesWithData(String testId, String imageId, String value, String expectedStatus,
                               String description, String testType) {

        // Log test type based on positive or negative test case
        if ("positive".equals(testType)) {
            Allure.step("Positive Test: " + description);
        } else {
            Allure.step("Negative Test: " + description);
        }

        // Make POST request to create a vote
        logTestStep("Making POST request to /votes with image_id: " + imageId + " and value: " + value);
        Response response = votesAPI.createVote(imageId, Integer.parseInt(value));

        // Verify the response status code matches expected value
        logTestStep("Validating response status code");
        int expectedStatusCode = Integer.parseInt(expectedStatus);
        Assert.assertEquals(response.getStatusCode(), expectedStatusCode,
            "Expected status code " + expectedStatusCode + " for test " + testId);

        logTestStep("Test completed successfully for: " + testId);
        Allure.addAttachment("Response Body", "application/json",
                new ByteArrayInputStream(response.getBody().asString().getBytes()).toString());
    }

    // Test retrieving a single image by its unique ID
    @Feature("Images API")
    @Story("Advanced Testing")
    @Description("Test individual image retrieval by ID")
    @Test(description = "Test GET /images/{image_id}")
    public void testGetImageById() {
        logTestStep("Testing individual image retrieval");

        // Get a specific image using a known image ID
        Response response = imagesAPI.getImageById("0XYvRd7oD");

        // Verify successful response
        Assert.assertEquals(response.getStatusCode(), 200,
            "Expected status code 200 for image by ID");

        // Validate response against single image schema
        logTestStep("Validating single image schema");
        SchemaValidator.assertSchemaValid(response, "schemas/single_image_schema.json",
            "Single image response schema validation failed");

        Allure.addAttachment("Single Image Response", "application/json",
                new ByteArrayInputStream(response.getBody().asString().getBytes()).toString());
    }

    // Critical test to validate Breeds API response schema
    @Severity(SeverityLevel.CRITICAL)
    @Feature("Schema Validation")
    @Description("Validate Breeds API schema with sample data")
    @Test(description = "Validate Breeds API schema")
    public void testBreedsSchemaValidation() {
        logTestStep("Testing Breeds API schema validation");

        // Get a single breed to validate schema structure
        Response response = breedsAPI.getBreeds(1);

        // Verify successful response for schema validation
        Assert.assertEquals(response.getStatusCode(), 200,
            "Expected status code 200 for schema validation test");

        // Validate response matches expected JSON schema
        logTestStep("Performing JSON schema validation");
        SchemaValidator.assertSchemaValid(response, "schemas/breed_schema.json",
            "Breeds API response does not match expected schema");

        Allure.addAttachment("Schema Validation Response", "application/json",
                new ByteArrayInputStream(response.getBody().asString().getBytes()).toString());
    }

    // Critical test to validate Images API response schema
    @Severity(SeverityLevel.CRITICAL)
    @Feature("Schema Validation")
    @Description("Validate Images API schema with sample data")
    @Test(description = "Validate Images API schema")
    public void testImagesSchemaValidation() {
        logTestStep("Testing Images API schema validation");

        // Get a single image to validate schema structure
        Response response = imagesAPI.searchImages(1);

        // Verify successful response for schema validation
        Assert.assertEquals(response.getStatusCode(), 200,
            "Expected status code 200 for schema validation test");

        // Validate response matches expected JSON schema
        logTestStep("Performing JSON schema validation");
        SchemaValidator.assertSchemaValid(response, "schemas/image_schema.json",
            "Images API response does not match expected schema");

        Allure.addAttachment("Schema Validation Response", "application/json",
                new ByteArrayInputStream(response.getBody().asString().getBytes()).toString());
    }

    // Helper method to log test steps for debugging and reporting
    @Step("Log Test Step: {stepDescription}")
    private void logTestStep(String stepDescription) {
        Allure.step(stepDescription);
        System.out.println("[TEST STEP] " + stepDescription);
    }

  }