package TypesOfThreadPoolExecuter;

import java.util.concurrent.RecursiveTask;

public class ComputationTask extends RecursiveTask<Integer> {

    int start;
    int end;

    ComputationTask(int start,int end){
        this.start=start;
        this.end=end;
    }
    @Override
    protected Integer compute() {

         if(start==end) return start;
        int mid=(start+end)/2;

        ComputationTask leftTask=new ComputationTask(start,mid);
        ComputationTask rightTask=new ComputationTask(mid+1,end);

        leftTask.fork();
        rightTask.fork();

        int leftResult=(int)leftTask.join();
        int rightResult=(int)rightTask.join();

        return leftResult+rightResult;


    }
}
