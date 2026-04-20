package utils;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    private static ExtentReports extent;

    public static ExtentReports getInstance() {

        if (extent == null) {

            String timeStamp = new SimpleDateFormat("dd-MM-yyyy_HH-mm-ss")
                    .format(new Date());

            String reportFolder = System.getProperty("user.dir") + "/reports";
            new File(reportFolder).mkdirs();   // ensures folder is created

            String reportPath = reportFolder + "/LoginReport_" + timeStamp + ".html";

            ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
            spark.config().setReportName("Login Automation Report");
            spark.config().setDocumentTitle("Login Test Results");

            extent = new ExtentReports();
            extent.attachReporter(spark);

            System.out.println("Extent Report Path: " + reportPath);
        }

        return extent;
    }
}
