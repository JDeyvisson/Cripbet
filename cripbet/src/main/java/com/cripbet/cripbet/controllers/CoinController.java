package com.cripbet.cripbet.controllers;

import com.cripbet.cripbet.model.CoinComponent;
import com.cripbet.cripbet.services.composite.CoinServiceComposite;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/v1/coins")
@Tag(name = "Coin Controller", description = "Endpoints para buscar informações de criptomoedas")
public class CoinController {

    @Autowired
    private CoinServiceComposite coinServiceComposite;

    @GetMapping("/top-coins")
    @Operation(summary = "Obter top 3 criptomoedas em dólar", description = "Retorna as 3 criptomoedas mais valiosas em dólar americano.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Retorna as 3 criptomoedas mais valiosas com sucesso."),
        @ApiResponse(responseCode = "500", description = "Erro interno no servidor.")
    })
    public Map<String, Object> getTop3CoinsInUSD() {
        CoinComponent topCoins = coinServiceComposite.getTopCoinsInUSD(3);
        return topCoins.getDetails();
    }

    @GetMapping("/price/{coin}/{currency}")
    @Operation(summary = "Obter preço de uma criptomoeda", description = "Retorna o preço de uma criptomoeda em uma moeda específica.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Retorna o preço da criptomoeda com sucesso."),
        @ApiResponse(responseCode = "400", description = "ID ou moeda inválidos."),
        @ApiResponse(responseCode = "404", description = "Criptomoeda não encontrada."),
        @ApiResponse(responseCode = "500", description = "Erro interno no servidor.")
    })
    public Map<String, Object> getCoinPrice(
            @Parameter(description = "ID da criptomoeda (ex: bitcoin)") @PathVariable String coin,
            @Parameter(description = "Moeda para conversão (ex: usd)") @PathVariable String currency) {
        CoinComponent coinPrice = coinServiceComposite.getCoinPrice(coin, currency);
        return coinPrice.getDetails();
    }

    @GetMapping("/categorized")
    @Operation(summary = "Obter criptomoedas categorizadas", description = "Retorna uma estrutura hierárquica de criptomoedas agrupadas por categoria.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Estrutura hierárquica retornada com sucesso."),
        @ApiResponse(responseCode = "500", description = "Erro interno no servidor.")
    })
    public Map<String, Object> getCategorizedCoins() {
        CoinComponent categorizedCoins = coinServiceComposite.getCategorizedCoins();
        return categorizedCoins.getDetails();
    }
}