package mavenpkgs.Amazone;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

	WebDriver driver;

	@FindBy(xpath = "//span[@class='nav-line-2 ']")
	WebElement accountlist;

	public void accountListOver(WebDriver driver) {
		Actions A1 = new Actions(driver);
		A1.moveToElement(accountlist).perform();
	}

	@FindBy(xpath = "//span[@class='nav-action-inner']")
	WebElement signin;

	public void signinHomepage(WebDriver driver) {
		signin.click();
	}

	@FindBy(xpath = "//input[@id='twotabsearchtextbox']")
	WebElement search;

	public void searchProd(WebDriver driver) {
		search.sendKeys("Toys" + Keys.ENTER);
	}

	@FindBy(id = "a-autoid-1-announce")
	WebElement Addtocart;

	public void add11() {
		Addtocart.click();
	}

	@FindBy(xpath = "//span[text()='Sign Out']")
	WebElement signout;

	public void signoutHomepage() {
		signout.click();
	}

	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public void add1() {
		// TODO Auto-generated method stub
		
	}

	
}
