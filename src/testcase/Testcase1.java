package testcase;

import java.awt.RenderingHints.Key;
import java.nio.file.WatchEvent;
import java.sql.Driver;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.idealized.Javascript;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;


public class Testcase1 {
	 String  myweb="https://codenboxautomationlab.com/practice/";
	 WebDriver driver = new ChromeDriver();
	  Random random= new Random();
	  SoftAssert myAssert = new SoftAssert();

	  @BeforeTest ()
	  public void test1() {
		 driver.get(myweb); 
		 driver.manage().window().maximize();
		  
		  
	  }
	  
	@Test (priority = 1)
	public void itTest() {
WebElement webElement= driver.findElement(By.id("radio-btn-example"));
List<WebElement> webElements = webElement.findElements(By.tagName("input"));
int size=webElements.size();
int ran=random.nextInt(size);
webElements.get(ran).click();

	}
	@Test(priority = 2)
	public void tes2() throws InterruptedException{
//		String[] Countries = {
//			    "Jo", "CA", "SA", "EG", "US",
//			    "AE", "QA", "KU", "BH", "OM",
//			    "LB", "TR", "GB", "FR", "DE"
//			};
//		int totalcoun=Countries.length;
//		int ran=random.nextInt(totalcoun);
//		String selectString= Countries[ran];
//		WebElement InputOfAutoComplete = driver.findElement(By.id("autocomplete")); 
//		InputOfAutoComplete.sendKeys(selectString);
//		Thread.sleep(1000);
//		InputOfAutoComplete.sendKeys(Keys.chord(Keys.ARROW_DOWN,Keys.ENTER));
		
		String[] Countries = {
	    "Jo", "CA", "SA", "EG", "US",
	    "AE", "QA", "KU", "BH", "OM",
	    "LB", "TR", "GB", "FR", "DE"
	};
	int size = Countries.length;
	 int rand= random.nextInt(size);
	  String selectString=Countries[rand];
	   WebElement webElement= driver.findElement(By.id("autocomplete"));
	    webElement.sendKeys(selectString);
	    Thread.sleep(1000);
	    webElement.sendKeys(Keys.chord(Keys.ARROW_DOWN,Keys.ENTER));
	
	}
	
	
@Test (priority = 3)
public void StaticDropdown()
{
WebElement webElement=driver.findElement(By.id("dropdown-class-example"));
Select select = new Select(webElement);
//select.deselectByValue("option1");
 for (int i = 0; i < 10; i++) {
	int ran = random.nextInt(1,4);
	select.selectByIndex(ran);
}
}
@Test (priority = 4)
public void Checkbox()
{
WebElement webElement= driver.findElement(By.id("checkbox-example"));
List<WebElement> webElements= webElement.findElements(By.tagName("input"));
 for (int i = 0; i < webElements.size(); i++) {
	  if (i==2||i==0) {
		   continue;
	  } 
	  webElements.get(i).click();
	
}
}
//	@Test (priority = 5)
//	public void SwitchWindow() {
//WebElement webElement= driver.findElement(By.id("openwindow"));
//Set<String> handelSet= driver.getWindowHandles();
//List<String> alltabList= new ArrayList<String>(handelSet);
//driver.switchTo().window(alltabList.get(1));
//		
//		
//		
//	}
	
//	
//	@Test (priority = 6)
//	public void SwitchTab() {
//		
//		WebElement webElement= driver.findElement(By.id("opentab"));
//webElement.click();
// java.util.Set<String>handelSet= driver.getWindowHandles();
// List<String> alltabList= new ArrayList<String>(handelSet);
// 
//		driver.switchTo().window(alltabList.get(1)) ;
//
//		
//		
//		
//		
//	}
	
	

//	@Test (priority = 8)
//	public void SwitchToAlertExample() {
//		WebElement webElement=driver.findElement(By.id("name"));
//		 String nameString ="leen";
//		webElement.sendKeys(nameString);
//		
//		
//		WebElement Confirm=driver.findElement(By.id("confirmbtn"));
//		Confirm.click();
//		String messageString = driver.switchTo().alert().getText();
//		boolean  ac=messageString.contains(nameString);
//		boolean ex= true;
//		
//	System.out.println(messageString);
//		driver.switchTo().alert().accept();
//		myAssert.assertEquals(ac, ex, messageString);
//		myAssert.assertAll();
//	}
//
//@Test (priority = 7)
//public void WebableExample() {
//	WebElement webElement=driver.findElement(By.id("product"));
//	List<WebElement>  table= webElement.findElements(By.tagName("tr"));
//}

	@Test (priority =9 )
	public void ElementDisplayedExample(){
		JavascriptExecutor js=(JavascriptExecutor )driver;
		js.executeScript("window.scrollTo(0,1500)");
		WebElement HideButton = driver.findElement(By.id("hide-textbox"));

		WebElement TheTextBox = driver.findElement(By.id("displayed-text"));
		WebElement ShowButton = driver.findElement(By.id("show-textbox")); 

		
		HideButton.click();
		boolean ex=false;
		boolean ac= TheTextBox.isDisplayed();
		myAssert.assertEquals(ac, ex);
		
	}
}


