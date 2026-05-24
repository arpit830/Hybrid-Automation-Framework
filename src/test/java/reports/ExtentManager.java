package reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    private static ExtentReports extent;

    public static ExtentReports getInstance() {

        if (extent == null) {

            // Report path
            ExtentSparkReporter spark =
                    new ExtentSparkReporter(
                            "target/reports/ExtentReport.html");

            spark.config().setReportName(
                    "Automation Test Report");

            spark.config().setDocumentTitle(
                    "Selenium Cucumber Framework");

            extent = new ExtentReports();

            extent.attachReporter(spark);

            extent.setSystemInfo("Tester", "Arpit Kumar");

            extent.setSystemInfo("Framework",
                    "Selenium + Cucumber");

            extent.setSystemInfo("Environment", "QA");
        }

        return extent;
    }
}