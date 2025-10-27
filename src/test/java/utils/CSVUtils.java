package utils;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.*;

public class CSVUtils {

    public static List<Map<String, String>> readCSVAsMap(String filePath) throws IOException {
        List<Map<String, String>> recordsList = new ArrayList<>();
        String absolutePath = Paths.get("").toAbsolutePath().toString() + "/" + filePath;

        try (Reader reader = new FileReader(absolutePath);
             CSVParser csvParser = new CSVParser(reader, CSVFormat.DEFAULT.withFirstRecordAsHeader())) {

            for (CSVRecord csvRecord : csvParser) {
                Map<String, String> rowMap = new HashMap<>();
                csvRecord.toMap().forEach(rowMap::put);
                recordsList.add(rowMap);
            }
        }

        return recordsList;
    }
    /**
     * Reads CSV file from given relative path and returns list of String arrays (each row = array)
     * Automatically works for any number of columns
     *
     * @param filePath relative path of CSV file (e.g., "testData/testData.csv")
     * @return List<String[]> list of rows
     * @throws IOException
     */
    public static List<String[]> readCSV(String filePath) throws IOException {
        List<String[]> recordsList = new ArrayList<>();

        // Absolute path
        String absolutePath = Paths.get("").toAbsolutePath().toString() + "/" + filePath;

        try (Reader reader = new FileReader(absolutePath);
             CSVParser csvParser = new CSVParser(reader, CSVFormat.DEFAULT.withFirstRecordAsHeader())) {

            for (CSVRecord csvRecord : csvParser) {
                int size = csvRecord.size();
                String[] row = new String[size];

                for (int i = 0; i < size; i++) {
                    row[i] = csvRecord.get(i);
                }

                recordsList.add(row);
            }
        }

        return recordsList;
    }

    /**
     * Reads CSV file and returns header dynamically
     */
    public static String[] getCSVHeaders(String filePath) throws IOException {
        String absolutePath = Paths.get("").toAbsolutePath().toString() + "/" + filePath;

        try (Reader reader = new FileReader(absolutePath);
             CSVParser csvParser = new CSVParser(reader, CSVFormat.DEFAULT.withFirstRecordAsHeader())) {
            return csvParser.getHeaderMap().keySet().toArray(new String[0]);
        }
    }
}
