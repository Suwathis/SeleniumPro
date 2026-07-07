import java.time.Duration;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SeleniumTesting {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/automation-practice-form/");
		driver.findElement(By.xpath("//input[@id='firstName']")).sendKeys("Swathi");
		driver.findElement(By.xpath("//input[@id='lastName']")).sendKeys("s");
		driver.findElement(By.id("userEmail")).sendKeys("swathi@gmail.com");
		
		
		WebElement maleLabel = driver.findElement(By.xpath("//label[text()='Male']"));
		WebElement f = driver.findElement(By.xpath("//label[text()='Female']"));
		WebElement o = driver.findElement(By.xpath("//label[text()='Other']"));

		String gender="male";
		if(gender.equals("male")) {
			maleLabel.click();
			
		}
		if(gender.equals("female")) {
			
			f.click();
		}else if(gender.equals("others")){
			o.click();
			
		}
		
		driver.findElement(By.id("userNumber")).sendKeys("5676876543");
		
		String date="02-11-2004";
		WebElement d=driver.findElement(By.id("dateOfBirthInput"));
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].value='"+date+"';", d);
		
		WebElement k=driver.findElement(By.className("subjects-auto-complete__input"));
		k.sendKeys("Maths");
		k.sendKeys(Keys.ENTER);
		
		WebElement sports = driver.findElement(By.xpath("//label[text()='Sports']"));
		WebElement reading = driver.findElement(By.xpath("//label[text()='Reading']"));
		WebElement music = driver.findElement(By.xpath("//label[text()='Music']"));
		String hobbie="Music";
		if(hobbie.equals("Sports")) {
			sports.click();
			
		}
		if(hobbie.equals("Reading")) {
			
			reading.click();
		}else if(hobbie.equals("Music")){
			music.click();
			
		}
		driver.findElement(By.id("currentAddress")).sendKeys("kodairoad");
		



		
		
	   
	}

}
