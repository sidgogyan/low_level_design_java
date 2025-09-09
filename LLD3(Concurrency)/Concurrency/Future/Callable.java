package Future;

import java.util.concurrent.*;

public class Callable {
    public static void main(String[] args) {
        ThreadPoolExecutor executor=
                new ThreadPoolExecutor(2,3,5, TimeUnit.DAYS
                ,new ArrayBlockingQueue<>(5));


        Future <String> future=executor.submit(()->{
            return "Callable Return This String";
        });

        try {
            String res= future.get();
            System.out.println(res);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        }

       executor.shutdown();
    }
}
