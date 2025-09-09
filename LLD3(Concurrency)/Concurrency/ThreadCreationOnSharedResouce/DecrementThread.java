package ThreadCreationOnSharedResouce;

public class DecrementThread implements Runnable{

    SharedResource sharedResource;

    DecrementThread(SharedResource sharedResource){
        this.sharedResource=sharedResource;
    }
    @Override
    public void run() {
        sharedResource.decrement();
    }
}
