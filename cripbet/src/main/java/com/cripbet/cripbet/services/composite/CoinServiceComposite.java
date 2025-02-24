package com.cripbet.cripbet.services.composite;

import com.cripbet.cripbet.model.CoinComponent;
import com.cripbet.cripbet.model.CoinComposite;
import com.cripbet.cripbet.model.CoinLeaf;
import com.cripbet.cripbet.CoinGeckoClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class CoinServiceComposite {

    @Autowired
    private CoinGeckoClient coinGeckoClient;

    public CoinComponent getTopCoinsInUSD(int limit) {
        List<Map<String, Object>> topCoins = coinGeckoClient.getTopCoins("usd", "market_cap_desc", limit, 1);
        CoinComposite composite = new CoinComposite();

        for (Map<String, Object> coinData : topCoins) {
            String id = (String) coinData.get("id");
            String name = (String) coinData.get("name");

            // Obtém o preço e converte para Double, independentemente do tipo numérico
            Object priceObj = coinData.get("current_price");
            double price;
            if (priceObj instanceof Integer) {
                price = ((Integer) priceObj).doubleValue();
            } else if (priceObj instanceof Double) {
                price = (Double) priceObj;
            } else if (priceObj instanceof Long) {
                price = ((Long) priceObj).doubleValue();
            } else if (priceObj instanceof Float) {
                price = ((Float) priceObj).doubleValue();
            } else {
                throw new IllegalStateException("Formato de preço inesperado para a criptomoeda: " + id);
            }

            composite.addCoin(new CoinLeaf(id, name, price, "usd"));
        }

        return composite;
    }

    public CoinComponent getCoinPrice(String coin, String currency) {
        Map<String, Object> priceData = coinGeckoClient.getCoinPrice(coin, currency);

        // Verifica se a resposta contém a criptomoeda solicitada
        if (!priceData.containsKey(coin)) {
            throw new IllegalArgumentException("Criptomoeda não encontrada: " + coin);
        }

        // Obtém o mapa de preços para a criptomoeda
        Object coinPriceData = priceData.get(coin);
        if (!(coinPriceData instanceof Map)) {
            throw new IllegalStateException("Formato de resposta inesperado para a criptomoeda: " + coin);
        }

        // Faz o cast seguro para Map<String, Object>
        Map<String, Object> currencyPrices = (Map<String, Object>) coinPriceData;

        // Verifica se a moeda solicitada existe no mapa de preços
        if (!currencyPrices.containsKey(currency)) {
            throw new IllegalArgumentException("Moeda não suportada: " + currency);
        }

        // Obtém o preço da moeda solicitada
        Object priceObj = currencyPrices.get(currency);

        // Converte o preço para Double, independentemente do tipo numérico
        double price;
        if (priceObj instanceof Integer) {
            price = ((Integer) priceObj).doubleValue();
        } else if (priceObj instanceof Double) {
            price = (Double) priceObj;
        } else if (priceObj instanceof Long) {
            price = ((Long) priceObj).doubleValue();
        } else if (priceObj instanceof Float) {
            price = ((Float) priceObj).doubleValue();
        } else {
            throw new IllegalStateException("Formato de preço inesperado para a moeda: " + currency);
        }

        return new CoinLeaf(coin, coin, price, currency);
    }

    public CoinComponent getCategorizedCoins() {
        // Cria a raiz da estrutura (composite principal)
        CoinComposite root = new CoinComposite();
    
        // IDs das criptomoedas para cada categoria
        List<String> mainCoinIds = List.of("bitcoin", "ethereum");
        List<String> altCoinIds = List.of("binancecoin", "cardano");
    
        // Busca os preços das criptomoedas principais
        Map<String, Object> mainCoinPrices = coinGeckoClient.getCoinPrice(
            String.join(",", mainCoinIds), "usd"
        );
    
        // Busca os preços das altcoins
        Map<String, Object> altCoinPrices = coinGeckoClient.getCoinPrice(
            String.join(",", altCoinIds), "usd"
        );
    
        // Cria a categoria "Moedas Principais" (composite)
        CoinComposite mainCoins = new CoinComposite();
        for (String coinId : mainCoinIds) {
            Map<String, Object> prices = (Map<String, Object>) mainCoinPrices.get(coinId);
            double price = convertToDouble(prices.get("usd"));
            mainCoins.addCoin(new CoinLeaf(coinId, coinId, price, "usd"));
        }
    
        // Cria a categoria "Altcoins" (composite)
        CoinComposite altCoins = new CoinComposite();
        for (String coinId : altCoinIds) {
            Map<String, Object> prices = (Map<String, Object>) altCoinPrices.get(coinId);
            double price = convertToDouble(prices.get("usd"));
            altCoins.addCoin(new CoinLeaf(coinId, coinId, price, "usd"));
        }
    
        // Adiciona as categorias à raiz
        root.addCoin(mainCoins);
        root.addCoin(altCoins);
    
        return root;
    }
    
    // Método auxiliar para converter qualquer tipo numérico para Double
    private double convertToDouble(Object value) {
        if (value instanceof Integer) {
            return ((Integer) value).doubleValue();
        } else if (value instanceof Double) {
            return (Double) value;
        } else if (value instanceof Long) {
            return ((Long) value).doubleValue();
        } else if (value instanceof Float) {
            return ((Float) value).doubleValue();
        } else {
            throw new IllegalStateException("Formato de preço inesperado: " + value);
        }
    }


}