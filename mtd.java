// Aim of the Experiment: Program to demonstrate Multithreading

// Define a class that extends Thread

class MyThread extends Thread {

    public void run() {

        // Code that runs in a separate thread
        for (int i = 1; i <= 5; i++) {
            System.out.println("Thread 1: " + i);

            try {
                Thread.sleep(1000); // Pause for 1 second

            } catch (InterruptedException e) {
                System.out.println(e);

            }
        }
    }
}

public class mtd {
    public static void main(String[] args) {

        // Create an instance of MyThread
        MyThread t1 = new MyThread();

        // Start the thread
        t1.start();

        // Code in the main thread

        for (int i = 1; i <= 5; i++) {
            System.out.println("Main Thread: " + i);

            try {
                Thread.sleep(1000); // Pause for 1 second
            } catch (InterruptedException e) {

                System.out.println(e);
            }
        }

    }

}
