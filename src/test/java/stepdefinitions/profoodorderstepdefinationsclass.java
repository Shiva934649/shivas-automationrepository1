package stepdefinitions;

import io.cucumber.java.en.*;
import profoodorderbasepackage.profoodorderbaseclass;
import profoodorderpompageclass.profoodorderpompageclass;
import utils.ExcelReader;

public class profoodorderstepdefinationsclass {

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
    @And("user enters email {string}")
    public void user_enters_email(String emailKey) {
        String email = ExcelReader.getCellData("Sheet1", 1, 0);
        login.enterEmail(email);
    }
    @And("user enters password {string}")
    public void user_enters_password(String passwordKey) {
        String password = ExcelReader.getCellData("Sheet1", 1, 1);
        login.enterPassword(password);
    }
    @When("user clicks on login button")
    public void user_clicks_on_login_button() throws InterruptedException {
    login.clickLoginButton();
    Thread.sleep(9000);
    }
    @When("user should be click on category sucessfully")
    public void user_should_be_click_on_category_sucessfully() {
    login.clickcategoryBtn();
    }
    @When("user clicks on clickitem")
    public void user_clicks_on_clickitem() throws InterruptedException {
    login.clickitem();
    Thread.sleep(3000);
    }
    @Then("user clicks on clickadditem ")
    public void user_clicks_on_clickadditem() {
    login.clickaddbutton();
    
    
    
    
     
    }
}
        