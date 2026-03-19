import javax.swing.*;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

class Main {
    static void main() {
        Lock pen = new ReentrantLock();
        Lock paper = new ReentrantLock();

        Thread alice = new Thread(() -> {
            boolean isAcquired = false;
            while (!isAcquired) {
                if (pen.tryLock()) {
                    try {
                        System.out.println("Alice holding the pen...");
                        if (paper.tryLock()) {
                            try {
                                System.out.println("Alice holding both paper and pen");
                                isAcquired = true;
                            } finally {
                                paper.unlock();
                            }
                        } else {
                            System.out.println("Paper is busy so he is dropping pen");
                        }
                    } finally {
                        pen.unlock();
                    }
                }
            }
        });

        Thread bob = new Thread(() -> {
            boolean isAcquired = false;
            while (!isAcquired) {
                if (paper.tryLock()) {
                    try {
                        System.out.println("bob holding the paper");
                        if (pen.tryLock()) {
                            try {
                                System.out.println("Bob got the both paper and pen...");
                                isAcquired = true;
                            } finally {
                                pen.unlock();
                            }
                        } else {
                            System.out.println("Bob is dropping paper because pen is busy");
                        }
                    } finally {
                        paper.unlock();
                    }
                }
            }
        });

        alice.start();
        bob.start();
    }
}