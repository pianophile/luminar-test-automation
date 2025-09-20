package testpkg;
import basepkg.BaseClass;
import org.testng.annotations.*;

public class TestClass extends BaseClass{

	@Test (priority=1)
	public void titlePrint() //Call Title Print Method
	{
		try
		{
		home.homeTitle();
		}
		catch(Exception e)
		{
			System.out.println("Error in title print call method "+e.getMessage());
		}
	}
	@Test(priority=3)
	public void districtSelection() //Call District Selection Method
	{
		try
		{
			home.districtSelect("Ernakulam");
		}
		catch(Exception e)
		{
			System.out.println("Error in district selection call:"+e.getMessage());
		}
	}
	@Test(priority=4)
	public void viewDetailsCall()
	{
		try
		{
			home.viewDetails();
		}
		catch(Exception e)
		{
			System.out.println("Error in View Details Call "+e.getMessage());
		}
	}
	
	@Test(priority=5)
	public void quickContactFill()
	{
		try
		{
			home.fillForm("Jeswin", "8075041513", "jeswinrajukottackal123@gmail.com", "Kottackal, Mookkannur");
		}
		catch(Exception e)
		{
			System.out.println("Error in Quick Contact call: "+e.getMessage());
		}
	}
	
	@Test (priority=2)
	public void logoPresent()
	{
		try
		{
		home.logoCheck();
		}
		catch(Exception e)
		{
			System.out.println("Error in Logo Check call:"+e.getMessage());
		}
	}
}
