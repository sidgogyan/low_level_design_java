package ThreadCreationOnSharedResouce;

public class SharedResource {

    int number;

    SharedResource(int number){
        this.number=number;
    }

    void increment(){
        number++;
        System.out.println("Number increment by "+ Thread.currentThread().getName());
    }

    void decrement(){
        number--;
        System.out.println("Number decremented by "+ Thread.currentThread().getName());
    }
}

