package com.sunidhi.sec01;

import java.util.concurrent.CountDownLatch;

public class InboundOutboundTaskDemo {

    private static final int MAX_PLATFORM =10;
    private static final int MAX_VIRTUAL =20;

    public static void main(String[] args) throws InterruptedException {
       platformThreadDemo4();
        //virtualThreadDemo1();
    }
// Non-daemon platform threads - the application will wait for their completion.

    private static void platformThreadDemo1(){

        for(int i=0; i<MAX_PLATFORM ;i++){
            int j=i;
            Thread thread = new Thread(() -> Task.ioIntensive(j));
            thread.start();

        }
    }

    private static void platformThreadDemo2(){
        //Thread.Builder.OfPlatform builder = Thread.ofPlatform().name("Sundihi",1);
        var builder = Thread.ofPlatform().name("Sundihi",1);

        for(int i=0; i<MAX_PLATFORM ;i++){
            int j=i;
            Thread thread = builder.unstarted(() -> Task.ioIntensive(j));
            thread.start();

        }
    }

    //Daemon platform threads - the application will not wait for their completion.

    private static void platformThreadDemo3(){
        //Thread.Builder.OfPlatform builder = Thread.ofPlatform().name("Sundihi",1);
        var builder = Thread.ofPlatform().daemon().name("Sundihi-daemon",1);

        for(int i=0; i<MAX_PLATFORM ;i++){
            int j=i;
            Thread thread = builder.unstarted(() -> Task.ioIntensive(j));
            thread.start();
        }
    }
    // using countdown latch to wait for daemon threads to complete
    private static void platformThreadDemo4() throws InterruptedException {
        var latch = new CountDownLatch(MAX_PLATFORM);
        //Thread.Builder.OfPlatform builder = Thread.ofPlatform().name("Sundihi",1);
        var builder = Thread.ofPlatform().daemon().name("Sundihi-daemon",1);

        for(int i=0; i<MAX_PLATFORM ;i++){
            int j=i;
            Thread thread = builder.unstarted(() -> {
                Task.ioIntensive(j);
                latch.countDown();
            });
            thread.start();
        }
        latch.await();
    }


    // Virtual Threads using Thread.Builder.OfVirtual
    // virtual threads are daemon by default, you cannot create non-daemon virtual threads

    private static void virtualThreadDemo(){
        var builder = Thread.ofVirtual();

        for(int i=0; i<MAX_VIRTUAL ;i++){
            int j=i;
            Thread thread = builder.unstarted(() -> Task.ioIntensive(j));
            thread.start();
        }
    }

    //Applying CoountDownLatch with Virtual Threads

    private static void virtualThreadDemo1() throws InterruptedException {
        var latch = new CountDownLatch(MAX_VIRTUAL);
        var builder = Thread.ofVirtual();

        for(int i=0; i<MAX_VIRTUAL ;i++){
            int j=i;
            Thread thread = builder.unstarted(() -> {
                Task.ioIntensive(j);
                latch.countDown();
            });
            thread.start();
        }
        latch.await();
    }
}
