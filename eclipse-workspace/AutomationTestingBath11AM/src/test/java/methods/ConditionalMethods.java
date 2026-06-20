package methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ConditionalMethods {

	public static void main(String[] args) throws Exception {
		WebDriver driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();

		Thread.sleep(5000);
		// driver.findElement(By.xpath("//img[@alt=\"company-branding\"]")).isDisplayed();
		WebElement logo = driver.findElement(By.xpath("//img[@alt=\"company-branding\"]"));
		System.out.println(logo.isDisplayed());

		WebElement AdminTextBox = driver.findElement(By.xpath("//input[@placeholder=\"Username\"]"));
		System.out.println(AdminTextBox.isEnabled());

		WebElement PwordTextBox = driver.findElement(By.xpath("//input[@placeholder=\"Password\"]"));
		System.out.println(PwordTextBox.isEnabled());

		if (AdminTextBox.isEnabled() && PwordTextBox.isEnabled()) {
			AdminTextBox.sendKeys("Admin");
			PwordTextBox.sendKeys("admin123");
		}
		
		driver.findElement(By.xpath("//button[normalize-space()=\"Login\"]")).click();
		
		
		driver.navigate().to("https://testautomationpractice.blogspot.com/");
		
	 boolean	checkbox=driver.findElement(By.xpath("//input[@id=\"sunday\"]")).isSelected();
		System.out.println(checkbox);
		
		if(checkbox==false) {
			driver.findElement(By.xpath("//input[@id=\"sunday\"]")).click();
		}
		
		if(!checkbox) {   //!true=false
			driver.findElement(By.xpath("//input[@id=\"sunday\"]")).click();
		}
		
		Thread.sleep(5000);
		driver.close();
		//driver.quit();

	}
             
}
