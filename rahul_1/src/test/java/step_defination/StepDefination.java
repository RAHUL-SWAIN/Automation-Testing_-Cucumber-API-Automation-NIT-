package step_defination;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefination {
	WebDriver driver;
	
	static By s_bar = By.id("twotabsearchtextbox");
	static By s_Icon = By.id("nav-search-submit-button");
	
	static By mobile = By.xpath("//a[text()='Mobiles']");
	static By sell = By.xpath("//a[text()='Sell']");
	
	@Given("launch the  application")
	public void launch_the_application() {
	   System.setProperty("webdriver.chrome.driver", "E:\\Selenium Drivers\\Lateat version\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	   driver = new ChromeDriver();
	   driver.get("https://amazon.in/");
	   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	   driver.manage().window().maximize();
	}

	@When("user enters username and password")
	public void user_enters_username_and_password() throws InterruptedException {
	    driver.findElement(By.id("username")).sendKeys("asdc@gamil.com");
	    Thread.sleep(2000);
	    driver.findElement(By.id("password")).sendKeys("hwdwdhwh");
	    Thread.sleep(2000);
	}

	@Then("clicks the salesforce login button")
	public void clicks_the_salesforce_login_button() {
	   driver.findElement(By.id("Login")).click();
	}

//amazon search code
	
	@When("Enter the data in Search bar")
	public void enter_the_data_in_search_bar() throws InterruptedException {
	   driver.findElement(s_bar).sendKeys("i phone 16 pro");	
	   Thread.sleep(2000);
	   }

	@Then("click on Serch button in amazon")
	public void click_on_serch_button_in_amazon() throws InterruptedException {
	   driver.findElement(s_Icon).click();
	   Thread.sleep(2000);
	}

// amazon validate code
	@Given("Validate the mobile button")
	public void validate_the_mobile_button() throws InterruptedException {
	   driver.findElement(mobile).click();
	   Thread.sleep(2000);
	}

	@Given("validate the shell button")
	public void validate_the_shell_button() throws InterruptedException {
	   driver.findElement(sell).click();
	   Thread.sleep(2000);
	}

	@Then("Close Active window")
	public void close_active_window() {
	   driver.close();
	}

// sales_f---file related code

	@Given("^Enter valid (.*) and (.*)$")
	public void enter_valid_and(String username, String password) throws InterruptedException {
	  driver.findElement(By.id("username")).sendKeys(username);
	  Thread.sleep(2000);
	  
	  driver.findElement(By.id("password")).sendKeys(password);
	  Thread.sleep(2000);
	  
	  driver.findElement(By.id("Login")).click();
	}

	



}
