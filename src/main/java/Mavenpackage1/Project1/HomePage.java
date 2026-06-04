package Mavenpackage1.Project1;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {
	WebDriver driver;
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	
	@FindBy(id = "nav-link-accountList-nav-line-1")
	  private WebElement AccountandList;

	@FindBy(xpath = "//span[text()='Sign in']")
	private WebElement SignIn;

	@FindBy(xpath = "//span[text()='Sign Out']")
	private WebElement Signout;
	
	@FindBy(id = "twotabsearchtextbox")
	private	WebElement SearchTextbox;
	
	public void hoverovertoAccountandList(WebDriver driver) {
		wait.until(ExpectedConditions.visibilityOf(AccountandList));

		Actions action = new Actions(driver);
		action.moveToElement(AccountandList).perform();
	}

	public void clickonSignin() {
		wait.until(ExpectedConditions.elementToBeClickable(SignIn));

		SignIn.click();

	}
	public void Signout() {

		Signout.click();
	}
	
	public void Searchingproduct() {
		
		SearchTextbox.sendKeys("Shoes");
		
		
	}

	
	public HomePage(WebDriver driver) {
		
		PageFactory.initElements(driver,this);
	}

}
