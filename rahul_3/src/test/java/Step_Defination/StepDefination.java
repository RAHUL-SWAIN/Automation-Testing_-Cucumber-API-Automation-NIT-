package Step_Defination;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.*;


public class StepDefination {
WebDriver driver;

	static By s_bar = By.id("twotabsearchtextbox");
	static By s_btn = By.id("nav-search-submit-button");
	static By mobile = By.xpath("//a[text()='Mobiles']");
	static By sell = By.xpath("//a[text()='Sell']");
	static By all = By.id("nav-hamburger-menu");
	
	String salesforce_url = "https://login.salesforce.com/?locale=in";
	String amazon_url = "https://www.amazon.in/";	
	
	@Given("launch the application")
	public void launch_the_application() {
	   System.setProperty("webdriver.chrome.driver", "E:\\Selenium Drivers\\Lateat version\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	   driver = new ChromeDriver();
	   driver.get(amazon_url);
	   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(100));
	   driver.manage().window().maximize();
	}
	
	@When("user enters username and password")
	public void user_enters_username_and_password() {
		driver.findElement(By.id("username")).sendKeys("asdfg@gmail.com");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(100));
		
		driver.findElement(By.id("password")).sendKeys("skssdsksj");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(100));
	}

	@Then("click the salesforce login button")
	public void click_the_salesforce_login_button() {
	    driver.findElement(By.id("Login")).click();	   
	}
	
	
//Amazone Code Here
	@When("enter the data in search bar")
	public void enter_the_data_in_search_bar() {
	    driver.findElement(s_bar).sendKeys("Shoes for men");
	    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(100));
	}

	@Then("click on search btn in amazone")
	public void click_on_search_btn_in_amazone() {
	   driver.findElement(s_btn).click();
	}

// Amazon Validation Code Here
	
	@Given("Validate the mobile button")
	public void validate_the_mobile_button() {
	   driver.findElement(mobile).click();
	   	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(400));
	}

	@Given("Validate the Sell button")
	public void validate_the_sell_button() {
	   driver.findElement(sell).click();
	   	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(400));
	}

	@Given("Validate the All button")
	public void validate_the_all_button() {
	   driver.findElement(all).click();
	   	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(400));
	}
	@When("Close the active window")
	public void close_the_active_window() {
	   driver.close();
	}


	
//Scenario Outline Code Here
	@Given("^Enter valid (.*) and (.*)$")
	public void enter_valid_and(String username, String password) throws InterruptedException {
	    driver.findElement(By.id("username")).sendKeys(username);
	    	Thread.sleep(2000);
	    driver.findElement(By.id("password")).sendKeys(password);
	    	Thread.sleep(2000);
	    
	    driver.findElement(By.id("Login")).click();
	}

}
