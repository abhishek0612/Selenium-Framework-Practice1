package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	private WebDriver driver;

	public LoginPage(WebDriver driver) {

		this.driver = driver;
		  PageFactory.initElements(driver, this);
		
	}
      
	
	@FindBy(id="Email")
	WebElement usernameTextbox;
	//private By usernameTextbox = By.id("Email");

	@FindBy(id="Password")
	WebElement passwordTextbox;
	//private By passwordTextbox = By.id("Password");


	@FindBy(xpath="//button[contains(text(),'Log in')]")
	WebElement loginButton;
	//private By loginButton = By.xpath("//button[contains(text(),'Log in')]");

	public void enterusername(String username) {
		//driver.findElement(usernameTextbox).clear();
       //driver.findElement(usernameTextbox).sendKeys(username);;
		usernameTextbox.sendKeys("username");
	}

	public void enterpassword(String password) {
		//driver.findElement(passwordTextbox).clear();
      //driver.findElement(passwordTextbox).sendKeys(password);;
		passwordTextbox.sendKeys("password");
	}
	
	public void clicklogin() {
		
		//driver.findElement(loginButton).click();
		loginButton.click();
	}

}