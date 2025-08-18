package stepdefinition;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class steps {
	WebDriver driver ;

	@Given("I load the url {string}")
	public void launch(String url) {
		    System.setProperty("webdriver.chrome.driver", "C:/Users/neha/eclipse-workspace/nykaa/driver1/chromedriver1.exe");
		    ChromeOptions options = new ChromeOptions();
			options.addArguments("disable-notifications");			
	        driver = new ChromeDriver(options);
	        driver.get("https://www.carwale.com/");
		    driver.manage().window().maximize();		      
		    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		    JavascriptExecutor js = (JavascriptExecutor) driver;
		    js.executeScript("window.scrollBy(0,500)"); 
		}
	
	@And ("Click on Used")
	public void Clickused() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		WebElement usedElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(text(),'Used')]")));
		wait.until(ExpectedConditions.elementToBeClickable(usedElement)).click();
	}
	
	@And("Select the City as Chennai")
	public void Choosecity() throws InterruptedException {
		driver.findElement(By.xpath("//div[text()='Select City']")).click();
		driver.findElement(By.xpath("//img[@title='Chennai']")).click();
		Thread.sleep(500);
		driver.findElement(By.xpath("//img[@title='arrow-icon']")).click();
	}
	
	
	@And("Select budget min \\(8L) and max\\(12L) and Click Search")
	public void select_budget_min_8l_and_max_12l_and_click_search() {
	   driver.findElement(By.xpath("//span[text()='₹ 8-12 Lakh']")).click();
		}
	
	@And("Select Cars with Photos under Only Show Cars With")
	public void select_cars_with_photos_under_only_show_cars_with() {
	   driver.findElement(By.xpath("//span[text()='Show Cars With']")).click();
	   driver.findElement(By.xpath("//span[text()='Cars with Photos']")).click();
	  	}
	
	@And("Select Manufacturer as {string}")
	public void select_manufacturer_as(String string) {
	   driver.findElement(By.xpath("(//input[@type='checkbox'])[5]")).click();
	   
	}
	@And("Select Fuel Type as Petrol")
	public void select_fuel_type_as_petrol() throws InterruptedException {
		Thread.sleep(500);
	    driver.findElement(By.xpath("//span[text()='Fuel']")).click();
	    driver.findElement(By.xpath("(//input[@type='checkbox'])[58]")).click();
	    
	}
	@And("Select Best Match as {string}")
	public void select_best_match_as(String string) {
		WebElement dropdown = driver.findElement(By.xpath("//select[@aria-label='Select field']"));
		Select opt= new Select(dropdown);
		opt.selectByValue("5");
	}

	/*
	 * @And ("Validate the Cars are listed with KMs Low to High") public void
	 * validate_the_cars_are_listed_with_k_ms_low_to_high() {
	 * 
	 * }
	 */
	@When ("click on the car with least KM")
	public void click_on_the_car_with_least_km() {
		List<WebElement> elements = driver.findElements(By.xpath("//li[contains(@class, 'o-C') and contains(@class, 'o-jA')]"));
		System.out.println(elements.size());
		try {
		elements.get(0).click();
		System.out.println("the first image is clicked");
		}
	     catch(Exception e){
			System.out.println("Error occured");
		}
		}
	@And ("Print all the details") 
	public void print_all_the_details() {
		 String orig = driver.getWindowHandle();
		 Set<String> window = driver.getWindowHandles(); 
		 for(String each:window)
		 {if(!each.equals(orig))
		 {
		  driver.switchTo().window(each);
		  break; 
		  } 
		 } 
		driver.findElement(By.xpath("//p[text()='Engine & Transmission']")).click();
		String details = driver.findElement(By.className("la6Zqh")).getText();
		 System.out.println(details);
		 	}
	
	@Then("Close the browser.")
	public void close_the_browser() {
	   //driver.close();
	    
	}
}
