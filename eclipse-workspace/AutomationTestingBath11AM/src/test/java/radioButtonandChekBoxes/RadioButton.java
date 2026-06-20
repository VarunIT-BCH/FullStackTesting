package radioButtonandChekBoxes;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RadioButton {

	public static void main(String[] args) throws Exception {
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//input[@id=\"female\"]")).click();
		
		Thread.sleep(5000);
		driver.findElement(By.xpath("//input[@id=\"male\"]")).click();
	}

}
