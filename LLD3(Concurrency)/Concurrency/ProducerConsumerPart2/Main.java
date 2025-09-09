package ProducerConsumerPart2;

public class Main {
    public static void main(String[] args) {



        SharedResource obj=new SharedResource(10);

        Thread t1=new Thread(()->{


               for(int i=1;i<=20;i++){
                   obj.produceItem(i);
               }


        });

        Thread t2=new Thread(()->{

            for(int i=1;i<=20;i++){
                obj.consumeItem();
            }

        });

        t1.start();

        t2.start();



    }
}
