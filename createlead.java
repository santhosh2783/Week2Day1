package Week2.day1;

import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class createlead {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeOptions options = new ChromeOptions();
		options.addArguments("guest");
		ChromeDriver driver = new ChromeDriver(options);
		driver.get("http://leaftaps.com/opentaps/control/main");
		driver.manage().window().maximize();
		driver.findElement(By.id("username")).sendKeys("Demosalesmanager");
		driver.findElement(By.name("PASSWORD")).sendKeys("crmsfa");
		driver.findElement(By.className("decorativeSubmit")).click();
		driver.findElement(By.partialLinkText("CRM")).click();
		driver.findElement(By.partialLinkText("Leads")).click();
		driver.findElement(By.partialLinkText("Create Lead")).click();
		driver.findElement(By.id("createLeadForm_companyName")).sendKeys("CHENNAI");
		driver.findElement(By.id("createLeadForm_firstName")).sendKeys(("FIRST"));
		driver.findElement(By.id("createLeadForm_lastName")).sendKeys("LAST");
		driver.findElement(By.id("createLeadForm_generalProfTitle")).sendKeys("Titl");
		driver.findElement(By.className("smallSubmit")).click();
		String Titl = driver.getTitle();
		System.out.println(Titl);
		driver.close();			

	}

}
