package API;

import Helpers.RestAssuredHelper;
import io.github.cdimascio.dotenv.Dotenv;
import io.restassured.response.Response;
import java.util.HashMap;
import java.util.Map;

public class ImagesAPI {

    // Constructor to initialize the API with base URL from environment
    public ImagesAPI() {
        RestAssuredHelper.setBaseURI(Dotenv.load().get("BASE_URL"));
    }

    // Search for images with a limit on the number of results
    public Response searchImages(int limit) {
        // Set up authentication headers
        Map<String, String> headers = new HashMap<>();
        headers.put("x-api-key", Dotenv.load().get("API_KEY"));

        // Add query parameter for limiting results
        Map<String, String> queryParams = new HashMap<>();
        queryParams.put("limit", String.valueOf(limit));

        return RestAssuredHelper.get("/images/search", headers, queryParams);
    }

    // Search for images with limit and optional breed filter
    public Response searchImages(int limit, String breedId) {
        // Set up authentication headers
        Map<String, String> headers = new HashMap<>();
        headers.put("x-api-key", Dotenv.load().get("API_KEY"));

        // Add query parameters
        Map<String, String> queryParams = new HashMap<>();
        queryParams.put("limit", String.valueOf(limit));
        // Only add breed filter if it's provided
        if (breedId != null && !breedId.isEmpty()) {
            queryParams.put("breed_ids", breedId);
        }

        return RestAssuredHelper.get("/images/search", headers, queryParams);
    }

    // Get a specific image by its unique ID
    public Response getImageById(String imageId) {
        // Set up authentication headers
        Map<String, String> headers = new HashMap<>();
        headers.put("x-api-key", Dotenv.load().get("API_KEY"));

        return RestAssuredHelper.get("/images/" + imageId, headers);
    }

    // Reset the API connection and clean up resources
    public void reset() {
        RestAssuredHelper.resetBaseURI();
    }
}