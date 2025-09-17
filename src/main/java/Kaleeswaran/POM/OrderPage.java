package Kaleeswaran.POM;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Kaleeswaran.Abstraction.Abstraction;

public class OrderPage extends Abstraction{



WebDriver driver;
	
	public OrderPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css="tr td:nth-child(3)")
	List <WebElement> orderLists;
	
	
	public Boolean orderLists(String productName) 
	
	{
		
		Boolean match = orderLists.stream().anyMatch(cp->cp.getText().equalsIgnoreCase(productName));
		return match;
	}
	
	

}
