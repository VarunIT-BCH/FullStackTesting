package methods;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetMethods {

	public static void main(String[] args) throws Exception {
		WebDriver driver = new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		driver.manage().window().maximize();
      URL ul=new URL("https://practicetestautomation.com/practice-test-login/");
		driver.findElement(By.xpath("//a[normalize-space()=\"Home\"]")).click();

		System.out.println(driver.getCurrentUrl());

		System.out.println(driver.getTitle());

		System.out.println(driver.getWindowHandle());

		System.out.println(driver.getWindowHandles());

	//	System.out.println(driver.getPageSource());

	}

}
