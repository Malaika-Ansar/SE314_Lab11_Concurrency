
package lab11;

public class Task2Synchronization {

    // Shared counter
    static int counter = 0;

    // Synchronized method
    public static synchronized void increment() {

        counter++;
    }

    public static void main(String[] args)
            throws InterruptedException {

        // First thread
        Thread t1 = new Thread(new Runnable() {

            public void run() {

                for (int i = 0; i < 100; i++) {

                    increment();
                }
            }
        });

        // Second thread
        Thread t2 = new Thread(new Runnable() {

            public void run() {

                for (int i = 0; i < 100; i++) {

                    increment();
                }
            }
        });

        // Third thread
        Thread t3 = new Thread(new Runnable() {

            public void run() {

                for (int i = 0; i < 100; i++) {

                    increment();
                }
            }
        });

        // Start all threads
        t1.start();
        t2.start();
        t3.start();

        // Wait for all threads to finish
        t1.join();
        t2.join();
        t3.join();

        // Display final counter
        System.out.println("Final Counter: " + counter);
    }
}
