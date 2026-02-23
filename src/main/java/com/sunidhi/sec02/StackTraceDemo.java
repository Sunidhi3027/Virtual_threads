package com.sunidhi.sec02;

import com.sunidhi.util.CommonUtils;

import java.time.Duration;

public class StackTraceDemo {

    static void main(String[] args) {
        demo(Thread.ofPlatform());
       // demo(Thread.ofVirtual());

        CommonUtils.sleep(Duration.ofSeconds(2));

    }

    private static void demo(Thread.Builder builder){
        for (int i = 1; i <=20; i++){
            int j =i;
            builder.start(() -> Task.execute(j));
        }
    }

}
