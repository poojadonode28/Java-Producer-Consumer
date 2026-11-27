import java.util.LinkedList;
import java.util.Queue;

public class ProducerConsumerNotifyAndWait {
    int capacity;
    Queue<Integer> queue = new LinkedList<>();
    ProducerConsumerNotifyAndWait(int capacity){
        this.capacity=capacity;
    }

    public synchronized void produce(int value) throws InterruptedException{
        while(queue.size()==capacity){
            wait();
        }
        queue.add(value);
        System.out.println("Producer: "+value);
        notifyAll();
    }

    public synchronized int consumer() throws InterruptedException{
        while(queue.size() == 0){
            wait();
        }
        int value = queue.poll();
        System.out.println("Consumer: "+value);
        notifyAll();
        return value;
    }
}
