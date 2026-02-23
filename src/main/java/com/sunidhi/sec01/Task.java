package com.sunidhi.sec01;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

public class Task {

    private static final Logger log = LoggerFactory.getLogger(Task.class);

    public static void ioIntensive(int i){

        try{
           // log.info("starting I/O Task {}",i);
            log.info("starting I/O Task {}.Thread Info :{}",i, Thread.currentThread());
            Thread.sleep(Duration.ofSeconds(10));
            log.info("ending I/O Task {}Thread Info :{}",i, Thread.currentThread());
        }catch (InterruptedException e) {
            throw new RuntimeException(e);
        }


    }

}
