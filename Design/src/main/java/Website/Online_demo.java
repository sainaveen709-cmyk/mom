package Website;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Online_demo {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1000));
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(1500);
		//account create
		WebElement register = driver.findElement(By.xpath("//a[text()='Register']"));
		Thread.sleep(1500);
		register.click();
		WebElement sex = driver.findElement(By.xpath("//input[@id='gender-male' and @value='M']"));
		sex.click();
		Thread.sleep(1500);
		WebElement firstname = driver.findElement(By.name("FirstName"));
		firstname.sendKeys("RAMNETI");
		Thread.sleep(1500);
		WebElement lastname = driver.findElement(By.name("LastName"));
		lastname.sendKeys("SAI NAVEEN");
		Thread.sleep(1500);
		WebElement email = driver.findElement(By.name("Email"));
		email.sendKeys("renika7718@crsay.com");
		Thread.sleep(1500);
		WebElement password = driver.findElement(By.name("Password"));
		password.sendKeys("Sonu@1995");
		Thread.sleep(1500);
		WebElement confirmpassword = driver.findElement(By.name("ConfirmPassword"));
		confirmpassword.sendKeys("Sonu@1995");
		Thread.sleep(1500);
		WebElement register_button = driver.findElement(By.name("register-button"));
		register_button.click();
		Thread.sleep(1500);
		WebElement continue_button = driver.findElement(By.xpath("	//input[@value='Continue']"));
		continue_button.click();
		Thread.sleep(1500);
		//logout
		WebElement logout = driver.findElement(By.xpath("//a[text()='Log out']"));
		logout.click();
		Thread.sleep(1500);
		//login
		WebElement login = driver.findElement(By.xpath("//a[text()='Log in']"));
		login.click();
		Thread.sleep(1500);
	
		WebElement email1 = driver.findElement(By.name("Email"));
		email1.sendKeys("renika7718@crsay.com");
		Thread.sleep(1500);
		WebElement password1 = driver.findElement(By.name("Password"));
		password1.sendKeys("Sonu@1995");
		Thread.sleep(1500);
		WebElement login_button = driver.findElement(By.xpath("//input[@value='Log in']"));
		login_button.click();
		Thread.sleep(1500);
		// addcart

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,500)");
		Thread.sleep(1500);
		WebElement addcart_button = driver.findElement(By.xpath("//img[@alt='Picture of 14.1-inch Laptop']"));
		addcart_button.click();

		WebElement qut = driver.findElement(By.xpath("//input[@name='addtocart_31.EnteredQuantity']"));
		qut.sendKeys("1");
		Thread.sleep(1500);
		WebElement addcart_button1 = driver.findElement(By.xpath("//input[@value='Add to cart']"));
		addcart_button1.click();
		Thread.sleep(1500);
		WebElement shopping_button1 = driver.findElement(By.xpath("//span[text()='Shopping cart']	"));
		shopping_button1.click();
		Thread.sleep(1500);
		WebElement country = driver.findElement(By.xpath("//select[@id='CountryId']"));
		country.click();
		Thread.sleep(1500);
		Select sl = new Select(country);
		sl.selectByContainsVisibleText("India");
		Thread.sleep(1500);
		WebElement pincode = driver.findElement(By.xpath("//input[@id='ZipPostalCode']"));
		pincode.sendKeys("500061");
		Thread.sleep(1500);
		WebElement estimation = driver.findElement(By.xpath("//input[@name='estimateshipping']"));
		estimation.click();
		Thread.sleep(1500);
		WebElement tick = driver.findElement(By.xpath("//input[@id='termsofservice']"));
		tick.click();
		Thread.sleep(1500);
		WebElement checkout = driver.findElement(By.xpath("//button[@id='checkout']"));
		checkout.click();
		Thread.sleep(1500);

		// Billing Address
	
	WebElement company = driver.findElement(By.xpath("//input[@name='BillingNewAddress.Company']"));
	company.sendKeys("INFOSYS");
	
	Thread.sleep(1500);
	
		WebElement country1 = driver.findElement(By.xpath("//select[@name='BillingNewAddress.CountryId']"));
		country1.click();
		Thread.sleep(1500);
		Select sl1 = new Select(country1);
		sl1.selectByContainsVisibleText("India");
		Thread.sleep(1500);
		
		WebElement city = driver.findElement(By.xpath("//input[@name='BillingNewAddress.City']"));
		city.sendKeys("HYDERABAD");
		
		Thread.sleep(1500);
		

		WebElement address = driver.findElement(By.xpath("//input[@name=\"BillingNewAddress.Address1\"]"));
		address.sendKeys("A.S.RAO NAGAR,SECUNDERABAD");
		Thread.sleep(1500);
		WebElement address1 = driver.findElement(By.xpath("//input[@name=\"BillingNewAddress.Address2\"]"));
		address1.sendKeys("SAINIKPURI,SECUNDERABAD");
		Thread.sleep(1500); 
		WebElement phonenumber = driver.findElement(By.xpath("//input[@name=\"BillingNewAddress.PhoneNumber\"]"));
		phonenumber.sendKeys("8919134873");
		Thread.sleep(1500);
	
		WebElement postal = driver.findElement(By.xpath("//input[@id='BillingNewAddress_ZipPostalCode']"));
		postal.sendKeys("500061");
		Thread.sleep(1500);
		WebElement continue_button1 = driver.findElement(By.xpath("//input[@onclick='Billing.save()']"));
		continue_button1.click();
		Thread.sleep(1500);
	//confirmation
		
		WebElement in_store = driver.findElement(By.xpath("//input[@name='PickUpInStore']"));
		in_store.click();
		Thread.sleep(1500);
		WebElement contine2 = driver.findElement(By.xpath("//input[@onclick='Shipping.save()']"));
		contine2.click();
		Thread.sleep(1500);
		//payment mode
		WebElement purchase = driver.findElement(By.xpath("//label[text()='Purchase Order']"));
		purchase.click();
		Thread.sleep(1500);
		WebElement continue_button2 = driver.findElement(By.xpath("//input[@onclick='PaymentMethod.save()']"));
		continue_button2.click();
		Thread.sleep(1500);
	
		WebElement po = driver.findElement(By.xpath("//input[@id='PurchaseOrderNumber']"));
		po.sendKeys("984856231");
		Thread.sleep(1500);
	
		WebElement continue_button3 = driver.findElement(By.xpath("//input[@onclick='PaymentInfo.save()']"));
		continue_button3.click();
		Thread.sleep(1500);
	
		WebElement continue_button4 = driver.findElement(By.xpath("//input[@onclick='ConfirmOrder.save()']"));
		continue_button4.click();
		Thread.sleep(1500);
		//order details
		
		WebElement od = driver.findElement(By.xpath("//a[text()='Click here for order details.']"));
		od.click();
		Thread.sleep(1500);
		
		
	}

}
