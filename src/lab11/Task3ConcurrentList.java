
package lab11;

import java.util.concurrent.CopyOnWriteArrayList;

public class Task3ConcurrentList {

    public static void main(String[] args)
            throws InterruptedException {

        // Create a thread-safe shared list
        CopyOnWriteArrayList<String> students =
                new CopyOnWriteArrayList<String>();

        // Add initial students
        students.add("Ali");
        students.add("Ahmed");
        students.add("Sara");

        // First writer thread
        Thread writer = new Thread(new Runnable() {

            public void run() {

                for (int i = 1; i <= 5; i++) {

                    students.add("Student" + i);

                    System.out.println(
                        "Added: Student" + i
                    );
                }
            }
        });

        // Reader thread
        Thread reader = new Thread(new Runnable() {

            public void run() {

                for (String student : students) {

                    System.out.println(
                        "Reading: " + student
                    );
                }
            }
        });

        // Second writer thread
        Thread writer2 = new Thread(new Runnable() {

            public void run() {

                students.add("Usman");
                students.add("Hassan");

                System.out.println(
                    "Second writer completed"
                );
            }
        });

        // Start all threads
        writer.start();
        reader.start();
        writer2.start();

        // Wait for all threads
        writer.join();
        reader.join();
        writer2.join();

        // Display final list
        System.out.println("\nFinal Student List:");
        System.out.println(students);
    }
}
