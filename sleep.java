class MyThread extends Thread {

    static Object lock = new Object();

    public void run() {

        synchronized (lock) {

            System.out.println(Thread.currentThread().getName()
                    + " acquired the lock");

            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                System.out.println(e);
            }

            System.out.println(Thread.currentThread().getName()
                    + " released the lock");
        }
    }
}

class sleep {

    public static void main(String[] args) throws InterruptedException {

        MyThread t1 = new MyThread();
        MyThread t2 = new MyThread();

        t1.setName("Thread A");
        t2.setName("Thread B");

        t1.start();

        Thread.sleep(500);

        t2.start();

        Thread.sleep(500);

        System.out.println("Thread B State: " + t2.getState());
    }
}
