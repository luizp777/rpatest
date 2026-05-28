package com.nexum.rpatest.service;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.stereotype.Component;

import com.nexum.rpatest.domain.ProductResult;
import com.nexum.rpatest.util.WebDriverFactory;

@Component
public class MercadoLivreScraper {

    private final WebDriverFactory driverFactory;

    public MercadoLivreScraper(WebDriverFactory driverFactory) {
        this.driverFactory = driverFactory;
    }

    public List<ProductResult> scrape(String product) {
        List<ProductResult> results = new ArrayList<>();
        WebDriver driver = driverFactory.createDriver();

        try {
            driver.get("https://lista.mercadolivre.com.br/" + product.replace(" ", "-") + "_OrderId_PRICE_NoIndex_True");
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

            List<WebElement> produtos = wait.until(
                    ExpectedConditions.presenceOfAllElementsLocatedBy(By.cssSelector(".ui-search-layout__item")));

            for (WebElement produto : produtos) {
                try {
                    WebElement blocoPrecoAtual = produto.findElement(By.cssSelector("div.poly-price__current"));
                    String reais = blocoPrecoAtual.findElement(By.cssSelector(".andes-money-amount__fraction"))
                            .getText();

                    String centimos = "00";
                    try {
                        centimos = blocoPrecoAtual.findElement(By.cssSelector(".andes-money-amount__cents")).getText();
                    } catch (Exception ignored) {
                    }

                    Double price = Double.valueOf(reais + "." + centimos);

                    WebElement elementoLink = produto.findElement(By.cssSelector("a.poly-component__title"));

                    String link = elementoLink.getAttribute("href");

                    String adName = produto.findElement(By.cssSelector(".poly-component__title")).getText();

                    results.add(new ProductResult(product, adName, price, link, "Mercado Livre"));
                } catch (Exception e) {
                    System.out.println("Item pulado devido a uma falha na extração de dados.");
                }
            }
        } catch (Exception e) {
            System.err.println("Erro no Mercado Livre para " + product + ": " + e.getMessage());
        } finally {
            driver.quit(); 
        }
        return results;
    }
}