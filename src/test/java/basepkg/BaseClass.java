package basepkg;
import pagepkg.Home;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class BaseClass
{
	
	WebDriver driver;
	public Home home; 
	
	@BeforeTest
	public void setUp()
	{
		try
		{
		driver=new ChromeDriver();
		driver.get("https://www.keralaproperty.in"); //Open URL
		driver.manage().window().maximize();
		}
		catch(Exception e)
		{
			System.out.println("Error in setup method: "+e.getMessage());
		}
		
	}
	@BeforeMethod
	public void initialise() //Creating object of Home class
	{
		try 
		{
		home=new Home(driver);
		}
		catch(Exception e)
		{
			System.out.println("Error in initialise method: "+e.getMessage());
		}
	}
	
	@AfterTest
	public void tearDown() //Method to close everything
	{
		try
		{
		driver.quit();
		}
		catch(Exception e)
		{
			System.out.println("Error in Tear Down: "+e.getMessage());
		}
	}

}
