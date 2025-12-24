package pom;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.ninzacrm.genericutility.FileUtility;

//import com.pages.CreateCampain;

public class BaseClass {

protected WebDriver driver = null;

	

	@BeforeSuite

	public void beforesuite() {

	Reporter.log("conneting to Db", true);	

} 



@BeforeClass

public void beforeclass(){

	 driver = new ChromeDriver();

	 driver.manage().window().maximize();

     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));

     driver.get("http://49.249.28.218:8098");

	 

	 

}



@BeforeMethod

public void beforemethod() throws IOException, InterruptedException {

	
FileUtility fUtil=new FileUtility();
String URL =fUtil.toGetDataFromProperties("URL");
String USERNAME =fUtil.toGetDataFromProperties("USERNAME");
String PASSWORD =fUtil.toGetDataFromProperties("PASSWORD");
driver.get(URL);

	 pom.CreateCampain cp = new CreateCampain(driver) ;

	 cp.getLoginid().sendKeys(USERNAME);

	 cp.getPassword().sendKeys(PASSWORD);

	 cp.getSignbtn().click();
	 
	 Thread.sleep(3000);

	 

	

}

@AfterMethod

public void aftermehtod() {

	Reporter.log("logout", true);

}





@AfterClass

public void afterclass() {

	//driver.quit();

		

}



@AfterSuite

public void aftersuite() {

	Reporter.log("closing DB", true);

	Reporter.log("===================", true);

}

}

