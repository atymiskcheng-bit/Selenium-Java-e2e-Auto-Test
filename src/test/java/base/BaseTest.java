package base;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    protected WebDriver driver;
    @BeforeMethod
    public void setUp(){
        if(driver == null){
            WebDriverManager.chromedriver().setup();//browser setup
            driver = new ChromeDriver();//init driver
            driver.manage().window().maximize();//opens browser
            driver.get("https://automationexercise.com/");//access target site
        }
    }

    @AfterMethod
    public void tearDown(){
        if(driver != null)//null check
            driver.quit();
    }
}
