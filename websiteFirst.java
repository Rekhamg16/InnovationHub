package innovationhub;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class websiteFirst {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://innovationshub.in/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		WebElement homepage = driver.findElement(By.linkText("Home"));
		homepage.click();
		Thread.sleep(4000);
		// Explore the Home page tab
		WebElement scroll = driver.findElement(By.xpath("(//div[@class='ih-service'])[1]"));
		JavascriptExecutor js = driver;
		js.executeScript("window.scrollBy(" + 0 + "," + 1000 + ")");
		Thread.sleep(1000);

		WebElement Android = driver.findElement(By.xpath("//button//span[text()='02']"));
		Android.click();
		Thread.sleep(1000);
		WebElement AISolution = driver.findElement(By.xpath("//button//span[text()='03']"));
		AISolution.click();
		Thread.sleep(1000);
		WebElement CloudSolution = driver.findElement(By.xpath("//button//span[text()='04']"));
		CloudSolution.click();
		Thread.sleep(1000);
		WebElement CyberSecurity = driver.findElement(By.xpath("//button//span[text()='05']"));
		CyberSecurity.click();
		Thread.sleep(1000);
		WebElement DigitalGraphic = driver.findElement(By.xpath("//button//span[text()='06']"));
		DigitalGraphic.click();
		Thread.sleep(1000);
		WebElement CorporateTraining = driver.findElement(By.xpath("//button//span[text()='07']"));
		CorporateTraining.click();
		Thread.sleep(1000);

		js.executeScript("window.scrollBy(" + 0 + "," + 1800 + ")");
		Thread.sleep(1000);

		// Quick Enquiry
		WebElement name = driver.findElement(By.xpath("//input[@type='text']"));
		name.sendKeys("Rekha");
		WebElement email = driver.findElement(By.xpath("//input[@name='email']"));
		email.sendKeys("rekhagaidhani2@gmail.com");
		WebElement phoneno = driver.findElement(By.xpath("//input[@name='phone']"));
		phoneno.sendKeys("9856231224");
		WebElement serviceselect = driver.findElement(By.xpath("//select[@name='service']"));
		serviceselect.click();
		Select s1 = new Select(serviceselect);
		s1.selectByVisibleText("Android Development");
		Thread.sleep(1000);

		JavascriptExecutor js1 = driver;
		js1.executeScript("window.scrollBy(" + 0 + "," + -3000 + ")");
		Thread.sleep(1000);

		// Click on service
		WebElement servicespage = driver.findElement(By.xpath("(//a[@class='ih-nav-link'])[1]"));
		servicespage.click();
		Thread.sleep(3000);
		// Click on Who we are
		WebElement click = driver.findElement(By.xpath("//div[@class='ih-nav-dropdown']"));
		click.click();
		Thread.sleep(3000);
		// Click on Careers

		WebElement careerspage = driver.findElement(By.linkText("Careers"));
		careerspage.click();
		Thread.sleep(4000);
		WebElement name2 = driver.findElement(By.xpath("(//input[@class='ih-form-control'])[1]"));
		name2.sendKeys("Reshma");
		Thread.sleep(1000);
		WebElement email2 = driver.findElement(By.xpath("(//input[@class='ih-form-control'])[2]"));
		email2.sendKeys("Reshmagarvare@12gmail.com");
		Thread.sleep(1000);
		WebElement phoneno2 = driver.findElement(By.xpath("(//input[@class='ih-form-control'])[3]"));
		phoneno2.sendKeys("9485762311");
		Thread.sleep(1000);
		WebElement select = driver.findElement(By.xpath("//select[@name='position']"));
		select.click();
		Thread.sleep(1000);
		Select s2 = new Select(select);
		s2.selectByVisibleText("Python AI/ML Intern");
		Thread.sleep(1000);

		// Click on Contact Us
		WebElement contactpage = driver.findElement(By.linkText("Contact Us"));
		contactpage.click();
		
		driver.quit();

	}

}
