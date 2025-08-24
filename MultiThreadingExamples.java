// File: MultiThreadingExamples.java
// CS214 - Week 5 Tutorial
// Demonstrates multiple ways to create and use threads in Java

// 1. Implementing Runnable
class HelloRunnable implements Runnable {
    @Override
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println("[Runnable] Hello " + i);
            try { Thread.sleep(400); } catch (InterruptedException e) {}
        }
    }
}

class ByeRunnable implements Runnable {
    @Override
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println("[Runnable] Bye " + i);
            try { Thread.sleep(400); } catch (InterruptedException e) {}
        }
    }
}

// 2. Extending Thread class
class HelloThread extends Thread {
    @Override
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println("[Thread] Hello " + i);
            try { Thread.sleep(400); } catch (InterruptedException e) {}
        }
    }
}

class ByeThread extends Thread {
    @Override
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println("[Thread] Bye " + i);
            try { Thread.sleep(400); } catch (InterruptedException e) {}
        }
    }
}

public class MultiThreadingExamples {
    public static void main(String[] args) {

        System.out.println("=== Example 1: Runnable Interface ===");
        // Create objects of Runnable classes
        Runnable helloRunnable = new HelloRunnable();
        Runnable byeRunnable   = new ByeRunnable();

        // Pass them into Thread objects
        Thread r1 = new Thread(helloRunnable);
        Thread r2 = new Thread(byeRunnable);

        // Start both threads
        r1.start();
        r2.start();

        // Wait for them to finish
        try {
            r1.join();
            r2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("\n=== Example 2: Extending Thread Class ===");
        // Create and start threads directly
        Thread t1 = new HelloThread();
        Thread t2 = new ByeThread();

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("\n=== Example 3: Anonymous Runnable ===");
        Thread a1 = new Thread(() -> {
            for (int i = 1; i <= 3; i++) {
                System.out.println("[Anonymous] Hello " + i);
                try { Thread.sleep(400); } catch (InterruptedException e) {}
            }
        });

        Thread a2 = new Thread(() -> {
            for (int i = 1; i <= 3; i++) {
                System.out.println("[Anonymous] Bye " + i);
                try { Thread.sleep(400); } catch (InterruptedException e) {}
            }
        });

        a1.start();
        a2.start();

        try {
            a1.join();
            a2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("\n=== All threads completed ===");
    }
}
