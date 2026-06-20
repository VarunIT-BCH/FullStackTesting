package dropdown;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SeletDropDown {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
	WebElement	DropeDownEle=driver.findElement(By.xpath("//select[@id=\"country\"]"));
	Select Dropdown=new Select(DropeDownEle);
	Dropdown.selectByVisibleText("Germany");
	
	Thread.sleep(3000);
	
	Dropdown.selectByValue("uk");
	
	Thread.sleep(3000);
	
	Dropdown.selectByIndex(0);
	
	
	
	}

}
