package Helpers;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.util.Map;

public class RestAssuredHelper {

    // Send a GET request with headers only
    public static Response get(String url, Map<String, String> headers) {
        RequestSpecification request = RestAssured.given().headers(headers);
        Response response = request.get(url);
        return response;
    }

    // Send a GET request with headers and query parameters
    public static Response get(String url, Map<String, String> headers, Map<String, String> queryParams) {
        RequestSpecification request = RestAssured.given().headers(headers).queryParams(queryParams);
        Response response = request.get(url);
        return response;
    }

    // Send a POST request with headers and JSON body
    public static Response post(String url, Map<String, String> headers, Object body) {
        RequestSpecification request = RestAssured.given().headers(headers).contentType("application/json").body(body);
        Response response = request.post(url);
        return response;
    }

    // Set the base URL for all subsequent requests
    public static void setBaseURI(String baseURI) {
        RestAssured.baseURI = baseURI;
    }

    // Reset the RestAssured configuration and clean up resources
    public static void resetBaseURI() {
        RestAssured.reset();
    }
}