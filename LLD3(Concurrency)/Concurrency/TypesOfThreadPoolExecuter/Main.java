package TypesOfThreadPoolExecuter;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.Future;

public class Main {


    public static void main(String[] args) {
//
//      ExecutorService executor = Executors.newFixedThreadPool(2);
//
//
//        ExecutorService cacheExecuter = Executors.newCachedThreadPool();
//
//        ExecutorService singleThreadExecuter=Executors.newSingleThreadExecutor();


//        ForkJoinPool forkJoinPool=ForkJoinPool.commonPool();
//
//
//       Future<Integer> result= forkJoinPool.submit(new ComputationTask(1,100));



        ExecutorService forkJoinPoolExecuter=Executors.newWorkStealingPool();


        ForkJoinPool forkJoinPool=(ForkJoinPool) forkJoinPoolExecuter;

     Future<Integer> result= forkJoinPool.submit(new ComputationTask(1,100));
       try{
           System.out.println(result.get());
       } catch (Exception e) {

       }




    }


}
