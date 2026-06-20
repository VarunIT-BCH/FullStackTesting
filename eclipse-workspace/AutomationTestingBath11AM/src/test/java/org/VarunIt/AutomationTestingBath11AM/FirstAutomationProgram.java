package org.VarunIt.AutomationTestingBath11AM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstAutomationProgram {

	public static void main(String[] args) throws InterruptedException {

		// Launch the driver
		WebDriver driver = new ChromeDriver(); // CTRL+SHIFT+O

		Thread.sleep(5000);

		//Open the URL in browser
		driver.get("https://mvnrepository.com/");

		Thread.sleep(5000);

		//Maximize the window
		driver.manage().window().maximize();

		Thread.sleep(5000);

		driver.close();

	}

}
