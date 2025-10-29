package Helpers;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.networknt.schema.JsonSchema;
import com.networknt.schema.JsonSchemaFactory;
import com.networknt.schema.SpecVersion;
import com.networknt.schema.ValidationMessage;
import io.restassured.response.Response;
import java.io.InputStream;
import java.util.Set;

public class SchemaValidator {
    // JSON object mapper for parsing API responses
    private static final ObjectMapper objectMapper = new ObjectMapper();

    // Validate API response against a JSON schema
    public static boolean validateResponse(Response response, String schemaPath) {
        try {
            // Load the JSON schema from resources folder
            InputStream schemaStream = SchemaValidator.class.getClassLoader()
                .getResourceAsStream(schemaPath);

            // Create schema factory using JSON Schema draft 7
            JsonSchemaFactory schemaFactory = JsonSchemaFactory.getInstance(SpecVersion.VersionFlag.V7);
            JsonSchema schema = schemaFactory.getSchema(schemaStream);

            // Parse the API response body as JSON
            JsonNode jsonResponse = objectMapper.readTree(response.getBody().asString());

            // Validate the response against the schema
            Set<ValidationMessage> validationMessages = schema.validate(jsonResponse);

            // Check if there are any validation errors
            if (!validationMessages.isEmpty()) {
                System.err.println("Schema validation failed:");
                for (ValidationMessage message : validationMessages) {
                    System.err.println("- " + message.getMessage());
                }
                return false;
            }

            return true; // Validation passed
        } catch (Exception e) {
            // Handle any errors during validation process
            System.err.println("Error during schema validation: " + e.getMessage());
            return false;
        }
    }

    // Assert that the response matches the schema, throw error if it doesn't
    public static void assertSchemaValid(Response response, String schemaPath, String message) {
        boolean isValid = validateResponse(response, schemaPath);
        if (!isValid) {
            throw new AssertionError(message + " - Schema validation failed");
        }
    }
}