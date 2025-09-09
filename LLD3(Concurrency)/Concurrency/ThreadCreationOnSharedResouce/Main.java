package ThreadCreationOnSharedResouce;

public class Main {
    public static void main(String[] args) {
        SharedResource sharedResource=new SharedResource(10);

//        IncrementThread incrementThread=new IncrementThread(sharedResource);
//
//        DecrementThread decrementThread=new DecrementThread(sharedResource);
//
//        Thread t1=new Thread(incrementThread);
//
//        Thread t2=new Thread(decrementThread);

        Thread t1=new Thread(()->{sharedResource.increment();});

        Thread t2=new Thread(()->{sharedResource.decrement();});



        t1.start();

        t2.start();

        System.out.println("Final Value "+ sharedResource.number);
    }
}
