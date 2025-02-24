package com.cripbet.cripbet.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class CoinComposite implements CoinComponent {
    private List<CoinComponent> coins = new ArrayList<>();

    public void addCoin(CoinComponent coin) {
        coins.add(coin);
    }

    @Override
    public Map<String, Object> getDetails() {
        List<Map<String, Object>> details = new ArrayList<>();
        for (CoinComponent coin : coins) {
            details.add(coin.getDetails());
        }
        return Map.of("coins", details);
    }
}