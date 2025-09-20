package pagepkg;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class Home {
	
	WebDriver driver;
	JavascriptExecutor js; //Initialising JS driver
	
	@FindBy(xpath="//select[@id='saledistrict']")
	WebElement districtMenuButton; //District Menu
	
	@FindBy(xpath="//img[@alt='Kerala Property']")
	WebElement logo; //Company Logo
	
	@FindBy(xpath="//div[@class='property-listing']//div[1]//div[1]//a[1]")
	WebElement property; //Property selected
	
	@FindBy(xpath="//input[@placeholder='Name']")
	WebElement quickContactName; //Quick Contact Name Field
	
	@FindBy(xpath="//input[@placeholder='Phone']")
	WebElement quickContactPhone; //Quick Contact Phone Field
	
	@FindBy(xpath="//input[@placeholder='Email']")
	WebElement quickContactEmail; //Quick Contact Email field
	
	@FindBy(xpath="//textarea[@placeholder='Message']")
	WebElement quickContactAddress; //Quick contact address field
	
	@FindBy(xpath="//input[@value='Send']")
	WebElement quickContactSendButton; //Quick contact send field
	
	public Home(WebDriver driver)
	{	
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	public void homeTitle() //Print home page title
	{
		try
		{
			System.out.println("Checking for title");
			String title=driver.getTitle();
			System.out.println("Title is:"+title);
		}
		catch(Exception e)
		{
			Assert.fail("Fetching title failed: "+e.getMessage());
		}
	}
	public void logoCheck() //Check if logo is displayed
	{
		try
		{
		System.out.println("Checking for logo");
		Assert.assertTrue(logo.isDisplayed(),"Logo not present!");
		System.out.println("Logo found!");
		}
		catch (Exception e)
		{
			Assert.fail("Logo check method failed:"+e.getMessage());
		}
	}
	
	public void districtSelect(String district) //Select District
	{
		try
		{
			System.out.println("Selecting district: "+district);
			districtMenuButton.sendKeys(district);
			System.out.println("Selected district: "+district);
			
		}
		catch(Exception e)
		{
			Assert.fail("District selection failed: "+e.getMessage());
		}
	}
	
	public void viewDetails() //View details of property
	{
		try
		{
		System.out.println("Viewing details of property");
		js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView(true);", property);
		property.click();
		System.out.println("Entered details page");
		driver.navigate().back(); //Go back
		System.out.println("Back to home page");
		}
		catch(Exception e)
		{
			Assert.fail("Error in View Details method: "+e.getMessage());
		}
	}
	
	public void fillForm(String name,String phone,String email,String address) //Fill Quick Contact
	{
		try
		{
			System.out.println("Filling form");
			quickContactName.sendKeys(name);
			quickContactPhone.sendKeys(phone);
			quickContactEmail.sendKeys(email);
			quickContactAddress.sendKeys(address);
			quickContactSendButton.click();
			System.out.println("Form filled.");
		}
		catch(Exception e)
		{
			Assert.fail("Error in form fill: "+e.getMessage());
		}
		finally
		{
			System.out.println("Completed test run.");
		}
	}

	
	
}
	

