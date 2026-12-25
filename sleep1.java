class sleep1 {

    public static void main(String[] args) {

        Object lock = new Object();

        synchronized (lock) {
            System.out.println("Inside synchronized block");
        }

    }
}
