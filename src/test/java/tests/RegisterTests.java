package tests;
import base.BaseTest;
import pages.RegisterPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RegisterTests extends BaseTest {

    private final String user_realname = "testuser";
    private final String user = "testuser1123@gmail.com";
    private final String pw = "password123";

    private RegisterPage page;

    public RegisterTests(){
    }
    @Test
    public void registerUserTest(){
        page = new RegisterPage(driver);

        Assert.assertEquals(driver.getTitle(),"Automation Exercise");//successfully loading home page
        page.navToLogin();
        Assert.assertEquals(driver.getTitle(),"Automation Exercise - Signup / Login");
        page.enterName(user_realname);
        page.enterEmailToRegister(user);
        page.clickSignUp();
        WebElement target = driver.findElement(By.xpath("//*[text()='Enter Account Information']"));
        Assert.assertEquals(target.getText(),"ENTER ACCOUNT INFORMATION");//inside register page now
        //fill out register page: title, name, email, pass, DoB, first, last, compay, addr, addr2, county, state, city, zip, number
        page.enterAccountTitle();
        page.enterRegisterName(user_realname);
        page.enterRegisterPassword(pw);
        page.enterDoBDay();
        page.enterDoBMonth();
        page.enterDoBYear();
        page.enterFirstName(user_realname);
        page.enterLastName("useruser");
        page.enterCompany("Electric");
        page.enterAddr1("1234 Main St");
        page.enterAddr2("56");
        page.enterCountry();
        page.enterState("CA");
        page.enterCity("Beverly Hills");
        page.enterZip("90210");
        page.enterMobile("1231231234");
        //select checkboxes
        page.checkOptIns();
        //click create/register
        page.submitRegistration();
        //Verify ACCOUNT CREATED!
        target = driver.findElement(By.xpath("//*[text()='Account Created!']"));
        Assert.assertTrue(target.getText().contains("ACCOUNT CREATED!"));
        //click continue
        page.clickContinue();
        //Verify Logged in as
        target = driver.findElement(By.xpath("//*[text()=' Logged in as ']"));
        Assert.assertTrue(target.getText().contains(user_realname));
        //Logout
        page.clickLogOut();
    }
}
