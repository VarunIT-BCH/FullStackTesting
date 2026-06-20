package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class IdLocator {

	public static void main(String[] args) throws Exception {
		WebDriver driver = new ChromeDriver();
		driver.get("https://mvnrepository.com/");
		driver.manage().window().maximize();
		
		//ID
		//driver.findElement(By.id("query")).sendKeys("Selenium");   //A By which locates elements by the value of the "id" attribute.
		driver.findElement(By.name("q")).sendKeys("Selenium");		
	}

}
