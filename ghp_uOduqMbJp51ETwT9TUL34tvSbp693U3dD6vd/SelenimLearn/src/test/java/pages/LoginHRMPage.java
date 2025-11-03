package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class LoginHRMPage {
	WebDriver driver;

	@FindBy(xpath = "//*[@class='button-1 register-button']")
	WebElement register;

	// @FindBy(how = How.XPATH, using = "//*[@class='button-1 register-button']")
	// WebElement register;

	@FindBy(id = "gender-male")
	WebElement Gender;

	@FindBy(id = "FirstName")
	WebElement UserName;

	@FindBy(name = "LastName")
	WebElement secondName;

	@FindBy(id = "Email")
	WebElement mailId;

	@FindBy(id = "Password")
	WebElement password;

	@FindBy(id = "ConfirmPassword")
	WebElement confrmPass;

	@FindBy(name = "register-button")
	WebElement subRegister;
	
	 @FindBy(xpath = "//*[contains(@class,\"validation-summary-errors\")]/ul/li") WebElement ValidationErrpr;

	// Constructor

	public void LoginHRMPage(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	public void clickrigesterbutton() {
		register.click();
	}
	
	public void isEnableRegiterBtn() {
		boolean view = register.isEnabled();
		Assert.assertTrue(view);
	}

	public void clickongender() {
		Gender.click();
	}

	public void enterusername(String Usrn) {
		UserName.sendKeys(Usrn);
	}

	public void enterlastname(String Lsnm) {
		secondName.sendKeys(Lsnm);
	}

	public void entermailId(String EM) {
		mailId.sendKeys(EM);
	}

	public void enterpaswrd(String pswd) {
		password.sendKeys(pswd);
	}

	public void enterconfirmpass(String confPswd)
	{
		confrmPass.sendKeys(confPswd);

	}
	
	public void verifySubmitBtn() 
	{
		boolean view= subRegister.isDisplayed();
		Assert.assertTrue(view);
	}

	public void clickonsubmit() {
		subRegister.click();
	}

	public void VerifyErrorMessage()
	{
		
	String actualErrorMessage ="The specified email already exists"	;
	String ExpectedErrorMessage ="The specified email already exists";
	Assert.assertEquals(actualErrorMessage, ExpectedErrorMessage);
	
	System.out.println("Validation Error Mesage: "+ExpectedErrorMessage);
		
	}
	
}
