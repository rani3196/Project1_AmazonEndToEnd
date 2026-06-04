package endtoEnd.Amazonproject;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Mavenpackage1.Project1.HomePage;
import Mavenpackage1.Project1.LoginPage_Amazon;
import utility.BaseClass;
import utility.ListnersLogic;
import utility.RetryLogic;
import Mavenpackage1.Project1.HomePage;
import Mavenpackage1.Project1.LoginPage_Amazon;
@Listeners(ListnersLogic.class)
public class TestCase2_LogintoAmazon_Logout extends BaseClass{
	@Test(priority =2)//retryAnalyzer=RetryLogic.class
	public void logout() {
	
	HomePage  homepage  =new HomePage(driver);
	homepage.hoverovertoAccountandList(driver);
	homepage.clickonSignin();
	
	LoginPage_Amazon loginpage = new LoginPage_Amazon(driver);
	loginpage.enterUsername();
	loginpage.ClickonContinue();
	loginpage.Password();
	loginpage.SignIn();
	
	homepage.hoverovertoAccountandList(driver);
	homepage.Signout();
	
	

}

}