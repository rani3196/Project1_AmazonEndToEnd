package endtoEnd.Amazonproject;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Mavenpackage1.Project1.HomePage;
import Mavenpackage1.Project1.LoginPage_Amazon;
import Mavenpackage1.Project1.Productpage;
import Mavenpackage1.Project1.SearchresultPage;
import utility.BaseClass;
import utility.ListnersLogic;
import utility.RetryLogic;
@Listeners(ListnersLogic.class)
public class TestCase4Login_AddingToCart extends BaseClass {
	@Test(priority =4)//retryAnalyzer=RetryLogic.class,
	public void Login_AddingToCart() throws InterruptedException {
		

		HomePage homepage =new HomePage(driver);
		homepage.hoverovertoAccountandList(driver);
		homepage.clickonSignin();
		
		LoginPage_Amazon loginpage = new LoginPage_Amazon(driver);
		loginpage.enterUsername();
		loginpage.ClickonContinue();
		loginpage.Password();
		loginpage.SignIn();
		
		homepage.Searchingproduct();
		
		
		
		SearchresultPage  searchpage = new SearchresultPage(driver);
		searchpage.Clicking1stproduct();
		
		Productpage productpage = new Productpage(driver);
		productpage.Addingproducttocart(driver);

	}

}
