package Kaleeswaran.POM;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Kaleeswaran.Abstraction.Abstraction;

public class CartPage extends Abstraction{

WebDriver driver;
	
	public CartPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css=".cartSection h3")
	List <WebElement> shopCartProducts;
	
	@FindBy(css=".totalRow button")
	WebElement checkoutButton;
	
	public Boolean cartProducts(String productName) 
	
	{
		
		Boolean match = shopCartProducts.stream().anyMatch(cp->cp.getText().equalsIgnoreCase(productName));
		return match;
	}
	
	
public FinalPage goToCheckOut()
{
	checkoutButton.click();
	FinalPage finalPage= new FinalPage(driver);
	return finalPage;
}
}
