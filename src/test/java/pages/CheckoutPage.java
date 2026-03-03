package pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class CheckoutPage
{
	WebDriver driver;
	
	@FindBy(id="first-name")
	WebElement fname;
	
	@FindBy(id="last-name")
	WebElement lname;
	
	@FindBy(id="postal-code")
	WebElement postal;
	
	@FindBy(id="continue")
	WebElement contBtn;
	
	@FindAll({@FindBy(how = How.CSS,using="div.summary_info")})
	List<WebElement> summaryItems;
	
	@FindBy(id="finish")
	WebElement finishBtn;
	
	@FindBy(tagName="h2")
	WebElement tagName;
	
	public CheckoutPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void addressPage(String firstName,String lastName,String postalCode )
	{
		fname.sendKeys(firstName);
		lname.sendKeys(lastName);
		postal.sendKeys(postalCode);
		contBtn.click();
		
	}
		
	public void orderInfor()
	{
		//Printing Summary
		for(WebElement sumry: summaryItems )
		{
			System.out.println("Summary!!\n"+ sumry.getText());
		}
		finishBtn.click();
		
		Assert.assertTrue(tagName.isDisplayed());
	}
}
