package dropdown;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BootstrapDropDown {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder=\"Username\"]")))
				.sendKeys("Admin");

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder=\"Password\"]")))
				.sendKeys("admin123");
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[normalize-space()=\"Login\"]"))).click();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()=\"PIM\"]"))).click();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[normalize-space()=\"Configuration\"]"))).click();
		
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[@class=\"oxd-dropdown-menu\"]//a")));
		
	   List<WebElement>	options=driver.findElements(By.xpath("//ul[@class=\"oxd-dropdown-menu\"]//a"));
	   
	   System.out.println(options.size());
	   
	 for(WebElement option:options) {
		 System.out.println(option.getText());
	 }
	 
	 wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[normalize-space()=\"Optional Fields\"]"))).click();
	 wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[normalize-space()=\"Save\"]"))).click();

		
		
		


		
		
		
		

	}

}
