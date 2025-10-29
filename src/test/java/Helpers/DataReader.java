package Helpers;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvValidationException;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.*;

public class DataReader {

    // Read CSV data from resources folder and return as list of maps
    public static List<Map<String, String>> readCSVFromResources(String filePath) {
        List<Map<String, String>> data = new ArrayList<>();

        try {
            // Load the CSV file from resources
            InputStream inputStream = DataReader.class.getClassLoader().getResourceAsStream(filePath);
            if (inputStream == null) {
                throw new RuntimeException("Resource file not found: " + filePath);
            }

            // Read CSV data using OpenCSV library
            try (CSVReader reader = new CSVReader(new InputStreamReader(inputStream))) {
                // Read the header row first
                String[] headers = reader.readNext();
                if (headers == null) {
                    return data; // Return empty list if file is empty
                }

                // Read each data row and create a map with header-value pairs
                String[] row;
                while ((row = reader.readNext()) != null) {
                    Map<String, String> rowData = new HashMap<>();
                    for (int i = 0; i < headers.length && i < row.length; i++) {
                        rowData.put(headers[i], row[i]);
                    }
                    data.add(rowData);
                }
            }

        } catch (IOException e) {
            // Handle file reading errors
            System.err.println("Error reading CSV resource: " + filePath);
        } catch (CsvValidationException e) {
            // Handle CSV format errors
            System.err.println("CSV validation error in resource: " + filePath);
        }

        return data;
    }
}