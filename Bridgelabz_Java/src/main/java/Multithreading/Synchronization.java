package Multithreading;
/*
 * Class: Synchronization
 * Purpose: Demonstrates synchronization using multiple threads.
 * Class: dummy1
 * Purpose: Demonstrates synchronized methods and blocks.
 */

public class Synchronization {
    public static void main(String[] args) {
        // Create a shared object.
        dummy1 dummy=new dummy1();

        // Create two threads using the same object.
        Thread t1=new Thread(()->dummy.run());
        Thread t2=new Thread(()->dummy.run());

        // Start both threads.
        t1.start();
        t2.start();
    }
}


class dummy1 extends Thread {

    int x=10;

    // Only one thread can execute this method on the same object at a time.
    public synchronized void run() {

        // Locks the class-level object.
        synchronized (dummy1.class) {
            x+=50;
        }

        // Display thread name and updated value.
        System.out.println(Thread.currentThread().getName()+" "+x);
    }
}