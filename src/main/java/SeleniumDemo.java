import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
public class SeleniumDemo {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		 driver.get("https://www.saucedemo.com/");
		 driver.findElement(By.id("user-name")).sendKeys("standard_user");
		 driver.findElement(By.id("password")).sendKeys("secret_sauce");
		 driver.findElement(By.id("login-button")).click();
		 //Alert a=driver.switchTo().alert();
		 //a.accept();
		 driver.findElement(By.id("item_4_img_link")).click();
		 driver.findElement(By.id("add-to-cart")).click();
		 driver.findElement(By.className("shopping_cart_link")).click();
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		 WebElement checkoutBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("checkout")));
		 checkoutBtn.click();

		 
		 
		 
		 driver.findElement(By.id("first-name")).sendKeys("swathi");
		 driver.findElement(By.id("last-name")).sendKeys("s");
		 driver.findElement(By.id("postal-code")).sendKeys("624-202");
		 
		 driver.findElement(By.id("continue")).click();
		 
		 driver.findElement(By.id("finish")).click();
		 
		 
		 
		 //System.out.println(driver.findElement(By.className("shopping_cart_link")).getText());
		 //driver.findElement(By.xpath("//button[text()='Remove']")).click();
		 //driver.findElement(By.id("back-to-products")).click();
		 //System.out.println(driver.findElement(By.className("shopping_cart_link")).getText());
		 
	}

}
