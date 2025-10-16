package pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
/*constructor
locator
action methods
*/

public class Loginpage extends Basepage {

	public Loginpage(WebDriver driver) {
		super(driver);
	}

    // ================= LOCATORS =================

    @FindBy(xpath = "//input[@name='email' and @placeholder='Email']")
    WebElement txtEmail;

    @FindBy(xpath = "//input[@name='password' and @placeholder='Password']")
    WebElement txtPassword;

    @FindBy(xpath = "//button[normalize-space()='Sign In']")
    WebElement btnLogin;

    // ================= ACTION METHODS =================
    public void setEmail(String email) {
        txtEmail.clear();
        txtEmail.sendKeys(email);
    }

    public void setPassword(String password) {
        txtPassword.clear();
        txtPassword.sendKeys(password);
    }

    public void clickLogin() {
        btnLogin.click();
    }

    // ================= COMBINED LOGIN METHOD =================
    public void loginToApp(String email, String password) {
        setEmail(email);
        setPassword(password);
        clickLogin();
    }
}


