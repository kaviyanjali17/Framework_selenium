package com.ecommerce_app.tests;
 
import java.io.IOException;
 
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import com.ecommerce_app.Base.BaseTest;
import com.ecommerce_app.pages.Loginpage;
import com.ecommerce_app.utilities.ExcelUtilities;
import com.ecommerce_app.utilities.ScreenshotUtilities;
 
public class Login_ecommerce_app extends BaseTest{
	
	 static String projectpath=System.getProperty("user.dir")  ;
	@Test(dataProvider="logindata")
	public void verifylogin(String username, String password) throws IOException
	
	{    driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		test=extent.createTest("login with the user:"+username);
		Loginpage obj=new Loginpage(driver);
		obj.enterusername(username);
		obj.enterpassword(password);
		obj.clickonbutton();
		
		if(obj.dashisdisplayed())
		
		{
			test.pass("Login is sucess for user:"+username).addScreenCaptureFromPath(ScreenshotUtilities.capturescreen(driver, "Verify login pass"));
			
		}
		else
			test.fail(" login unsuccess for the user:"+username).addScreenCaptureFromPath(ScreenshotUtilities.capturescreen(driver, "Verify login fail"));
	
	
	if((driver.getTitle()).equals("orange"))
	{
		test.pass("title is matched").addScreenCaptureFromPath(ScreenshotUtilities.capturescreen(driver, "TitleMatch"));
	}
	else
		    test.fail("title is not matched").addScreenCaptureFromPath(ScreenshotUtilities.capturescreen(driver, "TitleMismatch"));

 
	}
	@DataProvider
	public Object[][] logindata() throws IOException
	{
		return ExcelUtilities.getdata(projectpath+"\\src\\test\\resources\\Ecommerce_app_Testdata\\data.xlsx", "Sheet1");
	}
 
}