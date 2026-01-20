package com.crm.BaseClass;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.*;

import com.crm.FileUtility.ReadFromProperty;
import com.crm.pom.HomePagePom;
import com.crm.pom.LoginPom;

public class HomePageBase {
	public static WebDriver driver;
	
@BeforeClass
public void preCondition() throws IOException
{
	
//	String browser = ReadFromProperty.readProperty("browser");
	String url = ReadFromProperty.readProperty("url");
	String browser = "Chrome";      driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	if(browser.equalsIgnoreCase("chrome")) 
	{
		driver=new ChromeDriver();
	}
	else if(browser.equalsIgnoreCase("firefox"))
	{
		driver=new FirefoxDriver();
	}
	else if(browser.equalsIgnoreCase("edge"))
	{
		driver=new EdgeDriver();
	}
	else if(browser.equalsIgnoreCase("safari"))
	{
		driver=new SafariDriver();
	}
	else {
		driver=new ChromeDriver();
	}
	
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get(url);
	
	
}
@BeforeMethod
public void login() throws IOException 
{
	String username = ReadFromProperty.readProperty("username");
	String password = ReadFromProperty.readProperty("password");
	LoginPom log = new LoginPom(driver);
	log.username().sendKeys(username);
	log.password().sendKeys(password);
	log.loginButton().click();
}
@AfterMethod
public void logout() {
	HomePagePom home = new HomePagePom(driver);
	home.profile_icon().click();
	home.logout().click();
	
}

@AfterClass
public void postCondition() {
driver.quit();	
}




}