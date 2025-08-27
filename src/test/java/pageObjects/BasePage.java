package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class BasePage {

	WebDriver driver;
	
	public BasePage (WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}
		
}	
		
		
		/*NOTE
		What PageFactory.initElements(driver, this) Does:
			It tells Selenium to look for the @FindBy elements in the current class (this).

			It initializes those elements so they can be used in your tests.

			Without this line, usernameField, passwordField, and loginButton would remain null.
				
	*/
	

