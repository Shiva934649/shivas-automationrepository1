package profoodordertestngpackage;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import profoodorderbasepackage.profoodorderbaseclass;
import profoodorderpompageclass.profoodorderpompageclass;

@Test
public class profoodordertestngclass {

    @BeforeMethod
    public void setup() throws InterruptedException {
     profoodorderbaseclass.launchbrowser();  
    }
    public void logintest() throws InterruptedException {
    profoodorderpompageclass login = new profoodorderpompageclass(profoodorderbaseclass.driver);
    login.clickBrowseMenu();
    login.loginBtn();
    login.enterEmail("pradeep@grafterr.com");
    login.enterPassword("Shiva@123456");
    login.clickLoginButton();
    login.clickcategoryBtn();
    login.clickitem();
    login.clickaddbutton();
    login.clickpaybutton();
    Thread.sleep(3000);
    login.checkitemprise();
    login.clickcheckoutbutton();
    Thread.sleep(3000);
    login.clickfinalPaybutton();
    login.clickbacktohomebutton();
    login.validateLoginErrorDisplayed();
    login.clickdeliveryservice();
    login.enterposcode("EH6 6AX");
    login.clickproceedbutton();
    
    }
    @AfterMethod
    public void tearDown() {
   
    }
}
