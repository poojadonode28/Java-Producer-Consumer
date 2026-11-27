public class ProducerConsumerMain {

    public static void main(String[] args) {
        ProducerConsumerNotifyAndWait producerConsumerNotifyAndWait = new ProducerConsumerNotifyAndWait(5);
        Thread t1 = new Thread(() -> {
            try {
                for (int i = 0; i < 10; i++) {
                    producerConsumerNotifyAndWait.produce(i);
                    Thread.sleep(100);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread t2 = new Thread(() ->{
            try{
                for(int i=0;i<10;i++){
                    producerConsumerNotifyAndWait.consumer();
                    Thread.sleep(150);
                }
            }catch(InterruptedException e){
                Thread.currentThread().interrupt();
            }
        });

        t1.start();
        t2.start();
    }



}
