package profoodorderpompageclass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class profoodorderpompageclass {

    WebDriver driver;
    WebDriverWait wait;

    public profoodorderpompageclass(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    By browseMenuBtn           = By.cssSelector("button[onclick='proceed_order(1);']");
    By loginBtn                = By.cssSelector("div[onclick='javascript:login_pop();']");
    By emailInput              = By.id("user_email1");
    By passwordInput           = By.id("user_pwd1");
    By loginSubmitBtn          = By.cssSelector("button[onclick='user_login();']");
    By clickcategoryBtn        = By.xpath("//li[@cat_id='38']\r\n"+ "");
    By clickitem               = By.xpath("//*[@id=\"item_195_8\"]/div[1]/div[2]/div/h5");
    By clickaddbutton          = By.xpath("//button[starts-with(normalize-space(),'Add for')]");
    By clickpaybutton          = By.cssSelector("button[id='payBtn']");
    By checkitemprise          = By.xpath("//*[@id=\"collapseOne\"]/div/div[1]/div/div[1]/div[1]/div/div/p");
    By clickcheckoutbutton     = By.xpath("//*[@id=\"check_advcane_text\"]/h3");
    By clickfinalPaybutton     = By.xpath("//*[@id=\"final_pay\"]/div");
    By clickbacktohomebutton   = By.cssSelector("button[onclick='close_modal_popup()']");           
    By loginErrorMsg           = By.cssSelector("button[data-id='2']");
    By clickdeliveryservice    = By.cssSelector("button[id='delivery_btn']");
    By enterposcode            = By.cssSelector("input[id='postcode']");
    By clickproceedbutton      = By.cssSelector("button[onclick='proceed_order(0);']");
    		
    public void clickBrowseMenu() {
    wait.until(ExpectedConditions.elementToBeClickable(browseMenuBtn)).click();
    }

    public void loginBtn() {
    wait.until(ExpectedConditions.elementToBeClickable(loginBtn)).click();
    }

    public void enterEmail(String email) {
    WebElement emailField =
    wait.until(ExpectedConditions.visibilityOfElementLocated(emailInput));
    emailField.clear();
    emailField.sendKeys(email);
    }

    public void enterPassword(String password) {
    WebElement passwordField =
    wait.until(ExpectedConditions.visibilityOfElementLocated(passwordInput));
    passwordField.clear();
    passwordField.sendKeys(password);
    }

    public void clickLoginButton() throws InterruptedException {
    wait.until(ExpectedConditions.elementToBeClickable(loginSubmitBtn)).click();
    Thread.sleep(9000);
    wait.until(ExpectedConditions.visibilityOfElementLocated(clickcategoryBtn));
    }
    
    public void clickcategoryBtn() {
    wait.until(ExpectedConditions.visibilityOfElementLocated(clickcategoryBtn));
    wait.until(ExpectedConditions.elementToBeClickable(clickcategoryBtn)).click();
    }
    public void clickitem () {
    wait.until(ExpectedConditions.visibilityOfElementLocated(clickitem));
    wait.until(ExpectedConditions.elementToBeClickable(clickitem)).click();
    }
    public void clickaddbutton () {
    wait.until(ExpectedConditions.visibilityOfElementLocated(clickaddbutton));
    wait.until(ExpectedConditions.elementToBeClickable(clickaddbutton)).click();
    }
    public void clickpaybutton() {
    wait.until(ExpectedConditions.visibilityOfElementLocated(clickpaybutton));
    wait.until(ExpectedConditions.elementToBeClickable(clickpaybutton)).click();
    }
    public void checkitemprise() {
    wait.until(ExpectedConditions.visibilityOfElementLocated(checkitemprise));
    boolean isitempriseDisplayed = driver.findElement(checkitemprise).getText().contains("35");
    Assert.assertTrue(isitempriseDisplayed, "itemprise not displayed");
    }
    public void clickcheckoutbutton() {
    wait.until(ExpectedConditions.visibilityOfElementLocated(clickcheckoutbutton));
    wait.until(ExpectedConditions.elementToBeClickable(clickcheckoutbutton)).click();
    }
    public void clickfinalPaybutton() {
    wait.until(ExpectedConditions.visibilityOfElementLocated(clickfinalPaybutton));
    wait.until(ExpectedConditions.elementToBeClickable(clickfinalPaybutton)).click();
    }
    public void clickbacktohomebutton() {
    wait.until(ExpectedConditions.visibilityOfElementLocated(clickbacktohomebutton));
    wait.until(ExpectedConditions.elementToBeClickable(clickbacktohomebutton)).click();;
    }
    public void validateLoginErrorDisplayed() {
    wait.until(ExpectedConditions.visibilityOfElementLocated(loginErrorMsg));
    boolean isErrorDisplayed = driver.findElement(loginErrorMsg).isDisplayed();
    Assert.assertTrue(isErrorDisplayed, "Error message is not displayed for login");
    }
    public void clickdeliveryservice () {
    wait.until(ExpectedConditions.elementToBeClickable(clickdeliveryservice)).click();;
    }
    public void enterposcode (String post) {
    WebElement postcodinupt = wait.until(ExpectedConditions.visibilityOfElementLocated(enterposcode));
    postcodinupt.clear();
    postcodinupt.sendKeys(post);
    }
    public void clickproceedbutton () {
    wait.until(ExpectedConditions.elementToBeClickable(clickproceedbutton)).click();
    }
    public boolean isLoginSuccessful() {
        return driver.getCurrentUrl().contains("dashboard");
    }

    public boolean isLoginErrorDisplayed() {
        return driver.getPageSource().contains("Invalid");
    }

    	
    
    	 
    
  
      

   
   
   
   
   
   
   
   
    }

