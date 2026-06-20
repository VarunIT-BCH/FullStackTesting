package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PartialLinKTexT {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://en.wikipedia.org/wiki/Organic_matter");
		driver.manage().window().maximize();
		
		Thread.sleep(5000);
		
	//	driver.findElement(By.linkText("carbon-based compounds")).click();
		
		driver.findElement(By.partialLinkText("carbon-based")).click();

		
	}

}
