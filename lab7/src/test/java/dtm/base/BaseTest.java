package dtm.base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.File;
import java.lang.reflect.Method;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public abstract class BaseTest {
    // ThreadLocal<WebDriver> để hỗ trợ parallel execution
    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();
    private static final DateTimeFormatter TS = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss_SSS");

    @BeforeMethod(alwaysRun = true)
    public void setUp(Method method) {
        // Khởi tạo ChromeDriver qua WebDriverManager
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        WebDriver driver = new ChromeDriver(options);
        DRIVER.set(driver);

        // maximize window, set implicit wait 10s
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Ghi log tên test đang chạy
        System.out.println("RUNNING: " + method.getDeclaringClass().getSimpleName() + "." + method.getName()
                + " | thread=" + Thread.currentThread().getId());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        try {
            // Nếu result là FAILURE → chụp screenshot lưu vào /screenshots/
            if (result.getStatus() == ITestResult.FAILURE) {
                saveScreenshot(result.getMethod().getMethodName());
            }
        } finally {
            // Đóng driver, remove ThreadLocal
            WebDriver driver = getDriver();
            if (driver != null) {
                driver.quit();
            }
            DRIVER.remove();
        }
    }

    public WebDriver getDriver() {
        // Trả về driver của thread hiện tại
        return DRIVER.get();
    }

    private void saveScreenshot(String testName) {
        WebDriver driver = getDriver();
        if (driver == null) {
            return;
        }
        if (!(driver instanceof TakesScreenshot)) {
            return;
        }

        try {
            Path dir = Paths.get("screenshots");
            Files.createDirectories(dir);
            String filename = testName + "_" + TS.format(LocalDateTime.now()) + ".png";
            Path target = dir.resolve(filename);

            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(src.toPath(), target, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Screenshot saved: " + target.toAbsolutePath());
        } catch (Exception e) {
            System.err.println("Screenshot error: " + e.getMessage());
        }
    }
}
