public class cable {
    public static void main(String[] args) throws Exception {

        Runnable task1 = () -> {
            System.out.println("Cable task is running");
        };

        Thread t1 = new Thread(task1);

        t1.start();
    }
}