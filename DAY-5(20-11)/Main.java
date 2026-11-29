public class Main {
    public static void main(String[] args) {

        Thread t1 = new Thread(() -> {
            System.out.println("Order ready to pick");
        });

        Thread t2 = new Thread(() -> {
            System.out.println("Order ready to pick");
        });

        Thread t3 = new Thread(() -> {
            System.out.println("Order ready to pick");
        });

        t1.start();
        t2.start();
        t3.start();

        System.out.println("Ready to eat the food");
    }
}