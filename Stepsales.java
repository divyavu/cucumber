package steps;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Stepsales {

	public static WebDriver driver;
	String companyname;
	

	@Given("Load the url {string}")
	public void application_launcher(String url) {
	System.setProperty("WebDriver.chrome.driver", "C:/Users/neha/eclipse-workspace/nykaa/driver1/chromedriver1.exe");
	  ChromeOptions opt= new ChromeOptions();
	  opt.addArguments("disable-notifications");
	driver= new ChromeDriver(opt);
	driver.get(url);
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}
	
	
	@And("Enter the username {string} and password {string}")
	public void enter_the_username_and_password(String username,String password) {
	    driver.findElement(By.id("username")).sendKeys(username);
	    driver.findElement(By.id("password")).sendKeys(password);
	    
	}
	@And("login to the application")
	public void login_to_the_application() {
	    driver.findElement(By.id("Login")).click();
	}
	@And("click the App Launcher")
	public void click_the_app_launcher() {
	  driver.findElement(By.xpath("(//div[@class='slds-icon-waffle'])[1]")).click();
	  driver.findElement(By.xpath("(//button[@class='slds-button'])[3]")).click();
	
	}
	@And("Click the leads")
	public void click_the_leads() {
		
	    WebElement element = driver.findElement(By.xpath("//p[text()='Leads']"));
	   ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
	   element.click();
	}
	@And("click the new button")
	public void click_the_new_button() {
	    driver.findElement(By.xpath("//button[text()='New']")).click();
	}
	@And("enter the first name {string}")
	public void enter_the_first_name(String fname) {
	    driver.findElement(By.xpath("//input[@name='firstName']")).sendKeys(fname);
	}
	@And("enter the last name {string}")
	public void enter_the_last_name(String lname) {
	    driver.findElement(By.xpath("//input[@name='lastName']")).sendKeys(lname);
	}
	@And("enter the company name {string}")
	public void enter_the_company_name(String comp) {
	    driver.findElement(By.xpath("//input[@name='Company']")).sendKeys(comp);
	    companyname=comp;
	}
	@When("click save")
	public void click_save() {
	   driver.findElement(By.xpath("(//button[text()='Save'])[2]")).click();
	}
	@Then("the entered lead is displayed")
	public void the_entered_lead_is_displayed() {
	   String name = driver.findElement(By.xpath("(//p[@class='fieldComponent slds-text-body--regular slds-show_inline-block'])[1]")).getText();
	   System.out.println(name);
	   Assert.assertEquals(companyname, name);
	}
	
	@And("close the application")
	public void close_the_application() {
     driver.quit();
	}

}
