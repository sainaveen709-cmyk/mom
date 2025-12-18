package Website;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Actfiber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/r.php?entry_point=login");
		driver.manage().window().maximize();
		//driver.findElement(By.id("email")).sendKeys("ramnetisainaveen@yahoo.com");
		//driver.findElement(By.id("pass")).sendKeys("Surekha");
		//driver.findElement(By.name("login")).click();	
driver.findElement(By.name("firstname")).sendKeys("Saipraveen");
driver.findElement(By.name("lastname")).sendKeys("Ramneti");
driver.findElement(By.id("day")).sendKeys("10");
driver.findElement(By.id("month")).sendKeys("june");
driver.findElement(By.id("year")).sendKeys("1999");
driver.findElement(By.xpath("//input[@id='sex'and @value='2']")).click();
driver.findElement(By.name("reg_email__")).sendKeys("ramnetisurekha55@gmail.com");	
driver.findElement(By.id("password_step_input")).sendKeys("Praveen@1999");	
driver.findElement(By.name("websubmit")).click();
	}

}
