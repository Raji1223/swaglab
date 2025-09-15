package swaglabpackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Swaglab {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\raji\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/v1/");
		driver.manage().window().maximize();
		WebElement username=driver.findElement(By.id("user-name"));
		username.sendKeys("standard_user");
		WebElement password=driver.findElement(By.id("password"));
		password.sendKeys("secret_sauce");
		WebElement login=driver.findElement(By.id("login-button"));
		Thread.sleep(2000);
		login.click();
		WebElement addtocart=driver.findElement(By.xpath("//*[@id=\"inventory_container\"]/div/div[1]/div[3]/button"));
		Thread.sleep(1000);
		addtocart.click();
		WebElement carticon=driver.findElement(By.xpath("//*[@id=\"shopping_cart_container\"]/a/span"));
		Thread.sleep(2000);
		carticon.click();
		WebElement checkout=driver.findElement(By.xpath("//*[@id=\"cart_contents_container\"]/div/div[2]/a[2]"));
		Thread.sleep(2000);
		checkout.click();
		WebElement firstname=driver.findElement(By.id("first-name"));
		firstname.sendKeys("Raji");
		WebElement lastname=driver.findElement(By.id("last-name"));
		lastname.sendKeys("Koshy");
		WebElement pincode=driver.findElement(By.id("postal-code"));
		pincode.sendKeys("691551");
		WebElement continue1=driver.findElement(By.xpath("//*[@id=\"checkout_info_container\"]/div/form/div[2]/input"));
		Thread.sleep(2000);
		continue1.click();
		WebElement finish=driver.findElement(By.xpath("//*[@id=\"checkout_summary_container\"]/div/div[2]/div[8]/a[2]"));
		Thread.sleep(2000);
		finish.click();

		Thread.sleep(2000);

		driver.close();
		System.out.print("sucessfully completed");
	}
	

}
