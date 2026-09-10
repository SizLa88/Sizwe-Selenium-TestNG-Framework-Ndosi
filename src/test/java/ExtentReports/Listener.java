package ExtentReports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
<<<<<<< HEAD
import org.testng.*;

public class Listener implements ITestListener {

    private static final ExtentReports extent =
            ExtentReportManager.extentSetup();

    private static ExtentTest test;

    @Override
    public void onTestStart(ITestResult result) {

        test = extent.createTest(
                result.getMethod().getMethodName());

        test.info("Test Started");

    }

    @Override
    public void onTestSuccess(ITestResult result) {

        test.pass("Test Passed Successfully");

=======
import com.aventstack.extentreports.Status;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class Listener implements ITestListener {

    private static ExtentReports extent = new ExtentReports();
    private ExtentTest extentTest;

    @Override
    public void onTestStart(ITestResult result) {
        extentTest = extent.createTest(result.getMethod().getMethodName());
>>>>>>> origin/main
    }

    @Override
    public void onTestFailure(ITestResult result) {
<<<<<<< HEAD

        test.fail("Test Failed");

        test.fail(result.getThrowable());

    }

    @Override
    public void onTestSkipped(ITestResult result) {

        test.skip("Test Skipped");

    }

    @Override
    public void onFinish(ITestContext context) {

        extent.flush();

    }
}
=======
        extentTest.log(Status.FAIL, "Test case " + result.getMethod().getMethodName() + " has failed");
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        extentTest.log(Status.PASS, "Test case " + result.getMethod().getMethodName() + " has passed");
    }

    @Override
    public void onFinish(ITestContext result) {
        extent.flush();
    }

    public void onStart(ITestContext result) {
        extent = ExtentReportManager.extentSetup();
    }


}
>>>>>>> origin/main
