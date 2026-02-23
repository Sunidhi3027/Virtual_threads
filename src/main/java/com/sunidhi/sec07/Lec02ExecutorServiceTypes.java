package com.sunidhi.sec07;

import com.sunidhi.util.CommonUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Lec02ExecutorServiceTypes {

    private static final Logger log = LoggerFactory.getLogger(Lec02ExecutorServiceTypes.class);

    public static void main(String[] args) {

        //execute(Executors.newSingleThreadExecutor(),3);  //single thread executor to execute tasks sequentially
        //execute(Executors.newFixedThreadPool(5),20);    //fixed thread pool to execute tasks in parallel with a fixed number of threads
        //execute(Executors.newCachedThreadPool(),200);   //platform threads to execute tasks in parallel with a dynamic number of threads-elastic thread pool
        //execute(Executors.newVirtualThreadPerTaskExecutor(),200);  //ExecutorService which creates VirtualThread per task
        scheduled();
    }

    //ScheduledExecutorService to schedule tasks at fixed rate or with fixed delay
    private static void scheduled(){
        try(var executorService = Executors.newSingleThreadScheduledExecutor()){
            executorService.scheduleAtFixedRate(() -> {
                log.info("Hello from scheduled task");
            },0,1, TimeUnit.SECONDS);

            CommonUtils.sleep(Duration.ofSeconds(5));
        }
    }

    private static void execute(ExecutorService executorService,int taskCount){
        try(executorService){
            for (int i = 0; i < taskCount; i++) {
                int j=i;
                executorService.submit(() -> ioTask(j));
            }
            log.info("Submitted");
        }
    }

    private static void ioTask(int i){
        log.info("Task Started: {}.Thread Info {}",i,Thread.currentThread());
        CommonUtils.sleep(Duration.ofSeconds(5));
        log.info("task ended: {}.Thread Info {}",i,Thread.currentThread());
    }
}
