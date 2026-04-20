package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FoodOrderPage {

    WebDriver driver;

    // Constructor
    public FoodOrderPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    By proceedOrderBtn = By.cssSelector("button[onclick='proceed_order(1);']");
    By loginPopupBtn  = By.cssSelector("div[onclick='javascript:login_pop();']");
    By emailField    = By.id("user_email1");
    By passwordField = By.id("user_pwd1");
    By loginBtn      = By.cssSelector("button[onclick='user_login();']");
    By categoryBtn   = By.cssSelector("li[cat_id='33']");

    // Actions
    public void clickProceedOrder() {
        driver.findElement(proceedOrderBtn).click();
    }

    public void openLoginPopup() {
        driver.findElement(loginPopupBtn).click();
    }

    public void enterEmail(String email) {
        driver.findElement(emailField).sendKeys(email);
    }

    public void enterPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    public void clickLogin() {
        driver.findElement(loginBtn).click();
    }

    public void selectCategory() {
        driver.findElement(categoryBtn).click();
    }
}
