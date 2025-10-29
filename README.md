# Beymen.com Selenium Web Otomasyon Projesi

Bu proje, Beymen.com e-ticaret sitesi için Selenium WebDriver kullanılarak yazılmış web otomasyon test projesidir.

## Proje Özellikleri

- **Java 11** programlama dili
- **Maven** proje yönetimi
- **Selenium WebDriver** web otomasyon
- **JUnit 5** test framework
- **Log4J 2** loglama
- **Page Object Pattern** tasarım deseni
- **OOP** prensiplerine uygun yapı

## Test Senaryosu

1. www.beymen.com sitesi açılır
2. Ana sayfanın açıldığı kontrol edilir
3. Arama kutucuğuna "şort" kelimesi girilir (Excel dosyasından)
4. Arama kutucuğuna girilen "şort" kelimesi silinir
5. Arama kutucuğuna "gömlek" kelimesi girilir (Excel dosyasından)
6. Klavye üzerinden "enter" tuşuna basılır
7. Sonuca göre sergilenen ürünlerden rastgele bir ürün seçilir
8. Seçilen ürünün ürün bilgisi ve tutar bilgisi txt dosyasına yazılır
9. Seçilen ürün sepete eklenir
10. Ürün sayfasındaki fiyat ile sepette yer alan ürün fiyatının doğruluğu karşılaştırılır
11. Adet arttırılarak ürün adedinin 2 olduğu doğrulanır
12. Ürün sepetten silinerek sepetin boş olduğu kontrol edilir

## Proje Yapısı

```
src/
├── main/
│   ├── java/
│   │   └── com/
│   │       └── beymen/
│   │           ├── base/
│   │           │   └── BaseTest.java
│   │           ├── pages/
│   │           │   ├── HomePage.java
│   │           │   ├── SearchResultsPage.java
│   │           │   ├── ProductDetailPage.java
│   │           │   └── CartPage.java
│   │           └── utils/
│   │               └── ExcelReader.java
│   └── resources/
│       └── log4j2.xml
└── test/
    ├── java/
    │   └── com/
    │       └── beymen/
    │           └── tests/
    │               └── BeymenTest.java
    └── resources/
        └── test-data.xlsx
```

## Gereksinimler

- Java 11 veya üzeri
- Maven 3.6 veya üzeri
- Chrome WebDriver

## Kurulum ve Çalıştırma

1. Projeyi klonlayın:
```bash
git clone <repository-url>
cd SeleniumWebOtomasyon
```

2. Maven bağımlılıklarını yükleyin:
```bash
mvn clean install
```

3. Testi çalıştırın:
```bash
mvn test
```

## Log Dosyaları

Test çalıştırma logları `logs/test-execution.log` dosyasında saklanır.

## Ürün Bilgileri

Seçilen ürünlerin bilgileri `product-info.txt` dosyasına yazılır.

## Notlar

- Test verileri `src/test/resources/test-data.xlsx` dosyasından okunur
- Chrome WebDriver otomatik olarak indirilir ve kullanılır
- Test sırasında ekran maksimize edilir ve bildirimler devre dışı bırakılır
