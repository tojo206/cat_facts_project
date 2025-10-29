package tests;

import API.BreedsAPI;
import API.ImagesAPI;
import API.VotesAPI;
import Helpers.DataReader;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;

import java.util.List;
import java.util.Map;

public class BaseTest {
    // API instances for testing different endpoints
    protected BreedsAPI breedsAPI;
    protected ImagesAPI imagesAPI;
    protected VotesAPI votesAPI;

    @BeforeClass
    public void setUp() {
        // Initialize all API instances before running tests
        breedsAPI = new BreedsAPI();
        imagesAPI = new ImagesAPI();
        votesAPI = new VotesAPI();
    }

    @AfterClass
    public void tearDown() {
        // Clean up and reset all API instances after tests complete
        if (breedsAPI != null) {
            breedsAPI.reset();
        }
        if (imagesAPI != null) {
            imagesAPI.reset();
        }
        if (votesAPI != null) {
            votesAPI.reset();
        }
    }

    // Data Providers for CSV data
    @DataProvider(name = "breedTestData")
    public Object[][] getBreedTestData() {
        // Load breed test data from CSV file
        return getTestDataFromCSV("testdata/breed_data.csv");
    }

    @DataProvider(name = "imageTestData")
    public Object[][] getImageTestData() {
        // Load image test data from CSV file
        return getTestDataFromCSV("testdata/image_data.csv");
    }

    @DataProvider(name = "voteTestData")
    public Object[][] getVoteTestData() {
        // Load vote test data from CSV file
        return getTestDataFromCSV("testdata/vote_data.csv");
    }

    // Helper method to read test data from CSV files
    protected Object[][] getTestDataFromCSV(String csvFilePath) {
        try {
            // Read CSV data using the DataReader helper
            List<Map<String, String>> data = DataReader.readCSVFromResources(csvFilePath);
            Object[][] testData = new Object[data.size()][];

            // Convert each row of CSV data to test parameters
            for (int i = 0; i < data.size(); i++) {
                Map<String, String> row = data.get(i);
                testData[i] = new Object[]{
                    row.get("test_id"),
                    row.get("limit"),
                    row.getOrDefault("breed_id", ""),
                    row.get("expected_status"),
                    row.get("description"),
                    row.get("test_type")
                };
            }

            return testData;
        } catch (Exception e) {
            // Return empty array if there's an error reading the file
            System.err.println("Error reading test data from CSV: " + csvFilePath);
            return new Object[0][];
        }
    }
}