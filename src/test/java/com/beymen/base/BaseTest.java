package com.beymen.base;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

/**
 * Tüm test sınıfları için base sınıf
 */
public abstract class BaseTest {
    
    protected static final Logger logger = LogManager.getLogger(BaseTest.class);
    protected WebDriver driver;
    protected WebDriverWait wait;
    
    @BeforeEach
    public void setUp() {
        logger.info("Test başlatılıyor...");

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        logger.info("WebDriver başlatıldı");
    }
    
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            logger.info("Test tamamlandı, WebDriver kapatılıyor...");
            driver.quit();
        }
    }
    
    /**
     * Beymen ana sayfasını açar
     */
    protected void openBeymenHomePage() {
        driver.get("https://www.beymen.com");
        logger.info("Beymen ana sayfası açıldı");
    }
}
