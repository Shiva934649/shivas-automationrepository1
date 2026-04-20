package profoodorderstepdefinationspackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.*;
import profoodorderbasepackage.profoodorderbaseclass;
import profoodorderpompageclass.profoodorderpompageclass;

public class STEPDEFINATIONSCLASS {

    profoodorderpompageclass login;
    @Given("user launches the food order application")
    public void user_launches_the_food_order_application() throws InterruptedException {
    profoodorderbaseclass.launchbrowser();
    login = new profoodorderpompageclass(profoodorderbaseclass.driver);
    }
    @When("user clicks on browse menu")
    public void user_clicks_on_browse_menu() {
    login.clickBrowseMenu();
    }

    @When("user clicks on login")
    public void user_clicks_on_login() {
    login.loginBtn();
    }

    @When("user enters email {string}")
    public void user_enters_email (String email) {
    login.enterEmail(email);
    }

    @When("user enters password {string}")
    public void user_enters_password (String password) {
    login.enterPassword(password);
    }

    @When("user clicks on login button")
    public void user_clicks_on_login_button() throws InterruptedException {
    login.clickLoginButton();
    Thread.sleep(9000);
    }

   @When("user clicks on category")
    public void user_clicks_on_category() {
    login.clickcategoryBtn();  
    }
   @When("user clicks on clickitem")
   public void user_clicks_on_clickitem() {
   login.clickitem();
   }
   @Then("user clicks on additem")
   public void user_click_on_additem() {
   login.clickaddbutton();
   }
   @When("user clicks on paybutton")
   public void user_clicks_on_paybutton() {
   login.clickpaybutton();
   }
   @When("user clicks on checkout")
   public void user_clicks_on_checkout() {
   login.clickcheckoutbutton();
   }
   @When("user clicks on finalpay")
   public void user_clicks_on_finalpay() {
   login.clickfinalPaybutton();
   }
   @When("user clicks on backtohome")
   public void user_clicks_on_backtohome() {
   login.clickbacktohomebutton();
   }
   @Then("itemprice should be display correctly")
   public void itemprise_should_be_display_correctly() {
   login.checkitemprise();
   }
   @Then("error message should be displayed")
   public void error_message_should_be_displayed() {
   login.validateLoginErrorDisplayed();
   }
   @When("user clicks on deliveryservice")
   public void user_clicks_on_deliveryservice() {
   login.clickdeliveryservice();
   }
   @When("user enters postcode{string}")
   public void user_enters_postcode(String post) {
   login.enterposcode(post);
   }
   @When("user clicks on proceedbutton")
   public void user_clicks_on_proceedbutton() {
   login.clickproceedbutton();
   }
  
   
   }

