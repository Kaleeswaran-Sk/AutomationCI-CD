package Kaleeswaran.Tests;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Kaleeswaran.POM.CartPage;
import Kaleeswaran.POM.ConfirmationPage;
import Kaleeswaran.POM.FinalPage;
import Kaleeswaran.POM.LoginPage;
import Kaleeswaran.POM.ProductsPage;

import Kaleeswaran.TestComponents.BaseTest;
import Kaleeswaran.TestComponents.Retry;
import io.github.bonigarcia.wdm.WebDriverManager;

public class ErrorValidation extends BaseTest {

	
		
		
		
		
		@Test (groups= {"ErrorHandling"}, retryAnalyzer=Retry.class)
		
		public void loginError() throws IOException, InterruptedException {
		//Login page
			
			loginPage.loginApp("kaleghe@gmail.com", "Kalee@123");
			
			loginPage.getErrorMessage();
			
			Assert.assertEquals("Incorrect email or password.", loginPage.getErrorMessage());
		}
		@Test
		
		public void errsubmitOrder() throws InterruptedException {
			//Login page
				String productName="ZARA COAT 3";
			
			ProductsPage productsPage = loginPage.loginApp("kalees@gmail.com", "Kalees@123");
			
			//ProductPage
			
			List<WebElement> products = productsPage.getProductList();
			productsPage.addToCart(productName);
			CartPage cartPage = productsPage.goToCartPage();
			Boolean match = cartPage.cartProducts("ZARA COAT 33");
			Assert.assertFalse(match);
		}
}
//		
//		
//		}
//		
//		
//	    
//	    Actions a = new Actions(driver);
//	    
//	    a.sendKeys(driver.findElement(By.cssSelector("input[placeholder='Select Country']")), "India").build().perform();
//	    
//	    wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
//	    
//	    driver.findElement(By.xpath("(//button[contains(@class,'ta-item')])[2]")).click();
//	    driver.findElement(By.cssSelector("a[class*=submit]")).click();
//	    
//	   String confirmMessage = driver.findElement(By.cssSelector(".hero-primary")).getText();
//	    
//	   //confirmMessage.equalsIgnoreCase("Thankyou for the order.");
//	  
//	   Assert.assertTrue( confirmMessage.equalsIgnoreCase("Thankyou for the order."));
	   
	 
		

	


