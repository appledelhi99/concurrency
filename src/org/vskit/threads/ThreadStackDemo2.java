package org.vskit.threads;

public class ThreadStackDemo2 {

    public static void main(String[] args) {
        methodOne();
        Thread t = new Thread(new MyRunnable(), "MyThread");
        t.start();
    }

    private static void methodOne() {
        System.out.println("In Method One");
    }

    static class MyRunnable implements Runnable {

        @Override
        public void run() {
            methodTwo();
        }

        private void methodTwo() {
            System.out.println("In Method Two");
        }
    }
}