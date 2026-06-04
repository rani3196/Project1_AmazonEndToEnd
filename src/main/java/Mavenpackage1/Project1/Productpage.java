package Mavenpackage1.Project1;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Productpage {
	
	
	
	WebDriver driver;
	// Finding Add to cart

	@FindBy(xpath = "(//button[@aria-label='Add to cart'])[1]")

	WebElement addtocart;


	public void Addingproducttocart(WebDriver driver) {
		
		Set<String> id =driver.getWindowHandles();
		Iterator <String> Parentchild  = id.iterator();
		String Parentid =Parentchild.next();
		//String Childid = Parentchild.next(); 
driver.switchTo().window(Parentid);
		addtocart.click();
		
		
		
	}
	
	

	public Productpage(WebDriver driver) {

		PageFactory.initElements(driver, this);

	}


}
