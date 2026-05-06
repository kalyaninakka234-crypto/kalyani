package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.logging.Level;
// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases {
    ChromeDriver driver;
    WebDriverWait wait;

    /*
     * TODO: Write your tests here with testng @Test annotation.
     * Follow `testCase01` `testCase02`... format or what is provided in
     * instructions
     */
    @Test
    public void testCase01() {
        // 1.navigation to the form
        //google form 
        System.out.println("Opening Google Form");
        driver.get("https://forms.gle/wjPkzeSEk1CM7KgGA");
        // 2. textbox
        System.out.println("Entering name");
        WebElement name = wait.until(ExpectedConditions.elementToBeClickable((By.xpath("//input[@type='text']"))));
        name.click();
        name.sendKeys("Crio Learner");
        //3. textarea
        long epoch = System.currentTimeMillis() / 1000;
        WebElement textArea = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//textarea[@class='KHxj8b tL9Q4c']")));
        textArea.click();
        textArea.sendKeys("I want to be the best QA Engineer! " + epoch);
        //4. radio buttons
        List<WebElement> options = wait
                .until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@role='radio']")));
        for (WebElement option : options) {
            if (option.getText().contains("0 - 2")) {
                wait.until(ExpectedConditions.elementToBeClickable(option)).click();
                break;
            }
        }
        //5. checkboxes
        List<WebElement> checkboxes = wait
                .until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@role='checkbox']")));
        for (WebElement checkbox : checkboxes) {
            if (checkbox.getText().contains("Selenium") && checkbox.getText().contains("Java")
                    && checkbox.getText().contains("TestNG")) {
                wait.until(ExpectedConditions.elementToBeClickable(checkbox)).click();
                break;
            }
        }
        //6. dropdown
        WebElement dropDown = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='listbox']")));
        dropDown.click();
        WebElement option = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='listbox']")));
        option.click();
        System.out.println("Selected title: Ms");
        //7. date 
        LocalDate pastDate = LocalDate.now().minusDays(7);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String finalDate = pastDate.format(formatter);
        WebElement dateInput = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@type='date']")));
        dateInput.sendKeys(finalDate);
        System.out.println("Selected date: " + finalDate);

        //8. time 
        WebElement hour = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@aria-label='Hour']")));
        hour.clear();
        hour.sendKeys("07");
        WebElement minute = driver.findElement(By.xpath("//input[@aria-label='Minute']"));
        minute.clear();
        minute.sendKeys("30");
        
        //9 submit buttin
        WebElement submitButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Submit']")));
        submitButton.click();
         WebElement successMsg = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(text(),'Thanks for your response')]")));
            String message = successMsg.getText();
            System.out.println("Form Submission Message: " + message);

    }

    /*
     * Do not change the provided methods unless necessary, they will help in
     * automation and assessment
     */
    @BeforeTest
public void startBrowser() {

    System.setProperty("java.util.logging.config.file", "logging.properties");

    ChromeOptions options = new ChromeOptions();
    LoggingPreferences logs = new LoggingPreferences();

    logs.enable(LogType.BROWSER, Level.ALL);
    logs.enable(LogType.DRIVER, Level.ALL);

    options.setCapability("goog:loggingPrefs", logs);
    options.addArguments("--remote-allow-origins=*");

    System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY,
            "build/chromedriver.log");

    driver = new ChromeDriver(options);

    // Assigning value to class variable
    wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    driver.manage().window().maximize();
}

    @AfterTest
    public void endTest() {
        driver.close();
        driver.quit();

    }
}