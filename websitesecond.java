package innovationhub;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class websitesecond {
	@Test
	public void Innovationhub() throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://innovationshub.in/admin");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		// SoftAssertion
		SoftAssert sa = new SoftAssert();
		
		// Login by username
		WebElement username = driver.findElement(By.xpath("//input[@autocomplete='username']"));
		username.sendKeys("username");
		
		// Login by password
		WebElement pwd = driver.findElement(By.xpath("//input[@type='password']"));
		pwd.sendKeys("password");
		
		// Click on sign in securely
		WebElement signin = driver.findElement(By.xpath("//button[@class='admin-primary-button']"));
		signin.click();
		Thread.sleep(2000);
		
		// Click on Career Applications workspace
		WebElement career = driver.findElement(By.xpath("//span[text()='Career applications']"));
		career.click();
		Thread.sleep(2000);
		WebElement text = driver.findElement(By.xpath("//h2[text()='Applicant register']"));
		sa.assertEquals(text.isDisplayed(), "showing the Applicant register button then assertion true");
		
		// Click on Open Positions workspace
		WebElement Openpositions = driver.findElement(By.xpath("//span[text()='Open positions']"));
		Openpositions.click();
		Thread.sleep(2000);
		WebElement addpositions = driver
				.findElement(By.xpath("//button[@class='admin-primary-button erp-add-position']"));
		addpositions.click();
		Thread.sleep(2000);

		// Four field shown in Addpositions
		WebElement jobtitle = driver.findElement(By.xpath("//input[@ maxlength='120']"));
		jobtitle.click();
		jobtitle.sendKeys("software Testing");
		Thread.sleep(2000);
		WebElement Employmenttype = driver.findElement(By.xpath("//input[@ maxlength='40']"));
		Employmenttype.click();
		Employmenttype.sendKeys(Keys.CONTROL, "a");
		Employmenttype.sendKeys(Keys.DELETE);
		Thread.sleep(1000);
		Employmenttype.sendKeys("Full Time");
		Thread.sleep(2000);
		WebElement Location = driver.findElement(By.xpath("//input[@ maxlength='100']"));
		Location.sendKeys("Nashik");
		Thread.sleep(2000);
		WebElement Duration = driver.findElement(By.xpath("//input[@ maxlength='80']"));
		Duration.sendKeys("6 month");
		Thread.sleep(2000);

		// Scroll down
		JavascriptExecutor js = driver;
		js.executeScript("window.scrollBy(" + 0 + "," + 400 + ")");
		Thread.sleep(1000);

		WebElement Description = driver.findElement(By.xpath("//textarea[@ maxlength='1200']"));
		Description.click();
		Thread.sleep(2000);

		// Click on cancel
		WebElement cancel = driver.findElement(By.xpath("(//button[@class='erp-position-cancel'])[1]"));
		sa.assertEquals(cancel.getText(), "showing the cancel button then assertion true");
		cancel.click();

		// Scroll Up
		js.executeScript("window.scrollBy(" + 0 + "," + -400 + ")");
		Thread.sleep(1000);

		// Click on sign-out Button
		WebElement signout = driver.findElement(By.xpath("//button[@class='erp-signout']"));
		signout.click();
		Thread.sleep(2000);

	}
}
