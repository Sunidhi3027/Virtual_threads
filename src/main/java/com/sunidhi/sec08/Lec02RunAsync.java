package com.sunidhi.sec08;


// runAsync Exexcutor
// factory method runAsync() is used to run a task asynchronously and returns a CompletableFuture that will be completed with the result of the task when it finishes. It is a convenient way to execute a task in a separate thread without blocking the main thread.

import com.sunidhi.util.CommonUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executors;

public class Lec02RunAsync {

    private static final Logger log = LoggerFactory.getLogger(Lec02RunAsync.class);

    static void main(String[] args) {
        log.info("main starts");
        runAsync()
                .thenRun(() -> log.info("runAsync completed"));   //asynchronusly run a task after the completion of the previous task

        log.info("main ends");
        CommonUtils.sleep(Duration.ofSeconds(2));
    }

    private static CompletableFuture<Void> runAsync(){
        log.info("method starts");

        var cf = CompletableFuture.runAsync(() -> {
            CommonUtils.sleep(Duration.ofSeconds(1));
            log.info("runAsync task completed");
        }, Executors.newVirtualThreadPerTaskExecutor());

        log.info("method ends");
        return cf;
    }


}
