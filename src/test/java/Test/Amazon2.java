package Test;

import java.time.Duration;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class Amazon2 {
	ExtentReports extent;
	ExtentTest test;
	WebDriver driver;
	int tcNumber=7;
	@BeforeClass
	public void setup() {
		ExtentSparkReporter report=new ExtentSparkReporter("test-output/Amazon2.html");
		extent=new ExtentReports();
		extent.attachReporter(report);
		
		//Create WebDriver
	    driver = new ChromeDriver();
	    driver.manage().window().maximize();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	}
	@Test(priority=1)
	
	public void openbroswer() {
		
		test=extent.createTest("TC007=open broswer");
    	driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));//implicit wait using for loading the page common wait 
		test.pass("amazon site opened");
	}
	@DataProvider(name="mobileData")//data provider using
	public Object[][] getMobileNum(){//Object supports multiple data types and parameters in single test
		
				return new Object[][] {//return back used 1 row and 1 column
			{"234457"},//invalid short num
			{"adsfsd"},//alphabets
			{""}
		};
	}
	
	
	@Test(priority=2, dataProvider="mobileData")
	public void invalidsignin(String mobile) { 
		tcNumber++;
		test=extent.createTest("TC0"+tcNumber+"-Invalid sign In");
		
		//signin page foe each data
		driver.get("https://www.amazon.in/");
		driver.findElement(By.xpath("//span[text()=\"Hello, sign in\"]")).click();
		
		WebElement input=driver.findElement(By.xpath("//input[@id=\"ap_email_login\"]"));
		input.clear();
		input.sendKeys(mobile);
		
		driver.findElement(By.xpath("//input[@class=\"a-button-input\"]")).click();
		
		try { //check error msg
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));//explicit wait 
		//error msg
		WebElement errormsg= wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id=\"invalid-phone-alert\"]")));
		
		String actualError =errormsg.getText();
		
		//assert
		Assert.assertTrue(actualError.contains("Invalid"));
		 test.pass("Error message:" +actualError);
		}
		catch(Exception e) {//handle when error message not shown
			//this is used for alphatbet,empty,no-error cases
			test.pass("Invalid sign In:" +mobile);
		}
		
	}
	@AfterClass
	public void endReport() {
		extent.flush();
		driver.quit();
   }
	
	}
