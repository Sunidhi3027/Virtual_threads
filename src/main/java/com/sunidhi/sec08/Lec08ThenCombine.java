package com.sunidhi.sec08;

import com.sunidhi.util.CommonUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadLocalRandom;

public class Lec08ThenCombine {

    private static final Logger log = LoggerFactory.getLogger(Lec08ThenCombine.class);

    record Airfare(String airline, int price){}


    static void main(String[] args) {

        try(var executor = Executors.newVirtualThreadPerTaskExecutor()){

            var future1 = getDeltaAirfare(executor);
            var future2 = getFrontierAirfare(executor);

            var bestDeal = future1.thenCombine(future2, (a, b) -> a.price() <= b.price() ? a : b)
                    .thenApply(af -> new Airfare(af.airline(), (int) (af.price() * 0.9))) // add 10% discount to the best deal
                    .join();


            // wait for any of the futures to complete and return the result of the first completed future
            log.info("BestDeal ={}", bestDeal);
        }

    }

    private static CompletableFuture<Airfare> getDeltaAirfare(ExecutorService executor){
        return CompletableFuture.supplyAsync(()-> {
            var random = ThreadLocalRandom.current().nextInt(100,1000);
            CommonUtils.sleep(Duration.ofMillis(random));
            log.info("Delta airfare: ${}", random);
            return new Airfare("Delta", random);
        },executor);
    }

    private static CompletableFuture<Airfare> getFrontierAirfare(ExecutorService executor){
        return CompletableFuture.supplyAsync(()-> {
            var random = ThreadLocalRandom.current().nextInt(100,1000);
            CommonUtils.sleep(Duration.ofMillis(random));
            log.info("Frontier airfare: ${}", random);
            return new Airfare("Frontier", random);
        },executor);
    }
}
