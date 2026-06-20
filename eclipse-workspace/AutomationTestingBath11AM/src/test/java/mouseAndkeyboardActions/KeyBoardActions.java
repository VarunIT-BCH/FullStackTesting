package mouseAndkeyboardActions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyBoardActions {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		Thread.sleep(10000);
		Actions actions = new Actions(driver);
		driver.findElement(By.xpath("//input[@id=\"name\"]")).sendKeys("I am learning");
		
		
		//CTRL+A CTRL+C  TAB CTRL+V
		//CTRL+A
		actions.keyDown(Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL).perform();
		
		// CTRL+C 
		actions.keyDown(Keys.CONTROL).sendKeys("C").keyUp(Keys.CONTROL).perform();
		
		Thread.sleep(5000);
		
		//Tab
		actions.keyDown(Keys.TAB).keyUp(Keys.TAB).perform();
		
		Thread.sleep(5000);
		//CTRL+V
		actions.keyDown(Keys.CONTROL).sendKeys("V").keyUp(Keys.CONTROL).perform();
		
		
	}

}
