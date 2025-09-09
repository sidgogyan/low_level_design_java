package ProducerConsumerPart1;

public class SharedResource {
    boolean isItemAvailable=false;

    public synchronized void produceItem(){

        System.out.println("Producer Method Invoke "+ Thread.currentThread().getName());
        isItemAvailable=true;
        System.out.println("Producer thread Produced Item "+ Thread.currentThread().getName());
        notifyAll();

    }

    public synchronized void consumeItem(){

        System.out.println("Consumer Method Invoke "+ Thread.currentThread().getName());
       while(!isItemAvailable){
           try {
               System.out.println("Consumer Thread is Waiting" + Thread.currentThread().getName());
               wait();
           }
           catch(Exception e){

           }

        }

        System.out.println("Consumer thread Consumed Item "+ Thread.currentThread().getName());
        isItemAvailable=false;
    }
}
