package org.multithreading.deadlock;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        Thread t1 = new Thread(() -> {
            synchronized (String.class) {
                try {
                    Thread.sleep(10);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                synchronized (Integer.class) {
                    System.out.println("T1 prints...!");
                }
            }
        });

        Thread t2 = new Thread(() -> {
            synchronized (Integer.class) {
                synchronized (String.class) {
                    System.out.println("T2 prints...!");
                }
            }
        });

        t1.start();
        t2.start();


        // This is a classic deadlock problem... If the ordering of acquiring lock is not linear,
        // Deadlock occurs
    }

}
