# Cat API Testing Framework

A simple and reliable API testing framework built to test TheCatAPI endpoints. This framework uses data-driven testing approach with CSV files to run both positive and negative test cases.

## What This Framework Does

This framework automatically tests the Cat API to make sure it's working correctly. It sends requests to different endpoints (breeds, images, and votes) and checks if the responses are what we expect them to be. Instead of writing separate tests for each scenario, we use CSV files to feed test data, making it easy to add new test cases without touching the code.

## The Idea Behind It

Testing APIs manually is time-consuming and error-prone. This framework solves that problem by:

1. **Automating repetitive tests** - No more manual API testing
2. **Using real data** - Test cases are stored in easy-to-edit CSV files
3. **Clear structure** - Anyone can understand what tests are running and why
4. **Good reporting** - Test results are presented in a readable format

The framework is designed to be simple enough that anyone on the team can add new tests or understand what's being tested.

## How It Works

### Test Structure
The framework has three main parts:

1. **API Classes** - These handle the actual HTTP requests to the Cat API
   - `BreedsAPI.java` - Gets cat breed information
   - `ImagesAPI.java` - Searches for cat images
   - `VotesAPI.java` - Creates and retrieves votes

2. **Helper Classes** - These support the testing process
   - `RestAssuredHelper.java` - A wrapper around HTTP requests
   - `DataReader.java` - Reads test data from CSV files
   - `SchemaValidator.java` - Makes sure API responses match expected structure

3. **Test Classes** - These contain the actual test logic
   - `CatAPITests.java` - Main test class with data-driven test methods

### Data-Driven Testing
Instead of hardcoding test values, we use CSV files stored in `src/test/resources/testdata/`:

- `breed_data.csv` - Test cases for breed endpoints
- `image_data.csv` - Test cases for image search endpoints
- `vote_data.csv` - Test cases for voting endpoints

Each CSV file contains test scenarios with columns like:
- `test_id` - Unique identifier for the test
- `limit` - Number of results to request
- `expected_status` - HTTP status code we expect
- `description` - What the test is supposed to do
- `test_type` - Whether it's a positive or negative test

### Test Flow
1. TestNG reads the CSV files through data providers
2. Each row in the CSV becomes a separate test case
3. The framework makes API calls with the provided parameters
4. Responses are validated against expected results
5. Results are logged and included in reports

## Current Issues and Limitations

### Authentication Problems
The main issue we're facing is with the Votes API authentication. The API key we have works fine for breeds and images endpoints, but returns 401 errors for voting operations. This means:

- We can't fully test vote creation (POST requests)
- All vote-related tests expect 401 errors
- The API key might not have the right permissions for voting

This is a limitation on the API side, not the framework. We've documented this in our test data by expecting 401 errors for all vote operations.

### Other Limitations
- **No test environment isolation** - All tests run against the same API
- **Limited error scenarios** - We can't test all possible error conditions
- **Dependency on external API** - If the Cat API is down, tests fail

## Tools and Technologies Used

### Core Framework
- **Java 24** - Programming language
- **Maven** - Build and dependency management
- **TestNG** - Testing framework that runs our tests
- **Rest-Assured** - Library for making HTTP requests and validating responses

### Data and Configuration
- **OpenCSV** - Reads CSV test data files
- **Dotenv** - Manages environment variables (API keys, base URLs)
- **Jackson** - Handles JSON parsing

### Validation and Reporting
- **NetworkNT JSON Schema Validator** - Validates API response structure
- **Allure** - Creates detailed test reports with charts and screenshots
- **Maven Surefire Plugin** - Runs tests and generates basic reports

## Setting Up and Running Tests

### Prerequisites
- Java 24 or higher installed
- Maven 3.6.0 or higher installed
- An IDE like IntelliJ or Eclipse (optional but helpful)

### Quick Start

1. **Get the code**
   ```bash
   git clone <repository-url>
   cd catFacts
   ```

2. **Install dependencies**
   ```bash
   mvn clean install
   ```

3. **Set up environment variables**
   Create a `.env` file in the project root with:
   ```
   BASE_URL=https://api.thecatapi.com/v1
   API_KEY=your_api_key_here
   ```

4. **Run all tests**
   ```bash
   mvn test
   ```

5. **View test reports**
   ```bash
   allure serve target/allure-results
   ```

### Running Specific Tests
```bash
# Run only breed tests
mvn test -Dtest=CatAPITests#testBreedsWithData

# Run only image tests
mvn test -Dtest=CatAPITests#testImagesWithData

# Run only vote tests
mvn test -Dtest=CatAPITests#testVotesWithData
```

## Understanding Test Results

### Success Criteria
A test passes when:
- The API returns the expected HTTP status code
- The response structure matches our JSON schema
- Required fields are present in the response
- No unexpected errors occur

### Failure Types
- **Status code mismatches** - API returned different status than expected
- **Schema validation failures** - Response structure doesn't match expected format
- **Missing fields** - Required data is not present in response
- **Network errors** - Connection issues or API downtime

### Allure Reports
After running tests, generate an Allure report to see:
- Test execution timeline
- Pass/fail statistics
- Detailed test logs
- Request/response examples
- Error screenshots and stack traces

## Adding New Tests

### Adding Test Cases
1. Open the relevant CSV file in `src/test/resources/testdata/`
2. Add a new row with your test parameters
3. Fill in all required columns (test_id, expected_status, description, test_type)
4. Run the tests - your new case will be included automatically

### Adding New Endpoints
1. Create a new API class in the `API` package
2. Add methods that return Response objects
3. Include proper error handling and authentication
4. Add corresponding test methods in `CatAPITests.java`
5. Create test data CSV files for your new endpoints


### Common Problems

**Tests won't run**
- Check Java version (needs 24+)
- Make sure Maven is installed correctly
- Verify all dependencies downloaded successfully

**Authentication errors**
- Check your API key in the .env file
- Make sure the API key has the right permissions
- Verify the BASE_URL is correct

**CSV reading errors**
- Check that CSV files exist in the right location
- Make sure CSV files have the correct headers
- Verify there are no formatting errors in the CSV

**Schema validation failures**
- The API might have changed its response format
- Update the JSON schema files in the resources folder
- Check if new fields were added to the API response

This framework is designed to be straightforward and maintainable. If you can use CSV files and understand basic API concepts, you can contribute to and extend this testing setup.