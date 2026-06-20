package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CSSSelectors {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		driver.manage().window().maximize();

		// CSSELECTOR with ID tagname input is optional
		driver.findElement(By.cssSelector("input#username")).sendKeys("student");

		// CSSELECTOR with tagname,attribute     tagname input is optional
		driver.findElement(By.cssSelector("input[type='password']")).sendKeys("Password123");
		
		//CSSELECTOR with class   tagname input is optional
        driver.findElement(By.cssSelector("button.btn")).click();
       // driver.findElement(By.cssSelector(".btn"));
        
        Thread.sleep(5000);
        driver.findElement(By.cssSelector("a.wp-block-button__link")).click();
	}

}
