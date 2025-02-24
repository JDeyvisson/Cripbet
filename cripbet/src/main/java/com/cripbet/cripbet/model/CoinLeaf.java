package com.cripbet.cripbet.model;

import java.util.Map;

public class CoinLeaf implements CoinComponent {
    private String id;
    private String name;
    private double price;
    private String currency;

    public CoinLeaf(String id, String name, double price, String currency) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.currency = currency;
    }

    @Override
    public Map<String, Object> getDetails() {
        return Map.of(
            "id", id,
            "name", name,
            "price", price,
            "currency", currency
        );
    }
}