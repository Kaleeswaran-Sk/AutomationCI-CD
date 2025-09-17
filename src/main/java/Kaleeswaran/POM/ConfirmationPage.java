package Kaleeswaran.POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Kaleeswaran.Abstraction.Abstraction;

public class ConfirmationPage extends Abstraction {

WebDriver driver;
	
	public ConfirmationPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	
	
	@FindBy(css=".hero-primary")
	WebElement confirmMessage;
	
	public String getText() 
	{
		return confirmMessage.getText();
		
		
		
	}
	
	
	
	
//	   String confirmMessage = driver.findElement(By.cssSelector(".hero-primary")).getText();
//    
//   //confirmMessage.equalsIgnoreCase("Thankyou for the order.");
//  
//   Assert.assertTrue( confirmMessage.equalsIgnoreCase("Thankyou for the order."));
}
