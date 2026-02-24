package Test;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
public class Amazon {
	ExtentReports extent;
	ExtentTest test;
	WebDriver driver;
	@BeforeClass
	public void setup() {
		ExtentSparkReporter report=new ExtentSparkReporter("test-output/Amazon.html");
		extent=new ExtentReports();
		extent.attachReporter(report);
		
	//Create WebDriver
    driver = new ChromeDriver();
    driver.manage().window().maximize();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	}
	@Test(priority=1)

	
	public void openbrowser() {
		test=extent.createTest("TC001=open broswer");
    	driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));//implicit wait using for loading the page common wait 
		test.pass("amazon site opened");
	}
	//positive scenario
	@Test(priority=2)
	public void Signin() { //sign in enter username and password
		test=extent.createTest("TC002=sign in");
		driver.findElement(By.xpath("//span[text()=\"Hello, sign in\"]")).click();
		driver.findElement(By.xpath("//input[@id=\"ap_email_login\"]")).sendKeys("9698959242");
		driver.findElement(By.xpath("//input[@class=\"a-button-input\"]")).click();
		driver.findElement(By.xpath("//input[@id='ap_password']")).sendKeys("Sakthi27@");
		driver.findElement(By.xpath("//input[@id='signInSubmit']")).click();
		test.pass("sign in successfully");

	}
	@Test(dependsOnMethods="Signin")
	public void search() {//searching the product 
		test=extent.createTest("TC003=product search");
		driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).sendKeys("notebook");
		driver.findElement(By.xpath("//input[@id='nav-search-submit-button']")).click();
        JavascriptExecutor js=(JavascriptExecutor) driver; 
		js.executeScript("window.scrollBy(0,600)");//scroll down
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));	
		test.pass("search done");
	}
	@Test(dependsOnMethods="search")
	public void Addtocard(){
		test=extent.createTest("TC004=Addtocard");
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(15));//explicit wait 
		//product img click
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//img[@class=\"s-image\"])[2]"))).click();
		//new tab open
		for(String win:driver.getWindowHandles()) {
			driver.switchTo().window(win);
		}
		//add to card
		WebElement addToCart =wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("(//input[@id=\"add-to-cart-button\"])[1]")));		
		// scroll to element
	    JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView({block:'center'});", addToCart);
		js.executeScript("arguments[0].click();", addToCart);
		test.pass("product added to card");
	}
	@Test(dependsOnMethods="Addtocard")
	public void checkout(){
		test=extent.createTest("TC005=checkout");
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(15));//explicit wait 
		
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@name=\"proceedToRetailCheckout\"]"))).click();

		 JavascriptExecutor js=(JavascriptExecutor) driver; 
		 js.executeScript("window.scrollBy(0,800)");//scroll down
		 
		 //click pay on deliver
		 wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//input[@name=\"ppw-instrumentRowSelection\"])[8]"))).click();

		 //payment method
		 wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@aria-labelledby=\"checkout-secondary-continue-button-id-announce\"]"))).click();

        	test.pass("Payment option selected successfully");
	}
	@Test(dependsOnMethods="checkout")
	public void refund() {
		test=extent.createTest("TC006-Refund");
		//back to home
		driver.navigate().to("https://www.amazon.in/");
		driver.findElement(By.xpath("//a[@id='nav-orders']")).click();
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[contains(., ' orders placed ')]")));
		
		String text=driver.getPageSource();
		
		if(text.contains("0 orders placed in")) {
			test.pass("No order available-Refund not applicable");
		}
		else {
			test.pass("orders available");
		}
		}
	
	@Test(dependsOnMethods="refund")
	 public void signout() {
		test.getExtent().createTest("TC007=Signout");
        driver.findElement(By.xpath("//a[@id=\"nav-logo-sprites\"]")).click();
        	
        //account click
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(15));
        
       
        WebElement accountList=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(text(),'Account & Lists')]")));
		Actions act = new Actions(driver);
		act.moveToElement(accountList).perform();//for hover using this
		
		//click sign out
		driver.findElement(By.xpath("//span[text()=\"Sign Out\"]")).click();
		test.pass("sign out successfully");
	}

	@AfterClass
	public void stopReport() {
		extent.flush();
		if(driver!=null) { // if window not closed mean.quit
			driver.quit();
  	}

	
	}

}



