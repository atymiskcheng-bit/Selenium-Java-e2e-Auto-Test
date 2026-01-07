package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;
import utils.WaitUtils;

public class RegisterPage extends LoginPage {
    private WebDriver driver;
    private By day = By.name("days");
    private By month = By.name("months");
    private By year = By.name("years");
    private By newsletter = By.id("newsletter");
    private By offers = By.id("optin");
    private By firstname = By.id("first_name");
    private By lastname = By.id("last_name");
    private By company = By.id("company");
    private By addr1 = By.id("address1");
    private By addr2 = By.id("address2");
    private By country = By.id("country");
    private By state = By.id("state");
    private By city = By.id("city");
    private By zip = By.id("zipcode");
    private By mobilenum = By.id("mobile_number");
    private By createSubmit = By.cssSelector("[data-qa='create-account']");

    public RegisterPage(WebDriver driver){
        super(driver);
        this.driver = driver;
    }
    //--------------------------------Registration Page-----------------------------
    public void enterAccountTitle(){
        WaitUtils.waitForElementVisible(driver, By.id("id_gender2"));
        driver.findElement(By.id("id_gender2")).click();
    }

    public void enterRegisterName(String target){
        WaitUtils.waitForElementVisible(driver, By.id("name"));
        driver.findElement(By.name("name")).sendKeys(target);
    }

    public void enterRegisterPassword(String target){
        WaitUtils.waitForElementVisible(driver, By.id("password"));
        driver.findElement(By.id("password")).sendKeys(target);
    }

    public void enterDoBDay(){
        WaitUtils.waitForElementVisible(driver, day);
        Select select = new Select(driver.findElement(day));
        select.selectByVisibleText("1");
    }

    public void enterDoBMonth(){
        WaitUtils.waitForElementVisible(driver, month);
        Select select = new Select(driver.findElement(month));
        select.selectByVisibleText("January");
    }

    public void enterDoBYear(){
        WaitUtils.waitForElementVisible(driver, year);
        Select select = new Select(driver.findElement(year));
        select.selectByVisibleText("1961");
    }

    public void checkOptIns(){
        //WaitUtils.waitForElementVisible(driver, newsletter);
        driver.findElement(newsletter).click();
        //WaitUtils.waitForElementVisible(driver, offers);
        driver.findElement((offers)).click();
    }

    public void enterFirstName(String target){
        WaitUtils.waitForElementVisible(driver, firstname);
        driver.findElement(firstname).sendKeys(target);
    }

    public void enterLastName(String target){
        WaitUtils.waitForElementVisible(driver, lastname);
        driver.findElement(lastname).sendKeys(target);
    }

    public void enterCompany(String target){
        WaitUtils.waitForElementVisible(driver, company);
        driver.findElement(company).sendKeys(target);
    }

    public void enterAddr1(String target){
        WaitUtils.waitForElementVisible(driver, addr1);
        driver.findElement(addr1).sendKeys(target);
    }

    public void enterAddr2(String target){
        WaitUtils.waitForElementVisible(driver, addr2);
        driver.findElement(addr2).sendKeys(target);
    }

    public void enterCity(String target){
        WaitUtils.waitForElementVisible(driver, city);
        driver.findElement(city).sendKeys(target);
    }

    public void enterCountry(){
        WaitUtils.waitForElementVisible(driver, country);
        Select select = new Select(driver.findElement(country));
        select.selectByVisibleText("United States");
    }

    public void enterState(String target){
        WaitUtils.waitForElementVisible(driver, state);
        driver.findElement(state).sendKeys(target);
    }

    public void enterZip(String target){
        WaitUtils.waitForElementVisible(driver, zip);
        driver.findElement(zip).sendKeys(target);
    }

    public void enterMobile(String target){
        WaitUtils.waitForElementVisible(driver, mobilenum);
        driver.findElement(mobilenum).sendKeys(target);
    }

    public void submitRegistration(){
        WaitUtils.waitForElementVisible(driver, createSubmit);
        driver.findElement(createSubmit).click();
    }

    public void clickContinue(){
        By cont = By.cssSelector("[data-qa='continue-button']");
        WaitUtils.waitForElementVisible(driver,cont);
        driver.findElement(cont).click();
    }

    public void clickLogOut(){
        driver.findElement(By.xpath("//a[@href='/logout']")).click();
    }
}
