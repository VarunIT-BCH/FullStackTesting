package alert;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ConfirmationAlert {

	public static void main(String[] args) throws Exception {
		WebDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		driver.manage().window().maximize();

		driver.findElement(By.xpath("//button[normalize-space()=\"Click for JS Confirm\"]")).click();

		// driver.switchTo().alert().accept();
		Alert NormalAlert = driver.switchTo().alert();
		System.out.println(NormalAlert.getText());
		Thread.sleep(5000);
	//	NormalAlert.accept();
		NormalAlert.dismiss();

	}

}
