package profoodorderbasepackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class profoodorderbaseclass {

	public static WebDriver driver;
	public static void launchbrowser() throws InterruptedException {
	driver = new ChromeDriver ();
	driver.manage().window().maximize();
	driver.get("https://www.food-order.net/index.php/web_orders/home/WUZNUlZO?uid=66fa54f5d8ecd");
	Thread.sleep(4000);
	
	}

}
