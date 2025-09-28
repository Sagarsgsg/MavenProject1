package mavenpkgs.Amazone;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	WebDriver driver;
	
	
	@FindBy(id = "ap_email_login")
	WebElement UserName;

	public void Un() throws InterruptedException {
		Thread.sleep(4000);
		UserName.sendKeys("8123275819");
	}

	@FindBy(xpath = "//input[@class='a-button-input']")
	WebElement conti;

	public void Contienuee() throws InterruptedException {
		Thread.sleep(4000);
		conti.click();
	}

	@FindBy(name = "password")
	WebElement Password;

	public void Pass() throws InterruptedException {
		Thread.sleep(4000);
		Password.sendKeys("Madhusam@1.2.3");
	}

	@FindBy(xpath = "//span[@id='auth-signin-button']")
	WebElement signin;

	public void sigins() throws InterruptedException {
		Thread.sleep(4000);
		signin.click();

	}

	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
}