package exceltests;

import org.testng.Assert;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import profoodorderbasepackage.profoodorderbaseclass;
import profoodorderpompageclass.profoodorderpompageclass;
import utils.ExcelReader;
import utils.ExtentManager;

public class LoginExcelTest {

    ExtentReports extent;
    ExtentTest test;

    @BeforeSuite
    public void setupReport() {
        extent = ExtentManager.getInstance();
    }

    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {
        return ExcelReader.getData("Sheet1");
    }

    @Test(dataProvider = "loginData")
    public void loginTest(String email, String password, String expectedResult)
            throws InterruptedException {

        test = extent.createTest("Login Test - " + email);

        profoodorderbaseclass.launchbrowser();

        profoodorderpompageclass login =
                new profoodorderpompageclass(
                        profoodorderbaseclass.driver);

        login.clickBrowseMenu();
        login.loginBtn();
        login.enterEmail(email);
        login.enterPassword(password);
        login.clickLoginButton();

        if (expectedResult.equalsIgnoreCase("valid")) {

            if (login.isLoginSuccessful()) {
                test.log(Status.PASS, "Login successful for: " + email);
                Assert.assertTrue(true);
            } else {
                test.log(Status.FAIL, "Login failed for valid user: " + email);
                Assert.fail("Login should be successful but failed");
            }

        } else {

            if (login.isLoginErrorDisplayed()) {
                test.log(Status.PASS, "Error displayed for invalid user: " + email);
                Assert.assertTrue(true);
            } else {
                test.log(Status.FAIL, "No error shown for invalid user: " + email);
                Assert.fail("Error message should appear for invalid login");
            }
        }

        profoodorderbaseclass.driver.quit();
    }

    @AfterSuite
    public void flushReport() {
        extent.flush();
    }
}
