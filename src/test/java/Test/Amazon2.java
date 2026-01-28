package Test;

import java.time.Duration;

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
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class Amazon2 {
	ExtentReports extent;
	ExtentTest test;
	WebDriver driver;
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
	
	@Test(priority=2)
	public void invalidsignin() { 
		test=extent.createTest("TC008=invalidsign in");
		driver.findElement(By.xpath("//span[text()=\"Hello, sign in\"]")).click();
		driver.findElement(By.xpath("//input[@id=\"ap_email_login\"]")).sendKeys("123456");
		driver.findElement(By.xpath("//input[@class=\"a-button-input\"]")).click();
		
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(15));//explicit wait 
		//error msg
		WebElement errormsg= wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id=\"invalid-phone-alert\"]")));
		
		String actualError =errormsg.getText();
		String expectedError="Invalid mobile number";
		
		//assert
		Assert.assertEquals(actualError, expectedError);
		 test.pass("Error message:" +actualError);
		
		
	}
	@AfterClass
	public void endReport() {
		extent.flush();
		driver.quit();
   }
	
	}
