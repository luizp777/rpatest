package com.nexum.rpatest.service;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.stereotype.Component;

import com.nexum.rpatest.domain.ProductResult;
import com.nexum.rpatest.util.WebDriverFactory;

@Component
public class CasasBahiaScraper {

    private final WebDriverFactory driverFactory;

    public CasasBahiaScraper(WebDriverFactory driverFactory) {
        this.driverFactory = driverFactory;
    }

    public List<ProductResult> scrape(String product) {
        List<ProductResult> results = new ArrayList<>();
        WebDriver driver = driverFactory.createDriver();

        try {
            driver.get("https://www.casasbahia.com.br/");
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            
            By searchInputSelector = By.id("search-input");
            WebElement searchBox = wait.until(ExpectedConditions.elementToBeClickable(searchInputSelector));
            searchBox.clear();
            searchBox.sendKeys(product);
            searchBox.sendKeys(Keys.ENTER); 
            
            By cardSelector = By.xpath("//a[contains(@class, 'ProductCard')] | //div[contains(@data-testid, 'product-card')]//a");
            wait.until(ExpectedConditions.presenceOfElementLocated(cardSelector));
            
            List<WebElement> productCards = driver.findElements(cardSelector);

            for (WebElement card : productCards) {
                try {
                    String link = card.getAttribute("href");
                    String[] lines = card.getText().split("\n");
                    String adName = lines.length > 0 ? lines[0] : product; 
                    
                    WebElement priceElement = card.findElement(By.xpath(".//*[contains(@class, 'price') or contains(@data-testid, 'price')]"));
                    String cleanPrice = priceElement.getText().replaceAll("[^0-9,]", "").replace(",", ".");
                    
                    if (!cleanPrice.isEmpty()) {
                        double price = Double.parseDouble(cleanPrice);
                        results.add(new ProductResult(product, adName, price, link, "Casas Bahia"));
                    }
                } catch (Exception ignored) {}
            }
        } catch (Exception e) {
            System.err.println("Erro nas Casas Bahia para " + product + ": " + e.getMessage());
        } finally {
            driver.quit();
        }
        
        return results;
    }
}