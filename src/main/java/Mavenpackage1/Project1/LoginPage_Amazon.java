package Mavenpackage1.Project1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage_Amazon {
	WebDriver driver;
	// Finding Username

	@FindBy(id = "ap_email_login")

	WebElement Username;

	// Finding Continue

	@FindBy(className = "a-button-input")
	WebElement Continue;

	// Finding Pass

	@FindBy(id = "ap_password")
	WebElement Pass;

	// Finding Signin

	@FindBy(id = "signInSubmit")
	WebElement Signin;

	

	public void enterUsername() {

		Username.sendKeys("7875728882");

	}

	public void ClickonContinue() {

		Continue.click();
		

		  
	}
	

	public void Password() {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	    wait.until(ExpectedConditions.visibilityOf(Pass));
	    
	    
		Pass.sendKeys("kakade1996");
		Pass.click();
	}

	public void SignIn() {

		Signin.click();
	}
	
	

	public LoginPage_Amazon(WebDriver driver) {

		PageFactory.initElements(driver, this);

	}

}
