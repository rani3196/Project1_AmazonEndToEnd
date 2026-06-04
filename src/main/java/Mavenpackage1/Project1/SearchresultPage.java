package Mavenpackage1.Project1;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SearchresultPage {
	
	
		WebDriver driver;
		
		// Finding Username

		@FindBy(xpath = "(//div[@class='s-suggestion-container'])[1]")

		WebElement Product1Search;
		


		public void Clicking1stproduct() {
			
			
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOf(Product1Search));

			Product1Search.click();
			
		}
		
		

		public SearchresultPage(WebDriver driver) {

			PageFactory.initElements(driver, this);

		}


}
