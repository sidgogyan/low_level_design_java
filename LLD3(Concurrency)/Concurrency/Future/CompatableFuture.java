package Future;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class CompatableFuture {

    public static void main(String[] args) throws ExecutionException, InterruptedException {

//      CompletableFuture<String> asyncTask1= CompletableFuture.supplyAsync(()->{
//            return "Hello World String";
//        });
//
//      System.out.println(asyncTask1.get());


        CompletableFuture<String> asyncTask2= CompletableFuture.supplyAsync(()->{
            System.out.println(Thread.currentThread().getName()+" inside task 2");
            return "Siddharth";
        }).thenApply((val)->{
            System.out.println(Thread.currentThread().getName()+" inside task 2 thenApply");
            return val+" Sharma";
        });

        System.out.println(asyncTask2.get());



        CompletableFuture<String> asyncTask3= CompletableFuture.supplyAsync(()->{
            System.out.println(Thread.currentThread().getName()+" inside task 2");
            return "Siddharth";
        }).thenApplyAsync((val)->{
            System.out.println(Thread.currentThread().getName()+" inside task 2 thenApply");
            return val+" Sharma";
        });

        System.out.println(asyncTask3.get());


       CompletableFuture<String> combineresult= asyncTask2.thenCombine(asyncTask3,(String a,String b)-> {
            return a+b;
        });

       System.out.println(combineresult.get());


    }
}
