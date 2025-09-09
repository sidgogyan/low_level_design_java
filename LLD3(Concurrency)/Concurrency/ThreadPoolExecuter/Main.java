package ThreadPoolExecuter;

import java.util.Random;
import java.util.concurrent.*;

public class Main {

    static class CustomThreadFactory implements ThreadFactory{

        @Override
        public Thread newThread(Runnable r) {

            Thread t=new Thread(r);
            //t.setName("Siddharth Thread ");
            //t.setDaemon(true);
            //t.setPriority();
            return t;
        }
    }

    static class CustomRejectionPolicy implements  RejectedExecutionHandler{

        @Override
        public void rejectedExecution(Runnable r, ThreadPoolExecutor executor) {
            System.out.println("Task Rejected "+r.toString());
        }
    }
    public static void main(String[] args) {

        ThreadPoolExecutor executor=
                new ThreadPoolExecutor(
                3,
                5,
                5,
                TimeUnit.MINUTES,
                new ArrayBlockingQueue<>(5),
               new CustomThreadFactory(),
                new CustomRejectionPolicy());

        for(int i=0;i<=10;i++) {
            int finalI = i;
            executor.submit(() -> {
                try {
                    Thread.sleep(7000);
                    System.out.println("Thread "+Thread.currentThread().getName()+" is running On Task "+ finalI);
                } catch (Exception e) {
                    //
                }
            });
        }

        executor.shutdown();


    }


}
