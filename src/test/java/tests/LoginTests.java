package tests;
import base.BaseTest;//driver setup
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;//testing
import org.testng.annotations.Test;
import pages.LoginPage;//what we're testing on

public class LoginTests extends BaseTest{

    private final String user_realname = "testuser";
    private final String user = "testuser1123@gmail.com";
    private final String pw = "password123";

    private LoginPage page;

    public LoginTests(){
        System.out.println("XXX");
    }

    @Test
    public void validLoginAndDeleteTest(){
        page = new LoginPage(driver);

        Assert.assertEquals(driver.getTitle(),"Automation Exercise");//successfully loading home page
        System.out.println(driver.getTitle());
        page.navToLogin();
        Assert.assertEquals(driver.getTitle(),"Automation Exercise - Signup / Login");//successfully loading login
        page.enterUsername(user);
        page.enterPassword(pw);
        page.clickLogin();

        WebElement target = driver.findElement(By.xpath("//*[text()=' Logged in as ']"));
        Assert.assertTrue(target.getText().contains(user_realname));
        //now to delete account to restart login test suite
        page.deleteAccount();
        target = driver.findElement(By.xpath("//*[text()='Account Deleted!']"));
        Assert.assertEquals(target.getText(), "ACCOUNT DELETED!");
    }
}
