package com.beymen.pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;


public class HomePage {
    
    private static final Logger logger = LogManager.getLogger(HomePage.class);
    private final WebDriver driver;
    private final WebDriverWait wait;
    
    // Locators
    private static final By SEARCH_BOX = By.cssSelector("input[type='text'], input[placeholder*='ara'], input[placeholder*='Ara'], input[placeholder*='search'], .search-input, #search, [data-testid*='search'], input[name*='search'], input[class*='search']");
    private static final By SEARCH_BUTTON = By.cssSelector("button[type='submit'], .search-button, .btn-search");
    private static final By ACCEPT_COOKIES_BUTTON = By.cssSelector("#onetrust-accept-btn-handler, .cookie-accept, .accept-cookies, button[class*='accept']");
    
    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    

    private WebElement findSearchBox() {
        By[] searchBoxSelectors = {
            By.id("o-searchSuggestion__input"),
            By.cssSelector("input[type='text']"),
            By.cssSelector("input[placeholder*='ara']"),
            By.cssSelector("input[placeholder*='Ara']"),
            By.cssSelector("input[placeholder*='search']"),
            By.cssSelector(".search-input"),
            By.cssSelector("#search"),
            By.cssSelector("[data-testid*='search']"),
            By.cssSelector("input[name*='search']"),
            By.cssSelector("input[class*='search']")
        };
        
        for (By selector : searchBoxSelectors) {
            try {
                WebElement searchBox = driver.findElement(selector);
                if (searchBox.isDisplayed()) {
                    return searchBox;
                }
            } catch (Exception ignored) {
                // Bu selector çalışmadı, bir sonrakini dene
            }
        }
        return null;
    }
    

    public boolean isHomePageLoaded() {
        try {
            By[] searchBoxSelectors = {
                By.id("o-searchSuggestion__input"),
                By.cssSelector("input[type='text']"),
                By.cssSelector("input[placeholder*='ara']"),
                By.cssSelector("input[placeholder*='Ara']"),
                By.cssSelector("input[placeholder*='search']"),
                By.cssSelector(".search-input"),
                By.cssSelector("#search"),
                By.cssSelector("[data-testid*='search']"),
                By.cssSelector("input[name*='search']"),
                By.cssSelector("input[class*='search']")
            };
            
            WebElement searchBox = null;
            for (By selector : searchBoxSelectors) {
                try {
                    searchBox = driver.findElement(selector);
                    if (searchBox.isDisplayed()) {
                        logger.info("Arama kutusu bulundu: " + selector);
                        break;
                    }
                } catch (Exception ignored) {

                }
            }
            
            if (searchBox == null) {
                logger.error("Hiçbir arama kutusu locator'ı çalışmadı");
                return false;
            }
            
            boolean isLoaded = searchBox.isDisplayed();
            logger.info("Ana sayfa yüklendi: " + isLoaded);
            return isLoaded;
        } catch (Exception e) {
            logger.error("Ana sayfa yüklenirken hata oluştu: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Cookie kabul etme popup'ını kabul eder
     */
    public void acceptCookies() {
        try {
            WebElement acceptButton = wait.until(driver -> driver.findElement(ACCEPT_COOKIES_BUTTON));
            if (acceptButton.isDisplayed()) {
                acceptButton.click();
                logger.info("Cookie kabul edildi");
            }
        } catch (Exception e) {
            logger.info("Cookie popup bulunamadı veya zaten kabul edilmiş");
        }
    }
    

    public void enterSearchText(String searchText) {
        try {
            WebElement searchBox = findSearchBox();
            if (searchBox != null) {
                searchBox.clear();
                searchBox.sendKeys(searchText);
                logger.info("Arama kutusuna metin girildi: " + searchText);
            } else {
                logger.error("Arama kutusu bulunamadı");
            }
        } catch (Exception e) {
            logger.error("Arama kutusuna metin girilirken hata oluştu: " + e.getMessage());
        }
    }
    

    public void clearSearchText() {
        try {
            WebElement searchBox = findSearchBox();
            if (searchBox != null) {
                searchBox.clear();
                logger.info("Arama kutusu temizlendi");
            } else {
                logger.error("Arama kutusu bulunamadı");
            }
        } catch (Exception e) {
            logger.error("Arama kutusu temizlenirken hata oluştu: " + e.getMessage());
        }
    }
    

    public void searchWithEnter() {
        try {
            WebElement searchBox = findSearchBox();
            if (searchBox != null) {
                searchBox.sendKeys(Keys.ENTER);
                logger.info("Enter tuşu ile arama yapıldı");
            } else {
                logger.error("Arama kutusu bulunamadı");
            }
        } catch (Exception e) {
            logger.error("Enter tuşu ile arama yapılırken hata oluştu: " + e.getMessage());
        }
    }
}
