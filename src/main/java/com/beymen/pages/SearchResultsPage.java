package com.beymen.pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;
import java.util.Random;


public class SearchResultsPage {
    
    private static final Logger logger = LogManager.getLogger(SearchResultsPage.class);
    private final WebDriver driver;
    private final WebDriverWait wait;
    
    // Locators
    private static final By PRODUCT_LIST = By.cssSelector(".o-productList__item, .product-item, .product-card, [data-testid*='product'], .item, .product");
    private static final By PRODUCT_NAME = By.cssSelector(".m-productCard__name, .product-name, .item-name, .name, h3, h4, .title, [data-testid*='name']");
    private static final By PRODUCT_PRICE = By.cssSelector(".m-productCard__price, .price, .product-price, .item-price, [data-testid*='price'], .cost");
    
    public SearchResultsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    

    public boolean areSearchResultsLoaded() {
        try {
            List<WebElement> products = wait.until(driver -> driver.findElements(PRODUCT_LIST));
            boolean isLoaded = !products.isEmpty();
            logger.info("Arama sonuçları yüklendi: " + products.size() + " ürün bulundu");
            return isLoaded;
        } catch (Exception e) {
            logger.error("Arama sonuçları yüklenirken hata oluştu: " + e.getMessage());
            return false;
        }
    }
    

    public ProductInfo selectRandomProduct() {
        try {
            List<WebElement> products = wait.until(driver -> driver.findElements(PRODUCT_LIST));
            
            if (products.isEmpty()) {
                logger.error("Hiç ürün bulunamadı");
                return null;
            }

            Random random = new Random();
            int randomIndex = random.nextInt(products.size());
            WebElement selectedProduct = products.get(randomIndex);

            String productName = findProductName(selectedProduct);
            String productPrice = findProductPrice(selectedProduct);
            
            logger.info("Rastgele ürün seçildi: " + productName + " - " + productPrice);

            selectedProduct.click();
            
            return new ProductInfo(productName, productPrice);
            
        } catch (Exception e) {
            logger.error("Rastgele ürün seçilirken hata oluştu: " + e.getMessage());
            return null;
        }
    }

    private String findProductName(WebElement product) {
        By[] nameSelectors = {
            By.cssSelector(".m-productCard__name"),
            By.cssSelector(".product-name"),
            By.cssSelector(".item-name"),
            By.cssSelector(".name"),
            By.cssSelector("h3"),
            By.cssSelector("h4"),
            By.cssSelector(".title"),
            By.cssSelector("[data-testid*='name']"),
            By.cssSelector("a")
        };
        
        for (By selector : nameSelectors) {
            try {
                WebElement nameElement = product.findElement(selector);
                String name = nameElement.getText().trim();
                if (!name.isEmpty()) {
                    return name;
                }
            } catch (Exception ignored) {

            }
        }
        return "Ürün Adı Bulunamadı";
    }
    

    private String findProductPrice(WebElement product) {
        By[] priceSelectors = {
            By.cssSelector(".m-productCard__price"),
            By.cssSelector(".price"),
            By.cssSelector(".product-price"),
            By.cssSelector(".item-price"),
            By.cssSelector("[data-testid*='price']"),
            By.cssSelector(".cost"),
            By.cssSelector("[class*='price']")
        };
        
        for (By selector : priceSelectors) {
            try {
                WebElement priceElement = product.findElement(selector);
                String price = priceElement.getText().trim();
                if (!price.isEmpty()) {
                    return price;
                }
            } catch (Exception ignored) {

            }
        }
        return "Fiyat Bulunamadı";
    }
    

    public static class ProductInfo {
        private final String name;
        private final String price;
        
        public ProductInfo(String name, String price) {
            this.name = name;
            this.price = price;
        }
        
        public String getName() {
            return name;
        }
        
        public String getPrice() {
            return price;
        }
    }
}
