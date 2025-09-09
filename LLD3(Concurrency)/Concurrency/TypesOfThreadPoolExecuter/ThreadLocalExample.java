package TypesOfThreadPoolExecuter;


import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ThreadLocalExample {
    public static void main(String[] args) {
        ThreadLocal<String> tlocal=new ThreadLocal<>();

        tlocal.set(Thread.currentThread().getName());

        ExecutorService es=Executors.newSingleThreadExecutor();
        es.execute(()->{
            tlocal.set(Thread.currentThread().getName());
            System.out.println("Line1 "+tlocal.get());
            tlocal.remove();
            System.out.println("Line2 "+tlocal.get());
        });

        System.out.println("Line3"+tlocal.get());
    }
}
