package mouseAndkeyboardActions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseActions {

	public static void main(String[] args) throws Exception {
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();

		Actions actions = new Actions(driver);

		// Double click
		WebElement Doubleclick = driver.findElement(By.xpath("//button[normalize-space()=\"Copy Text\"]"));

		actions.doubleClick(Doubleclick).perform();

		// Mouse hover
		WebElement MouseHover = driver.findElement(By.xpath("//button[normalize-space()=\"Point Me\"]"));
		actions.moveToElement(MouseHover).perform();

		Thread.sleep(5000);
		// ContetClik() --rightclick
		WebElement Rightlick = driver.findElement(By.xpath("//button[normalize-space()=\"Point Me\"]"));
		//actions.contextClick(Rightlick).perform();
		
		Thread.sleep(5000);
		//Drag and Drop
	WebElement	dragsource=driver.findElement(By.xpath("//p[normalize-space()=\"Drag me to my target\"]"));
	WebElement	droptarget=driver.findElement(By.xpath("//div[@id=\"droppable\"]"));
		actions.dragAndDrop(dragsource, droptarget);
    
		//clickAndHold and Realease
		actions.clickAndHold(dragsource).moveToElement(droptarget).release().perform();
	}

}
