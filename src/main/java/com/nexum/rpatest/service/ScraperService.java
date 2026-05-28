package com.nexum.rpatest.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.nexum.rpatest.domain.ProductResult;

@Service
public class ScraperService {

    private final MercadoLivreScraper mercadoLivreScraper;
    private final CasasBahiaScraper casasBahiaScraper;

    public ScraperService(MercadoLivreScraper mercadoLivreScraper, CasasBahiaScraper casasBahiaScraper) {
        this.mercadoLivreScraper = mercadoLivreScraper;
        this.casasBahiaScraper = casasBahiaScraper;
    }

    public List<ProductResult> getTop3LowestPrices(String product) {
        List<ProductResult> allResults = new ArrayList<>();

        allResults.addAll(mercadoLivreScraper.scrape(product));
        allResults.addAll(casasBahiaScraper.scrape(product));

        return allResults.stream()
                .limit(3)
                .collect(Collectors.toList());
    }
}