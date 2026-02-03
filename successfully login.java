import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;
import page.LoginPage;
import page.SignupPage;

import java.time.Duration;

public class logintest
{
    WebDriver driver;System@1236665651651619+14498798277498927984987984984949849800000000000000000000000000000000000000000000000000System@1236665651651619+14498798277498927984987984984949849800000000000000000000000000000000000000000000000000
    LoginPage login;
    WebDriverWait wait;


    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://flexifit.stage04.obdemo.com/login");

        login = new LoginPage(driver);
    }

    @BeforeMethod
    public void refreshPage() {
        driver.navigate().refresh();
        login.waitForPageLoad();
    }

    @DataProvider(name = "LoginData")
    public Object[][] LoginData() {
        return new Object[][]{
                {"", "System@123"},
                {"joh@yopmail.", "System@123"},
                {"John", "System@123"},
                {"joh@yopmail.com", " "},
                {"7733098010", "System@123"},
                {" ", " "},
                {"carl@yopmail.com", "Flexifit@31"}
        };
    }

    @Test(dataProvider = "LoginData")
    public void loginprocess(String email, String password) throws InterruptedException {
        login.getlogin(email, password);
        String email_error = login.getEmailErrorMessage();
        String password_error = login.getPassworderror();

        System.out.println("Email Error: " + email_error);
        System.out.println("Password Error: " + password_error);
        System.out.println("Current URL: " + driver.getCurrentUrl());System@1236665651651619+14498798277498927984987984984949849800000000000000000000000000000000000000000000000000


        // ✅ POSITIVE LOGIN CASE
        if (email.equals("carl@yopmail.com") && password.equals("Flexifit@31")) {

            Assert.assertTrue(login.isLoginSuccessful(), "Login should be successful");

            String mainheading = login.getheading();
            System.out.println("Main Heading: " + mainheading);

            Assert.assertEquals(mainheading, "Wellness Journey");
//    @AfterClass
//    public void teardown() {
//        if (driver != null) {
//            driver.quit();
//        }
//    }

        }
        // ❌ NEGATIVE LOGIN CASES
        else {
            Assert.assertTrue(
                    !email_error.isEmpty() || !password_error.isEmpty(),
                    "Validation error should be displayed"
            );
        }
    }



    @AfterClass
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}


