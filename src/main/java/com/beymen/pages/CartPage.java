package com.beymen.pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

/**
 * Sepet sayfası için Page Object sınıfı
 */
public class CartPage {
    
    private static final Logger logger = LogManager.getLogger(CartPage.class);
    private final WebDriver driver;
    private final WebDriverWait wait;
    
    // Locators
    private static final By CART_ICON = By.cssSelector(".o-header__userInfo--item[data-tracking-label='UserInfo_HeaderBasket'], .cart-icon, .basket-icon, [data-testid*='cart'], [data-testid*='basket']");
    private static final By PRODUCT_NAME_IN_CART = By.cssSelector(".m-basket__item .m-basket__item--name, .cart-item .item-name, .basket-item .product-name, .cart-product-name");
    private static final By PRODUCT_PRICE_IN_CART = By.cssSelector(".m-basket__item .m-basket__item--price, .cart-item .item-price, .basket-item .product-price, .cart-product-price");
    private static final By QUANTITY_INPUT = By.cssSelector(".m-basket__item .m-basket__item--quantity input, .cart-item .quantity input, .basket-item .quantity input, input[type='number']");
    private static final By REMOVE_PRODUCT_BUTTON = By.cssSelector(".m-basket__item .m-basket__item--remove, .cart-item .remove, .basket-item .remove, .remove-item, button[class*='remove']");
    private static final By EMPTY_CART_MESSAGE = By.cssSelector(".m-basket__empty, .cart-empty, .basket-empty, .empty-cart");
    
    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    

    public void goToCart() {
        try {
            By[] cartSelectors = {
                By.cssSelector(".o-header__userInfo--item[data-tracking-label='UserInfo_HeaderBasket']"),
                By.cssSelector(".cart-icon"),
                By.cssSelector(".basket-icon"),
                By.cssSelector("[data-testid*='cart']"),
                By.cssSelector("[data-testid*='basket']"),
                By.cssSelector("a[href*='cart']"),
                By.cssSelector("a[href*='basket']")
            };
            
            WebElement cartIcon = null;
            for (By selector : cartSelectors) {
                try {
                    cartIcon = driver.findElement(selector);
                    if (cartIcon.isDisplayed()) {
                        logger.info("Sepet ikonu bulundu: " + selector);
                        break;
                    }
                } catch (Exception ignored) {
                    // Bu selector çalışmadı, bir sonrakini dene
                }
            }
            
            if (cartIcon != null) {
                cartIcon.click();
                logger.info("Sepet sayfasına gidildi");
            } else {
                logger.error("Sepet ikonu bulunamadı");
            }
        } catch (Exception e) {
            logger.error("Sepet sayfasına gidilirken hata oluştu: " + e.getMessage());
        }
    }
    

    public String getProductPriceInCart() {
        try {
            // Farklı locator'ları dene
            By[] priceSelectors = {
                By.cssSelector(".m-basket__item .m-basket__item--price"),
                By.cssSelector(".cart-item .item-price"),
                By.cssSelector(".basket-item .product-price"),
                By.cssSelector(".cart-product-price"),
                By.cssSelector(".price"),
                By.cssSelector("[class*='price']")
            };
            
            WebElement priceElement = null;
            for (By selector : priceSelectors) {
                try {
                    priceElement = driver.findElement(selector);
                    if (priceElement.isDisplayed()) {
                        logger.info("Sepet fiyat elementi bulundu: " + selector);
                        break;
                    }
                } catch (Exception ignored) {
                    // Bu selector çalışmadı, bir sonrakini dene
                }
            }
            
            if (priceElement != null) {
                String price = priceElement.getText();
                logger.info("Sepetteki ürün fiyatı: " + price);
                return price;
            } else {
                logger.error("Sepet fiyat elementi bulunamadı");
                return "";
            }
        } catch (Exception e) {
            logger.error("Sepetteki ürün fiyatı alınırken hata oluştu: " + e.getMessage());
            return "";
        }
    }
    

    public boolean comparePrices(String productPagePrice, String cartPrice) {
        // Fiyatları temizle (TL, virgül vb. karakterleri kaldır)
        String cleanProductPrice = productPagePrice.replaceAll("[^0-9,]", "").replace(",", ".");
        String cleanCartPrice = cartPrice.replaceAll("[^0-9,]", "").replace(",", ".");
        
        boolean isEqual = cleanProductPrice.equals(cleanCartPrice);
        logger.info("Fiyat karşılaştırması: " + isEqual + " (Ürün: " + cleanProductPrice + ", Sepet: " + cleanCartPrice + ")");
        return isEqual;
    }
    

    public void increaseQuantity(int newQuantity) {
        try {
            WebElement quantityInput = wait.until(driver -> driver.findElement(QUANTITY_INPUT));
            quantityInput.clear();
            quantityInput.sendKeys(String.valueOf(newQuantity));
            logger.info("Ürün adedi " + newQuantity + " olarak ayarlandı");
        } catch (Exception e) {
            logger.error("Ürün adedi artırılırken hata oluştu: " + e.getMessage());
        }
    }
    

    public boolean verifyQuantity(int expectedQuantity) {
        try {
            WebElement quantityInput = wait.until(driver -> driver.findElement(QUANTITY_INPUT));
            String actualQuantity = quantityInput.getAttribute("value");
            boolean isCorrect = String.valueOf(expectedQuantity).equals(actualQuantity);
            logger.info("Adet kontrolü: " + isCorrect + " (Beklenen: " + expectedQuantity + ", Gerçek: " + actualQuantity + ")");
            return isCorrect;
        } catch (Exception e) {
            logger.error("Adet kontrol edilirken hata oluştu: " + e.getMessage());
            return false;
        }
    }
    

    public void removeProduct() {
        try {
            WebElement removeButton = wait.until(driver -> driver.findElement(REMOVE_PRODUCT_BUTTON));
            removeButton.click();
            logger.info("Ürün sepetten silindi");
        } catch (Exception e) {
            logger.error("Ürün sepetten silinirken hata oluştu: " + e.getMessage());
        }
    }
    

    public boolean isCartEmpty() {
        try {
            WebElement emptyMessage = wait.until(driver -> driver.findElement(EMPTY_CART_MESSAGE));
            boolean isEmpty = emptyMessage.isDisplayed();
            logger.info("Sepet boş mu: " + isEmpty);
            return isEmpty;
        } catch (Exception e) {
            logger.info("Sepet boş kontrolü yapılamadı: " + e.getMessage());
            return false;
        }
    }
}
