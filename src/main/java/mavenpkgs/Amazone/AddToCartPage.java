package mavenpkgs.Amazone;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AddToCartPage {
	WebDriver driver;
	
	@FindBy(id = "a-autoid-1-announce")
	WebElement Addtocart;
	
	

	public void add1() throws InterruptedException {
		Thread.sleep(4000);
		Addtocart.click();
		
	}



	



	

}
