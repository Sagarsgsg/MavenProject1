package mavenpkgs.Amazone;

import org.testng.annotations.Test;

public class TestCase3_LoginSearchAddtoCartLogout extends BaseClass {
	
	@Test
	public void withValidCred() throws InterruptedException {
		
		HomePage h1 = new HomePage(driver);
		h1.accountListOver(driver);
		h1.signinHomepage(driver);
		
		
		
		LoginPage p1 = new LoginPage(driver);
		p1.Un();
		p1.Contienuee();
		p1.Pass();
		p1.sigins();
		
		h1.searchProd(driver);
		h1.add11();
		h1.accountListOver(driver);
		h1.signoutHomepage();
		
	
	}

}

