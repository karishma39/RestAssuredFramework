package utils;

import org.testng.annotations.DataProvider;

import java.io.IOException;
import java.util.List;
import java.util.Map;

public class DataProviderUtils {
    @DataProvider(name = "userData")
    public static Object[][] getUserData() throws IOException {
        List<Map<String, String>> records = CSVUtils.readCSVAsMap("testData/userData.csv");
        Object[][] data = new Object[records.size()][1];

        for (int i = 0; i < records.size(); i++) {
            data[i][0] = records.get(i);
        }

        return data;
    }

    /**
     * Generic TestNG DataProvider to read CSV file dynamically
     *
     * @param filePath relative path of CSV file (e.g., "testData/testData.csv")
     * @return Object[][] to be used in @Test(dataProvider = "name")
     * @throws IOException
     */
    public static Object[][] getDataFromCSV(String filePath) throws IOException {
        List<String[]> records = CSVUtils.readCSV(filePath);
        Object[][] data = new Object[records.size()][];

        for (int i = 0; i < records.size(); i++) {
            data[i] = records.get(i);
        }

        return data;
    }

    /**
     * Wraps DataProvider annotation to be used in test classes
     *
     * @param filePath CSV file path
     * @return Object[][] data for TestNG
     * @throws IOException
     */
    @DataProvider(name = "csvData")
    public static Object[][] csvDataProvider(String filePath) throws IOException {
        // Default CSV, can be changed per test class if needed
        return getDataFromCSV(filePath);
    }
}
