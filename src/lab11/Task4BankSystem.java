
package lab11;

import java.util.Random;

// Bank Account class
class BankAccount {

    private int balance = 1000;

    // Deposit method
    public synchronized void deposit(int amount) {

        balance = balance + amount;

        System.out.println(
            Thread.currentThread().getName()
            + " deposited Rs. " + amount
            + " | Current Balance: " + balance
        );
    }

    // Withdrawal method
    public synchronized void withdraw(int amount) {

        if (balance >= amount) {

            balance = balance - amount;

            System.out.println(
                Thread.currentThread().getName()
                + " withdrew Rs. " + amount
                + " | Current Balance: " + balance
            );

        } else {

            System.out.println(
                Thread.currentThread().getName()
                + " attempted withdrawal of Rs. " + amount
                + " | Insufficient Balance!"
            );
        }
    }

    // Get current balance
    public synchronized int getBalance() {

        return balance;
    }
}

public class Task4BankSystem {

    public static void main(String[] args)
            throws InterruptedException {

        // Create shared bank account
        BankAccount account = new BankAccount();

        // Client 1
        Thread client1 = new Thread(new Runnable() {

            public void run() {

                Random random = new Random();

                for (int i = 0; i < 5; i++) {

                    int amount =
                        (random.nextInt(5) + 1) * 100;

                    if (random.nextBoolean()) {

                        account.deposit(amount);

                    } else {

                        account.withdraw(amount);
                    }
                }
            }
        }, "Client 1");

        // Client 2
        Thread client2 = new Thread(new Runnable() {

            public void run() {

                Random random = new Random();

                for (int i = 0; i < 5; i++) {

                    int amount =
                        (random.nextInt(5) + 1) * 100;

                    if (random.nextBoolean()) {

                        account.deposit(amount);

                    } else {

                        account.withdraw(amount);
                    }
                }
            }
        }, "Client 2");

        // Client 3
        Thread client3 = new Thread(new Runnable() {

            public void run() {

                Random random = new Random();

                for (int i = 0; i < 5; i++) {

                    int amount =
                        (random.nextInt(5) + 1) * 100;

                    if (random.nextBoolean()) {

                        account.deposit(amount);

                    } else {

                        account.withdraw(amount);
                    }
                }
            }
        }, "Client 3");

        // Start all clients
        client1.start();
        client2.start();
        client3.start();

        // Wait for all clients to finish
        client1.join();
        client2.join();
        client3.join();

        // Display final balance
        System.out.println("\nAll Transactions Completed!");

        System.out.println(
            "Final Bank Balance: Rs. "
            + account.getBalance()
        );
    }
}
