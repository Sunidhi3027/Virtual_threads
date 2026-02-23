package com.sunidhi.sec03;

import com.sunidhi.util.CommonUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.CountDownLatch;

public class CPUTaskDemo {

    private static final Logger log = LoggerFactory.getLogger(CPUTaskDemo.class);

    private static final int TASKS_COUNT = 3 * Runtime.getRuntime().availableProcessors();
    //private static final int TASKS_COUNT =5;

    static void main(String[] args){

        log.info("Tasks count = {}",TASKS_COUNT);

        for (int i = 0; i < 3 ; i++) {
             var totalTimeTaken = CommonUtils.timer(() -> demo(Thread.ofVirtual()));
            log.info("Total time taken for virtual threads = {} ms", totalTimeTaken);
            totalTimeTaken = CommonUtils.timer(() -> demo(Thread.ofPlatform()));
            log.info("Total time taken for platform threads = {} ms", totalTimeTaken);
        }


        System.out.println("Available processors = " +
                Runtime.getRuntime().availableProcessors());
    }

    private static void demo (Thread.Builder builder){
        var latch = new CountDownLatch(TASKS_COUNT);
        for (int i=1 ;i <= TASKS_COUNT;i++){
            builder.start(() -> {
                Task.cpuIntensive(40);
                latch.countDown();
            });
        }
        try {
            latch.await();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
