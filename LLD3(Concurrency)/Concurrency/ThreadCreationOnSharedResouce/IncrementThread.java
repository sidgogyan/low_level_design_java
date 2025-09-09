package ThreadCreationOnSharedResouce;

public class IncrementThread implements Runnable{

    SharedResource sharedResource;

    IncrementThread(SharedResource sharedResource){
        this.sharedResource=sharedResource;
    }
    @Override
    public void run() {
        sharedResource.increment();
    }
}
