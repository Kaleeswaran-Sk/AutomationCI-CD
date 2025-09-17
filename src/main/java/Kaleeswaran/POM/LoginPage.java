package Kaleeswaran.POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Kaleeswaran.Abstraction.Abstraction;

public class LoginPage extends Abstraction {
	
	WebDriver driver;
	
	public LoginPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	//driver.get("https://rahulshettyacademy.com/client/#/auth/login");
	
	@FindBy(id="userEmail")
	WebElement useremail;
	
	@FindBy(id="userPassword")
	WebElement passwordEle;
	
	@FindBy(id="login")
	WebElement login;
	
	@FindBy(xpath="/html[1]/body[1]/div[1]/div[1]/div[1]")
	WebElement errorMessage;
	
	
					
					
	
	public void goTo()
	{
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
	}

	public ProductsPage loginApp(String usermail, String password)
	{
		useremail.sendKeys(usermail);
		passwordEle.sendKeys(password);
		login.click();
		ProductsPage productsPage = new ProductsPage(driver);
		return productsPage;
	}
	public String getErrorMessage()
	{
		waitForWebElementToBeAppear(errorMessage);
		return errorMessage.getText();
	}

	
		//driver.findElement(By.id("userEmail")).sendKeys("kalee@gmail.com");
				//driver.findElement(By.id("userPassword")).sendKeys("Kalee@123");
				//driver.findElement(By.id("login")).click();
				
	
	

}
