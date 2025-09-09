package ThreadCreationRunnableInterface;

public class Concurrency implements Runnable{
    @Override
    public void run() {
        System.out.println("MultiThreading Is Easy "+Thread.currentThread().getName());
    }
}
