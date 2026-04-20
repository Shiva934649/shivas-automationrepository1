package profoodorderleanercodepackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class profoodorderleanercodeclass {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver ();
	driver.manage().window().maximize();
	driver.get("https://www.food-order.net/index.php/web_orders/home/WUZNUlZO?uid=66fa54f5d8ecd");
	Thread.sleep(2000);
	driver.findElement(By.cssSelector("button[onclick='proceed_order(1);']")).click();
	Thread.sleep(2000);
	driver.findElement(By.cssSelector("div[onclick='javascript:login_pop();']")).click();
	Thread.sleep(2000);
	driver.findElement(By.cssSelector("input[id='user_email1']")).sendKeys("pradeep@grafterr.com");
	Thread.sleep(2000);
	driver.findElement(By.cssSelector("input[id='user_pwd1']")).sendKeys("Shiva@123456");
	Thread.sleep(200);
	driver.findElement(By.cssSelector("button[onclick='user_login();']")).click();
	Thread.sleep(2000) ;
	driver.findElement(By.cssSelector("li[cat_id='33']")).click();
	Thread.sleep(2000);
	}
}