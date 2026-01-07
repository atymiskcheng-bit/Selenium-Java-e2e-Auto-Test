package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class LoginPage {
    private WebDriver driver;
    private By usernameInput = By.cssSelector("[data-qa='login-email']");
    private By passwordInput = By.name("password");
    private By loginButton = By.cssSelector("[data-qa='login-button']");
    private By nameField = By.name("name");
    private By emailRegister = By.cssSelector("[data-qa='signup-email']");
    private By signUpButton = By.cssSelector("[data-qa='signup-button']");

    public LoginPage(WebDriver driver){
        this.driver = driver;
    }

    public void enterName(String target){
        WaitUtils.waitForElementVisible(driver, nameField);
        driver.findElement(nameField).sendKeys(target);
    }

    public void enterEmailToRegister(String target){
        WaitUtils.waitForElementVisible(driver, emailRegister);
        driver.findElement(emailRegister).sendKeys(target);
    }

    public void clickSignUp(){
        WaitUtils.waitForElementVisible(driver, signUpButton);
        driver.findElement(signUpButton).click();
    }

    public void enterUsername(String username){
        WaitUtils.waitForElementVisible(driver, usernameInput);
        driver.findElement(usernameInput).sendKeys(username);//finds username input and inputs designated string
    }

    public void enterPassword(String pass){
        WaitUtils.waitForElementVisible(driver, passwordInput);
        driver.findElement(passwordInput).sendKeys(pass);
    }

    public void clickLogin(){
        WaitUtils.waitForElementVisible(driver, loginButton);
        driver.findElement(loginButton).click();//finds login button and clicks on it
    }

    public void navToLogin(){
        driver.findElement(By.xpath("//a[@href='/login']")).click();
    }

    public void deleteAccount(){
        driver.findElement(By.xpath("//a[@href='/delete_account']")).click();
    }

}
