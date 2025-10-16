package testcases;

import org.testng.annotations.Test;
import pageobjects.Loginpage;

public class TC_Login extends Testbase {


    @Test
    public void verify_loginpage()
    {
    	logger.info("Starting Login Test");
    	Loginpage lp = new Loginpage(driver);
    	lp.clickLogin();

    	  // Fetching values from config file
        String email = config.getProperty("loginemail");
        String password = config.getProperty("loginpassword");

        lp.loginToApp(email, password);

}
}
