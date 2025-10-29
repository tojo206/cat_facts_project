package API;

import Helpers.RestAssuredHelper;
import io.github.cdimascio.dotenv.Dotenv;
import io.restassured.response.Response;
import java.util.HashMap;
import java.util.Map;

public class BreedsAPI {

    // Constructor to initialize the API with base URL from environment
    public BreedsAPI() {
        RestAssuredHelper.setBaseURI(Dotenv.load().get("BASE_URL"));
    }

    // Get all cat breeds without any filters
    public Response getBreeds() {
        // Set up authentication headers
        Map<String, String> headers = new HashMap<>();
        headers.put("x-api-key", Dotenv.load().get("API_KEY"));
        return RestAssuredHelper.get("/breeds", headers);
    }

    // Get cat breeds with a limit on the number of results
    public Response getBreeds(int limit) {
        // Set up authentication headers
        Map<String, String> headers = new HashMap<>();
        headers.put("x-api-key", Dotenv.load().get("API_KEY"));

        // Add query parameter for limiting results
        Map<String, String> queryParams = new HashMap<>();
        queryParams.put("limit", String.valueOf(limit));

        return RestAssuredHelper.get("/breeds", headers, queryParams);
    }

    // Reset the API connection and clean up resources
    public void reset() {
        RestAssuredHelper.resetBaseURI();
    }
}