package endtoEnd.Amazonproject;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Mavenpackage1.Project1.HomePage;
import Mavenpackage1.Project1.LoginPage_Amazon;
import utility.BaseClass;
import utility.ListnersLogic;
import utility.RetryLogic;
@Listeners(ListnersLogic.class)
public class TestCase3_LoginandSearching extends BaseClass {
	@Test(priority =3)//retryAnalyzer=RetryLogic.class
	public void Searching() {
	

	HomePage homepage =new HomePage(driver);
	homepage.hoverovertoAccountandList(driver);
	homepage.clickonSignin();
	
	LoginPage_Amazon loginpage = new LoginPage_Amazon(driver);
	loginpage.enterUsername();
	loginpage.ClickonContinue();
	loginpage.Password();
	loginpage.SignIn();
	
	homepage.Searchingproduct();

}

}