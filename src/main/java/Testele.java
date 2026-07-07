import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Testele {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://practice.expandtesting.com/dropdown");
		Select s=new Select(driver.findElement(By.id("dropdown")));
		s.selectByVisibleText("Option 1");
		Select s2=new Select(driver.findElement(By.id("elementsPerPageSelect")));
		s2.selectByVisibleText("20");
		Select s3=new Select(driver.findElement(By.id("country")));
		s3.selectByVisibleText("India");
	}

}
