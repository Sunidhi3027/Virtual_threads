package com.sunidhi.sec07;

import com.sunidhi.sec07.externalservice.Client;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Lec05ConcurrencyLimit {

    private static final Logger log = LoggerFactory.getLogger(Lec05ConcurrencyLimit.class);


    static void main(String[] args) {
        //execute(Executors.newCachedThreadPool(),20);
        var factory = Thread.ofVirtual().name("sunidhi",1).factory();
        execute(Executors.newFixedThreadPool(3),20);
    }

    private static void execute(ExecutorService executorService, int taskCount){
        try(executorService){
            for (int i = 0; i < taskCount; i++) {
                int j=i;
                executorService.submit(() -> printProductInfo(j));
            }
            log.info("Submitted");
        }
    }


    private static void printProductInfo(int id){
        log.info("{} -> {}",id, Client.getProduct(id));
    }
}
