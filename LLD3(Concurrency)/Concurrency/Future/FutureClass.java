package Future;

import java.util.concurrent.*;

public class FutureClass {

    public static void main(String[] args) {
        ThreadPoolExecutor executor=
                new ThreadPoolExecutor(2,3,5, TimeUnit.DAYS
                        ,new ArrayBlockingQueue<>(5));

        Future<?> future=executor.submit(()->{
            try {
                Thread.sleep(7000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("Task is running");
        });

        System.out.println(future.isDone());

        try {
            future.get(2,TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        } catch (TimeoutException e) {
            System.out.println("TimeOutException happend");
        }


        try {
            future.get();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        }


        System.out.println(future.isDone());

        executor.shutdown();


    }
}
