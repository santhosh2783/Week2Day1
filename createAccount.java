package Week2.day1;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class createAccount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub	
		ChromeOptions options=new ChromeOptions();
		options.addArguments("guest");
		ChromeDriver driver = new ChromeDriver(options);
		driver.get("http://leaftaps.com/opentaps/control/main");
		driver.manage().window().maximize();
		driver.findElement(By.id("username")).sendKeys("Demosalesmanager");
		driver.findElement(By.name("PASSWORD")).sendKeys("crmsfa");
		driver.findElement(By.className("decorativeSubmit")).click();
		driver.findElement(By.partialLinkText("CRM")).click();
		driver.findElement(By.linkText("Accounts")).click();
		//driver.findElement(By.id("ext-gen643")).click();Why is this not Accepting this Code
		driver.findElement(By.linkText("Create Account")).click();
		driver.findElement(By.id("accountName")).sendKeys("SANTY");
		//driver.findElement(By.id("ext-gen593")).sendKeys("SELENIUM AUTOMATION TESTER");Why is this not Accepting this Code
		driver.findElement(By.name("description")).sendKeys("SELENIUM AUTOMATION TESTER");
		driver.findElement(By.name("numberEmployees")).sendKeys("5");
		driver.findElement(By.id("officeSiteName")).sendKeys("Leaf Taps");
		driver.findElement(By.className("smallSubmit")).click();
		String Titl = driver.getTitle();
		System.out.println(Titl);
		//driver.manage().window().minimize();
		driver.close();
		
	}

}
