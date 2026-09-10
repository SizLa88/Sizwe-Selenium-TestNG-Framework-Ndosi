package ExtentReports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager {
<<<<<<< HEAD

    private static ExtentReports extentReports;

    public static ExtentReports extentSetup() {

        if (extentReports == null) {

            String reportPath = System.getProperty("user.dir") + "/Reports/AutomationReport.html";

            ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);

            sparkReporter.config().setDocumentTitle("Automation Test Report");
            sparkReporter.config().setReportName("Selenium Framework Report");

            extentReports = new ExtentReports();
            extentReports.attachReporter(sparkReporter);

            extentReports.setSystemInfo(
                    "OS",
                    System.getProperty("os.name"));

            extentReports.setSystemInfo(
                    "User",
                    System.getProperty("user.name"));

            extentReports.setSystemInfo(
                    "Java Version",
                    System.getProperty("java.version"));
        }

        return extentReports;
    }
=======
    static String reportDir = System.getProperty("user.dir") + "/target/Report/Ndosi Test Report.html";

    private static ExtentReports extentReports;
    private static ExtentSparkReporter extentSparkReporter;

    public static ExtentReports extentSetup() {
        extentReports = new ExtentReports();
        extentSparkReporter = new ExtentSparkReporter(reportDir);
        extentReports.attachReporter(extentSparkReporter);

        extentSparkReporter.config().setDocumentTitle("Extent Report");
        extentSparkReporter.config().setReportName("Ndosi Test Report");
        extentReports.setSystemInfo("OS", System.getProperty("os.name"));
        extentReports.setSystemInfo("Execution Machine", System.getProperty("user.name"));

        return extentReports;
    }

>>>>>>> origin/main
}
