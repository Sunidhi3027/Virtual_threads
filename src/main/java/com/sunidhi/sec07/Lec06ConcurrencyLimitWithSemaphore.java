package com.sunidhi.sec07;

import com.sunidhi.sec07.concurrencylimit.ConcurrencyLimiter;
import com.sunidhi.sec07.externalservice.Client;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Lec06ConcurrencyLimitWithSemaphore {

    private static final Logger log = LoggerFactory.getLogger(Lec06ConcurrencyLimitWithSemaphore.class);


    static void main(String[] args) throws Exception {
        var factory = Thread.ofVirtual().name("sunidhi",1).factory();
        var limiter = new ConcurrencyLimiter(Executors.newThreadPerTaskExecutor(factory),1);
        execute(limiter,20);

    }

    private static void execute(ConcurrencyLimiter concurrencyLimiter, int taskCount) throws Exception {
        try(concurrencyLimiter){
            for (int i = 1; i < taskCount; i++) {
                int j=i;
                concurrencyLimiter.submit(() -> printProductInfo(j));
            }
            log.info("Submitted");
        }
    }


    private static String printProductInfo(int id){
        var product = Client.getProduct(id);
        log.info("{} -> {}",id, product);
        return product;
    }
}
