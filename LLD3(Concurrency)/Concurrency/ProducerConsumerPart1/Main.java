package ProducerConsumerPart1;

public class Main {
    public static void main(String[] args) {



        SharedResource obj=new SharedResource();

        Thread t1=new Thread(()->{
            try {
                Thread.sleep(2000);
                obj.produceItem();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

        });

        Thread t2=new Thread(()->{

            obj.consumeItem();

        });

        t1.start();

        t2.start();



    }
}
