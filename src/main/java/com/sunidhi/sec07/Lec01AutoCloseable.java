package com.sunidhi.sec07;

import com.sunidhi.util.CommonUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.concurrent.Executors;

// ExecutorService now extends AutoCloseable, so we can use try with resources to close it automatically

public class Lec01AutoCloseable {

    private static final Logger log = LoggerFactory.getLogger(Lec01AutoCloseable.class);

    public static void main(String[] args){


// METHOD 1: Traditional ExecutorService usage
// --------------------
// In this approach, we explicitly create the ExecutorService
// and MANUALLY shut it down after submitting tasks.
//
// This was the standard approach before Java 19+
// and is still valid if you need fine-grained lifecycle control.


   /*  var executorService = Executors.newSingleThreadExecutor();
       executorService.submit(Lec01AutoCloseable::task);
       log.info("submitted task to executor service");

    // We MUST remember to shut down the executor service to free resources.
    // We MUST explicitly shut down the executor
    // Otherwise the JVM may keep running

       executorService.shutdown();
   */

// METHOD 2: Modern approach using try-with-resources
// --------------------
// Since Java 19+, ExecutorService extends AutoCloseable.
// This allows automatic shutdown using try-with-resources.
//
// This is the RECOMMENDED approach for most use cases.

        try(var executorService = Executors.newSingleThreadExecutor()){
            executorService.submit(Lec01AutoCloseable::task);
            executorService.submit(Lec01AutoCloseable::task);
            executorService.submit(Lec01AutoCloseable::task);
            log.info("submitted task to executor service");
        }


    }

    private static void task(){
        CommonUtils.sleep(Duration.ofSeconds(1));
        log.info("task executed");
    }
}
