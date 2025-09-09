package ThreadCreationRunnableInterface;

public class Main {
    public static void main(String[] args) {
        System.out.println("Main Thread Start "+Thread.currentThread().getName());
        Concurrency obj=new Concurrency();

        Thread t1=new Thread(obj);

        t1.start();

        System.out.println("Main Thread End "+Thread.currentThread().getName());
    }
}
