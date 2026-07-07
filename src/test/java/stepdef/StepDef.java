package stepdef;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDef {
	WebDriver driver=new ChromeDriver();
@Given("User is on Login Page")
    public void user_is_on_login_page() {
	
	driver.get("https://www.saucedemo.com/");
    }

    @When("User enters valid username and password")
    public void user_enters_valid_username_and_password() {
		 driver.findElement(By.id("user-name")).sendKeys("standard_user");
		 driver.findElement(By.id("password")).sendKeys("secret_sauce");
    }

    @Then("Login should be successful")
       public void login_should_be_successful() {
    	driver.findElement(By.id("login-button")).click();
       }



}
