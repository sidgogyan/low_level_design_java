package ProducerConsumerPart2;

import java.util.ArrayDeque;
import java.util.Queue;

public class SharedResource {
   Queue<Integer> q;
   int bufferSize;

   SharedResource(int bufferSize){
       this.bufferSize=bufferSize;
       q=new ArrayDeque<>();

   }


    public synchronized void produceItem(int item){

        while(bufferSize==q.size()){
            System.out.println("Buffer Size is full and producer is waiting for consumer");
            try {
                wait();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

            q.add(item);
        System.out.println("Produced "+ item);
            notify();




    }

    public synchronized void consumeItem(){


       while(q.isEmpty()){
           try {
               System.out.println("Consumer Thread is Waiting");
               wait();
           }
           catch(Exception e){

           }

        }

        System.out.println(q.remove()+"Consumed Item ");
        notify();

    }
}
