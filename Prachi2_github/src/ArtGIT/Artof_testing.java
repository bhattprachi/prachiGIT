package ArtGIT;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterTest;

public class Artof_testing {
	WebDriver driver;
	@BeforeTest
	  public void beforeTest() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://artoftesting.com/samplesiteforselenium");
		
	  }
  @Test (priority=0)
  public void Textbox() {
	  driver.findElement(By.xpath("//input[@id='fname']")).sendKeys("abcd");
	  driver.findElement(By.xpath("//input[@id='fname']")).clear();
	  driver.findElement(By.xpath("//input[@id='female']")).click();
	  driver.findElement(By.xpath("//*[@class='Automation']")).click();
  		
  }
  @Test (priority=1)
  public void Drpdown() {
	  Select drpdown = new Select(driver.findElement(By.xpath("//*[@id='testingDropdown']")));
	   drpdown.selectByVisibleText("Performance Testing");
	   
  }
  

  @AfterTest
  public void afterTest() {
  }

}
