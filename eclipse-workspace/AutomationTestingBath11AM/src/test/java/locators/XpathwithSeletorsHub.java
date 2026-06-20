package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathwithSeletorsHub {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		driver.manage().window().maximize();

		
		driver.findElement(By.xpath("//input[@id='username']")).sendKeys("student");
		
		driver.findElement(By.xpath("//input[@id=\"password\"]")).sendKeys("Password123");
		
		driver.findElement(By.xpath("//button[@id=\"submit\"]")).click();

	}

}
