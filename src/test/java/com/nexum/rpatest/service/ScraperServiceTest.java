package com.nexum.rpatest.service;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import com.nexum.rpatest.domain.ProductResult;

@ExtendWith(MockitoExtension.class)
public class ScraperServiceTest {

    @Mock
    private MercadoLivreScraper mercadoLivreScraperMock;

    @Mock
    private CasasBahiaScraper casasBahiaScraperMock;

    @InjectMocks
    private ScraperService scraperService;

    @Test
    @DisplayName("Deve unificar as listas, ordenar pelo menor preço e retornar apenas os top 3")
    public void deveRetornarOsTop3MenoresPrecosOrdenados() {
        String produtoBuscado = "iPhone 15";

        List<ProductResult> resultadosML = List.of(
                new ProductResult(produtoBuscado, "iPhone 15 ML", 5000.0, "link", "Mercado Livre"),
                new ProductResult(produtoBuscado, "iPhone 15 ML", 4500.0, "link", "Mercado Livre")
        );

        List<ProductResult> resultadosCB = List.of(
                new ProductResult(produtoBuscado, "iPhone 15 CB", 4800.0, "link", "Casas Bahia"),
                new ProductResult(produtoBuscado, "iPhone 15 CB", 4200.0, "link", "Casas Bahia"), // O MENOR
                new ProductResult(produtoBuscado, "iPhone 15 CB", 6000.0, "link", "Casas Bahia")
        );

        when(mercadoLivreScraperMock.scrape(produtoBuscado)).thenReturn(resultadosML);
        when(casasBahiaScraperMock.scrape(produtoBuscado)).thenReturn(resultadosCB);

        List<ProductResult> top3 = scraperService.getTop3LowestPrices(produtoBuscado);

        assertEquals(3, top3.size(), "A lista deve conter exatamente 3 itens");

        assertEquals(4200.0, top3.get(0).price(), "O 1º menor preço deve ser 4200.0");
        assertEquals(4500.0, top3.get(1).price(), "O 2º menor preço deve ser 4500.0");
        assertEquals(4800.0, top3.get(2).price(), "O 3º menor preço deve ser 4800.0");
        
        assertEquals("Casas Bahia", top3.get(0).source());
        assertEquals("Mercado Livre", top3.get(1).source());
    }
}