package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.time.LocalDate;
import java.time.LocalDateTime;


public class ExtentReportManager {
    private static ExtentReports extent;
    public static ExtentReports createInstance() {
        ExtentSparkReporter reporter =
                new ExtentSparkReporter("reports/extent-report"+ LocalDate.now() +".html");
        reporter.config().setDocumentTitle("API Automation Report");
        reporter.config().setReportName("PetStore API Tests");
        reporter.config().setTheme(Theme.DARK);

        extent = new ExtentReports();
        extent.attachReporter(reporter);
        extent.setSystemInfo("Tester", "Karishma Oberoi");
        extent.setSystemInfo("Environment", "QA");
        return extent;
    }

    public static ExtentReports getInstance() {
        return extent;
    }
}

