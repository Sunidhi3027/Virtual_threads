package com.sunidhi.sec07;

import com.sunidhi.sec07.externalservice.Client;
import com.sunidhi.util.CommonUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Lec07ScheduledExecutorWithVirtualThreads {

    private static final Logger log = LoggerFactory.getLogger(Lec07ScheduledExecutorWithVirtualThreads.class);

    static void main(String[] args) {
        scheduled();

    }

    //ScheduledExecutorService to schedule tasks at fixed rate or with fixed delay
    private static void scheduled(){
        var schedular = Executors.newSingleThreadScheduledExecutor();
        var executor = Executors.newVirtualThreadPerTaskExecutor();
        try(schedular;executor){
            schedular.scheduleAtFixedRate(() -> {
                executor.submit(() -> printProductInfo(1));
            },0,3, TimeUnit.SECONDS);

            CommonUtils.sleep(Duration.ofSeconds(15));
        }
    }

    private static void printProductInfo(int id){

        log.info("{} -> {}",id, Client.getProduct(id));
    }
}
