package com.sunidhi.sec08.aggregator;

import com.sunidhi.sec07.externalservice.Client;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

public class AggregatorService {


    private final ExecutorService executorService;

    public AggregatorService(ExecutorService executorService) {
        this.executorService = executorService;
    }

    public ProductDTO getProductDTO(int id) {
        var product = CompletableFuture.supplyAsync(() -> Client.getProduct(id))
                .exceptionally(ex -> "product-not-found");
        var rating = CompletableFuture.supplyAsync(() -> Client.getRating(id))
                .exceptionally(ex -> -1)
                .orTimeout (750, TimeUnit.MILLISECONDS)
                .exceptionally(ex -> -2);
        return new ProductDTO(id,product.join(),rating.join());
    }
}
