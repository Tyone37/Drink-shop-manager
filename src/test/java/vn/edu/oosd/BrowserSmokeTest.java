package vn.edu.oosd;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import static org.junit.jupiter.api.Assertions.assertTrue;

@Tag("selenium")
class BrowserSmokeTest {
    @Test
    void chromeCanInteractWithPage() {
        var options = new ChromeOptions().addArguments("--headless", "--window-size=1280,900");
        var driver = new ChromeDriver(options);
        try {
            driver.get("data:text/html,<input type='checkbox'>");
            var checkbox = driver.findElement(By.tagName("input"));
            checkbox.click();
            assertTrue(checkbox.isSelected());
        } finally {
            driver.quit();
        }
    }
}
