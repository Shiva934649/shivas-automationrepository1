package profoodorderconvertmethodspackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class profoodorderconvertmethodsclass {
	
        WebDriver driver;
        public void launchbrowser () throws InterruptedException {
		driver = new ChromeDriver ();
		driver.manage().window().maximize();
		driver.get("https://www.food-order.net/index.php/web_orders/home/WUZNUlZO?uid=66fa54f5d8ecd");
		Thread.sleep(2000);
        }
		public void login() throws InterruptedException {
		driver.findElement(By.cssSelector("button[onclick='proceed_order(1);']")).click();
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("div[onclick='javascript:login_pop();']")).click();
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("input[id='user_email1']")).sendKeys("pradeep@grafterr.com");
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("input[id='user_pwd1']")).sendKeys("Shiva@123456");
		Thread.sleep(200);
		driver.findElement(By.cssSelector("button[onclick='user_login();']")).click();
		driver.findElement(By.cssSelector("li[cat_id='38']")).click();
		Thread.sleep(4000);
		driver.findElement(By.xpath("//*[@id=\"item_195_8\"]/div[1]/div[2]/div/h5")).click();
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("button[onclick='add_item();']")).click();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("button[id='payBtn']")).click();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("a[href='javascript:goto_preorder_Checkout()']")).click();
		}
		public static void main(String[] args) throws InterruptedException {
		profoodorderconvertmethodsclass test = new profoodorderconvertmethodsclass ();
		test.launchbrowser();
		test.login();
		}
		
		
		

		
	}


