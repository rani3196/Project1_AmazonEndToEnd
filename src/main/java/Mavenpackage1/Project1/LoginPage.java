package Mavenpackage1.Project1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	WebDriver driver;
	//step1: Locating element by FindBy annotation
	
	@FindBy(name="email") WebElement username;//FindBy is a selenium annotation not testng
	@FindBy(name="pass") WebElement password;
	@FindBy(xpath="//div[@aria-label='Log in']") WebElement Login;
	//step2
	public void enteringUsername() {
		
		username.sendKeys("ranidhaybar96@gmail.com ");
		
	}
		
		public void enteringPassword() {
		password.sendKeys("7686$%#$5");
		
	}
	
		public void clickLogin() {
			Login.click();
			
		}
		
		//step 3
		public LoginPage(WebDriver driver) {
			
			PageFactory.initElements(driver, this);
		}
	

	


}
