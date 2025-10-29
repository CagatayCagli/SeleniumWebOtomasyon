package com.beymen.pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.io.FileWriter;
import java.io.IOException;
import java.time.Duration;


public class ProductDetailPage {
    
    private static final Logger logger = LogManager.getLogger(ProductDetailPage.class);
    private final WebDriver driver;
    private final WebDriverWait wait;
    
    // Locators
    private static final By PRODUCT_NAME = By.cssSelector(".o-productDetail__name, .product-name, .item-name, .name, h1, h2, .title, [data-testid*='name']");
    private static final By PRODUCT_PRICE = By.cssSelector(".m-priceBox__salePrice, .price, .product-price, .item-price, [data-testid*='price'], .cost, [class*='price']");
    private static final By ADD_TO_CART_BUTTON = By.cssSelector(".m-addToCart__btn, .add-to-cart, .add-cart, button[class*='cart'], button[class*='add']");
    private static final By SIZE_SELECTION = By.cssSelector(".m-variation__item, .size-item, .size, [data-testid*='size'], .variation");
    
    public ProductDetailPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isProductDetailPageLoaded() {
        try {
            // Farklı locator'ları dene
            By[] nameSelectors = {
                By.cssSelector(".o-productDetail__name"),
                By.cssSelector(".product-name"),
                By.cssSelector(".item-name"),
                By.cssSelector(".name"),
                By.cssSelector("h1"),
                By.cssSelector("h2"),
                By.cssSelector(".title"),
                By.cssSelector("[data-testid*='name']")
            };
            
            WebElement productName = null;
            for (By selector : nameSelectors) {
                try {
                    productName = driver.findElement(selector);
                    if (productName.isDisplayed()) {
                        logger.info("Ürün detay sayfası element bulundu: " + selector);
                        break;
                    }
                } catch (Exception ignored) {
                    // Bu selector çalışmadı, bir sonrakini dene
                }
            }
            
            if (productName == null) {
                logger.error("Ürün detay sayfası elementleri bulunamadı");
                return false;
            }
            
            boolean isLoaded = productName.isDisplayed();
            logger.info("Ürün detay sayfası yüklendi: " + isLoaded);
            return isLoaded;
        } catch (Exception e) {
            logger.error("Ürün detay sayfası yüklenirken hata oluştu: " + e.getMessage());
            return false;
        }
    }
    

    public ProductInfo getProductInfo() {
        try {
            String productName = findProductName();
            String productPrice = findProductPrice();
            
            logger.info("Ürün bilgileri alındı: " + productName + " - " + productPrice);
            
            return new ProductInfo(productName, productPrice);
            
        } catch (Exception e) {
            logger.error("Ürün bilgileri alınırken hata oluştu: " + e.getMessage());
            return null;
        }
    }
    

    private String findProductName() {
        By[] nameSelectors = {
            By.cssSelector(".o-productDetail__name"),
            By.cssSelector(".product-name"),
            By.cssSelector(".item-name"),
            By.cssSelector(".name"),
            By.cssSelector("h1"),
            By.cssSelector("h2"),
            By.cssSelector(".title"),
            By.cssSelector("[data-testid*='name']")
        };
        
        for (By selector : nameSelectors) {
            try {
                WebElement nameElement = driver.findElement(selector);
                String name = nameElement.getText().trim();
                if (!name.isEmpty()) {
                    return name;
                }
            } catch (Exception ignored) {
                // Bu selector çalışmadı, bir sonrakini dene
            }
        }
        return "Ürün Adı Bulunamadı";
    }
    

    private String findProductPrice() {
        By[] priceSelectors = {
            By.cssSelector(".m-priceBox__salePrice"),
            By.cssSelector(".price"),
            By.cssSelector(".product-price"),
            By.cssSelector(".item-price"),
            By.cssSelector("[data-testid*='price']"),
            By.cssSelector(".cost"),
            By.cssSelector("[class*='price']")
        };
        
        for (By selector : priceSelectors) {
            try {
                WebElement priceElement = driver.findElement(selector);
                String price = priceElement.getText().trim();
                if (!price.isEmpty()) {
                    return price;
                }
            } catch (Exception ignored) {
                // Bu selector çalışmadı, bir sonrakini dene
            }
        }
        return "Fiyat Bulunamadı";
    }
    

    public void writeProductInfoToFile(ProductInfo productInfo) {
        try (FileWriter writer = new FileWriter("product-info.txt", true)) {
            writer.write("Ürün Adı: " + productInfo.getName() + "\n");
            writer.write("Ürün Fiyatı: " + productInfo.getPrice() + "\n");
            writer.write("----------------------------------------\n");
            writer.flush();
            logger.info("Ürün bilgileri dosyaya yazıldı");
        } catch (IOException e) {
            logger.error("Ürün bilgileri dosyaya yazılırken hata oluştu: " + e.getMessage());
        }
    }
    

    public void selectSize() {
        try {
            WebElement sizeElement = wait.until(driver -> driver.findElement(SIZE_SELECTION));
            if (sizeElement.isDisplayed()) {
                sizeElement.click();
                logger.info("Beden seçildi");
            }
        } catch (Exception e) {
            logger.info("Beden seçimi bulunamadı veya gerekli değil");
        }
    }
    

    public void addToCart() {
        try {
            WebElement addToCartButton = wait.until(driver -> driver.findElement(ADD_TO_CART_BUTTON));
            addToCartButton.click();
            logger.info("Ürün sepete eklendi");
        } catch (Exception e) {
            logger.error("Ürün sepete eklenirken hata oluştu: " + e.getMessage());
        }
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
