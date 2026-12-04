
package lab11;

public class Task1Multithreading {

    public static void main(String[] args) {

        // Thread 1: Prints numbers from 1 to 10
        Thread t1 = new Thread(new Runnable() {

            public void run() {

                for (int i = 1; i <= 10; i++) {

                    System.out.println("Number: " + i);
                }
            }
        });

        // Thread 2: Prints squares from 1 to 10
        Thread t2 = new Thread(new Runnable() {

            public void run() {

                for (int i = 1; i <= 10; i++) {

                    System.out.println(
                        "Square of " + i + " = " + (i * i)
                    );
                }
            }
        });

        // Start both threads
        t1.start();
        t2.start();
    }
}
