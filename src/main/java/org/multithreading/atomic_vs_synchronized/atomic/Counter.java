package org.multithreading.atomic_vs_synchronized.atomic;

import java.util.concurrent.atomic.AtomicInteger;

public class Counter {
//    static AtomicInteger counter = new AtomicInteger(0);
    static int counter = 0;
    void increment() {

//        counter.incrementAndGet();
        synchronized (Counter.class) {
            counter++;
        }
    }
}
