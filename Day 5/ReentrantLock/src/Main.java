import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

class Main {
    public static void main(String[] args) {

        Lock lock1 = new ReentrantLock();
        Lock lock2 = new ReentrantLock();

        Thread alice = new Thread(() -> {
            lock1.lock();
            try {
                System.out.println("Alice: Holding Pen...");
                System.out.println("Alice: Waiting for Paper...");

                lock2.lock();
                try {
                    System.out.println("Alice: got both pen and paper...");
                } finally {
                    lock2.unlock();
                }
            } finally {
                lock1.unlock();
            }
        });


        Thread bob = new Thread(() -> {
            lock1.lock();
            try {
                System.out.println("Bob: Holding Pen...");
                System.out.println("Bob: Waiting for Paper...");

                lock2.lock();
                try {
                    System.out.println("Bob: got both pen and paper...");
                } finally {
                    lock2.unlock();
                }
            } finally {
                lock1.unlock();
            }
        });

        alice.start();
        bob.start();
    }
}
