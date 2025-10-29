package API;

import Helpers.RestAssuredHelper;
import io.github.cdimascio.dotenv.Dotenv;
import io.restassured.response.Response;
import java.util.HashMap;
import java.util.Map;

public class VotesAPI {

    // Constructor to initialize the API with base URL from environment
    public VotesAPI() {
        RestAssuredHelper.setBaseURI(Dotenv.load().get("BASE_URL"));
    }

    // Create a new vote for an image with a specific value
    public Response createVote(String imageId, int value) {
        // Set up authentication headers
        Map<String, String> headers = new HashMap<>();
        headers.put("x-api-key", Dotenv.load().get("API_KEY"));

        // Create vote request body with image ID and vote value
        Map<String, Object> voteBody = new HashMap<>();
        voteBody.put("image_id", imageId);
        voteBody.put("value", value);
        voteBody.put("sub_id", "test-user");

        return RestAssuredHelper.post("/votes", headers, voteBody);
    }

    // Get all votes without any filters
    public Response getVotes() {
        // Set up authentication headers
        Map<String, String> headers = new HashMap<>();
        headers.put("x-api-key", Dotenv.load().get("API_KEY"));
        return RestAssuredHelper.get("/votes", headers);
    }

    // Get votes with a limit on the number of results
    public Response getVotes(int limit) {
        // Set up authentication headers
        Map<String, String> headers = new HashMap<>();
        headers.put("x-api-key", Dotenv.load().get("API_KEY"));

        // Add query parameter for limiting results
        Map<String, String> queryParams = new HashMap<>();
        queryParams.put("limit", String.valueOf(limit));

        return RestAssuredHelper.get("/votes", headers, queryParams);
    }

    // Reset the API connection and clean up resources
    public void reset() {
        RestAssuredHelper.resetBaseURI();
    }
}