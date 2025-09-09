package ThreadCreationUsingThreadClass;

import  ThreadCreationUsingThreadClass.Concurrecy;


public class Main {
    public static void main(String[] args) {
        System.out.println("Main Thread Start "+Thread.currentThread().getName());

        Concurrecy concurrency=new Concurrecy();
        concurrency.start();

        System.out.println("Main Thread Ends "+Thread.currentThread().getName());

    }
}
