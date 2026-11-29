public class priority {
    public static void main(String[] args) throws Exception {
        Thread t1=new Thread(()->{
            System.out.println("Thread 1 is running");
        });

        Thread t2=new Thread(()->{
            System.out.println("Thread 2 is running");
        });

        System.out.println(t1.getPriority());
        System.out.println(t2.getPriority());
        t1.start();
        t2.start();
    }
}
