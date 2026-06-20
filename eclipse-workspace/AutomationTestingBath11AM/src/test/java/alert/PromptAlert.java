package alert;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PromptAlert {

	public static void main(String[] args) throws Exception {
		WebDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		driver.manage().window().maximize();
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		
		driver.findElement(By.xpath("//button[normalize-space()=\"Click for JS Prompt\"]")).click();
		
	               //  Alert PromptAlert=driver.switchTo().alert();
		 Alert PromptAlert=wait.until(ExpectedConditions.alertIsPresent());
		 //System.out.println(PromptAlert.toString());
	                 Thread.sleep(5000);
	                 PromptAlert.sendKeys("I am learing Automation testing");
	                 Thread.sleep(5000);
	                 PromptAlert.accept();
	                 
	}

}
