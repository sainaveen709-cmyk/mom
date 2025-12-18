package Website;

import org.openqa.selenium.Point;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Designweb {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();

		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		Thread.sleep(1000);

		Dimension d = new Dimension(1920, 1080);
		driver.manage().window().setSize(d);

		Point p = new Point(200, 100);
		driver.manage().window().setPosition(p);

		driver.navigate().to("https://www.yts-official.to/");
		driver.manage().window().maximize();
		Thread.sleep(1000);

		driver.navigate().to("https://www.youtube.com/");
		driver.manage().window().maximize();
		Thread.sleep(1000);

		driver.navigate().back();

		driver.close();
	}

}
