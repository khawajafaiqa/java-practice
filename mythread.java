class MyThread extends Thread {

    public void run() {
        System.out.println("Thread is running");

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("Thread execution completed");
    }
}

class Main {
    public static void main(String[] args) {

        MyThread t = new MyThread();

        System.out.println("Thread created");

        t.start();

        System.out.println("Main method completed");
    }
}
