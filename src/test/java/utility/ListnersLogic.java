package utility;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

public class ListnersLogic implements ITestListener {
	public static WebDriver driver;

	@Override
	public void onTestSuccess(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestSuccess(result);
Reporter.log("Testcase is pass");
		
		TakesScreenshot ts=(TakesScreenshot) driver;
	File Source =	ts.getScreenshotAs(OutputType.FILE);
	File Destination = new File ("D:\\D\\MKT\\SeleniumProject\\src\\TakesScreenshotfor_testngListners\\PassTC" +format()+ "pass.png");
	try {
		FileHandler.copy(Source, Destination);
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
		
	
		
		
	}

	@Override
	public void onTestFailure(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailure(result);
Reporter.log("Testcase is fail");
		
		
		TakesScreenshot ts=(TakesScreenshot) driver;
	File Source =	ts.getScreenshotAs(OutputType.FILE);
	File Destination = new File ("D:\\D\\MKT\\SeleniumProject\\src\\TakesScreenshotfor_testngListners\\FailTC" +format()+ "fail.png");
		try {
			FileHandler.copy(Source, Destination);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public String format() {
		Date d1 =new Date();
		Date d2 =new Date(d1.getTime());
		String format1 = d2.toString();
		String day = format1.substring(8,10);
		String month =format1.substring(4,7);
		String Year =format1.substring(format1.length()-4);
		String hour = format1.substring(11,13);
		String min =format1.substring(14, 16);
		String sec = format1.substring(17,19);
		String format2 = day.concat(month).concat(Year).concat(hour).concat(min).concat(sec);
		return format2;
		
	}

}
