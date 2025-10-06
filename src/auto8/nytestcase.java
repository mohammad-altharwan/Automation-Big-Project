package auto8;

import static org.testng.Assert.assertEquals;

import java.sql.Driver;
import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class nytestcase extends mydata {

	WebDriver driver = new EdgeDriver();
	String url = "https://automationteststore.com/";
	String signuppage = "https://automationteststore.com/index.php?rt=account/create";
	String Longoutpage = "https://automationteststore.com/index.php?rt=account/logout";

	@BeforeTest
	public void setup() {
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));

	}

	@Test(priority = 1, enabled = false)
	public void signup() throws InterruptedException {
		driver.navigate().to(signuppage);
		// element
		WebElement InputFirstName = driver.findElement(By.id("AccountFrm_firstname"));
		WebElement InputLastName = driver.findElement(By.id("AccountFrm_lastname"));
		WebElement InputEmail = driver.findElement(By.id("AccountFrm_email"));
		WebElement Tele = driver.findElement(By.id("AccountFrm_telephone"));
		WebElement FaxInput = driver.findElement(By.id("AccountFrm_fax"));
		WebElement TheAdress_1 = driver.findElement(By.id("AccountFrm_address_1"));

		WebElement TheCountry = driver.findElement(By.id("AccountFrm_country_id"));
		WebElement TheRigon = driver.findElement(By.id("AccountFrm_zone_id"));

		// select
		Select CountryInput = new Select(TheCountry);
		Select RigonInput = new Select(TheRigon);

		// action
		InputFirstName.sendKeys(TheFirstName);
		InputLastName.sendKeys(TheLastName);
		InputEmail.sendKeys(Email);
		Tele.sendKeys(Telephone);
		FaxInput.sendKeys(Fax);
		TheAdress_1.sendKeys(Adress_1);

		// action for select
		CountryInput.selectByIndex(108);
		Thread.sleep(3000);
		RigonInput.selectByIndex(SelectStateRandom);
		// or RigonInput.selectByValue("1709"); or RigonInput.selectByVisibleText("At
		// Tafilah");
		// elemnt for regon and city
		List<WebElement> AlltheRegon = TheRigon.findElements(By.tagName("option"));
		String TheCity = AlltheRegon.get(SelectStateRandom).getText();
		WebElement TheCityInput = driver.findElement(By.id("AccountFrm_city"));

		WebElement zipcode = driver.findElement(By.id("AccountFrm_postcode"));

		// action for city
		TheCityInput.sendKeys(TheCity);

		zipcode.sendKeys(zip);

		// element for login , password
		WebElement TheLoginName = driver.findElement(By.id("AccountFrm_loginname"));
		WebElement ThePassword = driver.findElement(By.id("AccountFrm_password"));
		WebElement ConfirmPassword = driver.findElement(By.id("AccountFrm_confirm"));

		WebElement CheckBox = driver.findElement(By.id("AccountFrm_agree"));
		WebElement Continue = driver.findElement(By.xpath("//button[@title='Continue']"));

		// action for login , password
		TheLoginName.sendKeys(LoginName);
		ThePassword.sendKeys(Password);
		ConfirmPassword.sendKeys(Password);

		CheckBox.click();
		Continue.click();

		String ActiualResult = driver.findElement(By.className("maintext")).getText();
		// test case ( بتقارن القيمة الحقيقة بالمتوقعة وبتشتغل زي ال if )
		Assert.assertEquals(ActiualResult, ExpectiedResult);

	}

//حلي للسايمنت 
	@Test(priority = 2, enabled = false)
	public void logout() throws InterruptedException {
		// element

		// WebElement ContinueFotLogout=
		// driver.findElement(By.xpath("//a[@title='Continue']"));
		Thread.sleep(2000);
		driver.get(Longoutpage);
		String AcctiualLogout = driver.findElement(By.className("maintext")).getText();
		// actions

		// ContinueFotLogout.click();
		Assert.assertEquals(AcctiualLogout, Expectiedlogout);
	}

	// حل المهندس للاسايمنت
	@Test(priority = 3, enabled = false)
	public void LogoutTest() {
		driver.findElement(By.partialLinkText("Log")).click();
		// WebElement LogoutLink= driver.findElement(By.linkText("Logoff"));

		boolean AcctiualLogout = driver.getPageSource().contains(ExpectLogoutMessage);
		Assert.assertEquals(AcctiualLogout, true);

		// action
		// LogoutLink.click();

	}

	@Test(priority = 4,enabled = false)
	public void Login() throws InterruptedException {
		WebElement LoginButton = driver.findElement(By.cssSelector("ul[id='customer_menu_top'] li a"));
		LoginButton.click();

		WebElement LoginInput = driver.findElement(By.id("loginFrm_loginname"));
		WebElement PasswordInput = driver.findElement(By.id("loginFrm_password"));
		WebElement LoginClick = driver.findElement(By.cssSelector("button[title='Login']"));

		LoginInput.sendKeys(LoginName);
		PasswordInput.sendKeys(Password);
		Thread.sleep(2000);
		LoginClick.click();
	}

	@Test(priority = 5,enabled = false)
	public void AddRandomItem() throws InterruptedException {
		WebElement HomeButton=driver.findElement(By.xpath("//a[normalize-space()='Home']"));
		HomeButton.click();
	
		List<WebElement>Allitems=driver.findElements(By.className("prdocutname"));
		int RandomItem=ran.nextInt(Allitems.size());
		Allitems.get(1).click();
		
		WebElement AddtoCart=driver.findElement(By.xpath("//a[normalize-space()='Add to Cart']"));
		AddtoCart.click();
		
		while (driver.getPageSource().contains("Out of Stock")) {
			Thread.sleep(2000);
			driver.navigate().back();
			int iterativeRandom=ran.nextInt(Allitems.size());
			List<WebElement> IterativeItems =driver.findElements(By.className("prdocutname"));
			IterativeItems.get(iterativeRandom).click();
			
			
		}
		
	
	}
	@Test(priority = 6,invocationCount = 4)
	public void AddItemToCart() throws Exception {
		Random random_item = new Random();
		for (int i= 0 ; i<16 ; i++) {
			
			List<WebElement> Allitems =driver.findElements(By.className("prdocutname"));
			int randomit=random_item.nextInt(Allitems.size());
			Allitems.get(randomit).click();
			
			boolean outofstock=driver.getPageSource().contains("Out of Stock");
			boolean blockedproduct=driver.getCurrentUrl().contains("product_id=116");
			
			if (!outofstock && !blockedproduct) {
				Thread.sleep(2000);

				driver.findElement(By.cssSelector(".cart")).click();
			
				
				
			}
			Thread.sleep(2000);
			driver.navigate().back();

		}
		throw new RuntimeException("there is on items to added ");
	
	
	
	}

	@AfterTest
	public void AfterMyTest() {

		// driver.close(); عشان تطلع من التاب

		// driver.quit();//عشان تطلع من كل التاب
	}

}
