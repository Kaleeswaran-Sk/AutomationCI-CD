package Kaleeswaran.POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Kaleeswaran.Abstraction.Abstraction;

public class FinalPage extends Abstraction {

WebDriver driver;
	
	public FinalPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css="input[placeholder='Select Country']")
	WebElement country;
	
	@FindBy(xpath="//button[contains(@class,'ta-item')][2]")
	WebElement selectCountry;
	
	@FindBy(css="a[class*=submit]")
	WebElement submit;
	
	By countrydrop=By.cssSelector(".ta-results");
	
	
	public void selectCountry(String countryName) 
	{
	
		Actions a = new Actions(driver);
		a.sendKeys(country, countryName).build().perform();
		waitForElementToBeAppear(countrydrop);
		selectCountry.click();
	}
	
	public ConfirmationPage submitOrder() 
	
	{
	
		submit.click();
		return new ConfirmationPage(driver);
	}
	
	
	
	
	
	
	
	//Actions a = new Actions(driver);
//    
//    a.sendKeys(driver.findElement(By.cssSelector("input[placeholder='Select Country']")), "India").build().perform();
//    
//    wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
//    
//    driver.findElement(By.xpath("(//button[contains(@class,'ta-item')])[2]")).click();
//    driver.findElement(By.cssSelector("a[class*=submit]")).click();
}
