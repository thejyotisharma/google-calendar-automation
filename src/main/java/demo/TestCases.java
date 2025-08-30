package demo;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import com.github.dockerjava.api.model.Task;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;

import java.util.logging.Level;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;


public class TestCases {
    ChromeDriver driver;

    Wait<ChromeDriver> wait;

    public TestCases() {
        System.out.println("Constructor: TestCases");

        WebDriverManager.chromedriver().timeout(30).setup();
        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        // Set log level and type
        logs.enable(LogType.BROWSER, Level.INFO);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);

        // Connect to the chrome-window running on debugging port
        options.setExperimentalOption("debuggerAddress", "127.0.0.1:9222");

        // Set path for log file
        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "chromedriver.log");

        driver = new ChromeDriver(options);

        // Set browser to maximize and wait
        driver.manage().window().maximize();
        wait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(20))
                .pollingEvery(Duration.ofSeconds(1))
                .ignoring(Exception.class);
    }

    public void endTest() {
        System.out.println("End Test: TestCases");
        driver.close();
        driver.quit();

    }

    public void testCase01() {
        System.out.println("Start Test case: testCase01");
        driver.get("https://calendar.google.com/");
        String url = driver.getCurrentUrl();
        if (url.contains("calendar.")) {
            System.out.println("Url contains calendar");
        } else {
            System.out.println("Url do not contains calendar");
        }
        System.out.println("end Test case: testCase01");
    }

    private void wt(){
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void testCase02() {

        System.out.println("Start Test case: testCase02");

        new Actions(driver).sendKeys("w").perform();
        wt();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@jsname='jnPWCc']"))).click();
        wt();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[@data-viewkey='month']"))).click();
        wt();
        if(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@jsname='jnPWCc']"))).getText().equals("Month")){
            System.out.println("Month!!");
        }
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@data-datekey='28215']")));
        System.out.println("Month View Successful");
        wt();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@data-datekey='28203']"))).click();
        wt();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='Task']"))).click();

        WebElement title = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Add title and time']")));
        title.sendKeys("Crio INTV Task Automation");
        WebElement desc = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//textarea[@placeholder='Add description']")));
        desc.sendKeys("Crio INTV Calendar Task Automation");

        driver.findElement(By.xpath("//button[@jsname='x8hlje']")).click();

        System.out.println("end Test case: testCase02");
    }

    public void testCase03(){
        String newDesc = "Crio INTV Task Automation is a test suite designed for automating various tasks on the Google Calendar web application";
        System.out.println("Start Test case: testCase03");

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Crio INTV Task Automation']"))).click();
        wt();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@jsname='DyVDA']"))).click();
        wt();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//textarea[text()='Crio INTV Calendar Task Automation']"))).sendKeys(newDesc);
        wt();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@jsname='x8hlje']"))).click();
        wt();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Crio INTV Task Automation']"))).click();
        wt();

        String text = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("xDetDlgDesc"))).getText();
        if (text.equals(newDesc)){
            System.out.println("Test case finish: testCase03");
        }else{
            System.out.println("Test case failed: testCase03");
        }
    }

    public void testCase04(){
        System.out.println("Start Test case: testCase04");
        wt();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@jsname='VkLyEc']"))).click();
        System.out.println("Deleted!");

        WebElement alert = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='Task deleted']")));
        if (alert.isDisplayed() && alert.getText().equals("Task deleted")){
            System.out.println("Test case finish: testCase04");
        }else{
            System.out.println("Test case failed: testCase04");
        }
    }
}
