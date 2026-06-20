package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathDemo {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();

		// Xpath with single attribute
		// driver.findElement(By.xpath("//TgaName[@AT='AV']")); Syntax
		// <input class="form-control" id="name" maxlength="15" placeholder="Enter Name"
		// required="" type="text">

		driver.findElement(By.xpath("//input[@id='name']")).sendKeys("VARUNIT");

		// Xpath with Multuple attribute
		// driver.findElement(By.xpath("//TgaName[@AT='AV'][@AT='AV']")); Syntax
		// <input class="form-control" id="email" maxlength="25" placeholder="Enter
		// EMail" type="text">

	//	driver.findElement(By.xpath("//input[@id='email'][@placeholder='Enter EMail']"))
			//	.sendKeys("varunitteh123@gmail.com");

		// xpath with text attribute
		// driver.findElement(By.xpath("//tagname[text()='textdetails']"));
		// <a href="http://testautomationpractice.blogspot.com/">Home</a>

		//Thread.sleep(5000);

	//	driver.findElement(By.xpath("//a[text()='Home']")).click();

		// Xpath with contains 
		// driver.findElement(By.xpath("//TgaName[contains(@AT,'AV')]")); Syntax
		//<input class="form-control" id="phone" maxlength="10" placeholder="Enter Phone" type="text">
		
		driver.findElement(By.xpath("//input[contains(@placeholder,'Enter Phone')]")).sendKeys("6303059524");
		
		//Xpath with starts-with
		// driver.findElement(By.xpath("//TgaName[contains(@AT,'AV')]")); Syntax
		//<textarea class="form-control" id="textarea"></textarea>
		driver.findElement(By.xpath("//textarea[starts-with(@id,'text')]")).sendKeys("Random text");
		
		
		//Xpath with and or 
		//driver.findElement(By.xpath("//TgaName[@AT='AV' and  @AT='AV']")); Syntax
		//driver.findElement(By.xpath("//TgaName[@AT='AV' or  @AT='AV']")); Syntax
		// <input class="form-control" id="email" maxlength="25" placeholder="Enter
				// EMail" type="text">
		
		//driver.findElement(By.xpath("//input[@id='email' or @placeholder='Enter EMai']"))
		//.sendKeys("varunitteh123@gmail.com");
		
		driver.findElement(By.xpath("//input[@id='email' and @placeholder='Enter EMail']"))
		.sendKeys("varunitteh123@gmail.com");
		
		
	}

}
