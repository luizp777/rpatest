package com.nexum.rpatest.domain;

public record ProductResult(
        String searchedName, // O nome original da planilha
        String adName,       // O nome real do anúncio no site
        Double price,
        String link,
        String source        // "Mercado Livre" ou "Casas Bahia"
) implements Comparable<ProductResult> {

    @Override
    public int compareTo(ProductResult other) {
        return this.price.compareTo(other.price);
    }
    
    @Override
    public String toString() {
        return String.format("[%s] %s - R$ %.2f (Link: %s)", source, adName, price, link);
    }
}