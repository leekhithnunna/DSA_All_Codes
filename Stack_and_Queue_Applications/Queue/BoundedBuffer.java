import java.util.LinkedList;
import java.util.Queue;

public class BoundedBuffer {

    static class ProducerConsumer {
        Queue<Integer> buffer = new LinkedList<>();
        int capacity = 2;

        // Producer adds items to the buffer
        void produce() throws InterruptedException {
            int item = 0;
            while (true) {
                synchronized (this) {
                    while (buffer.size() == capacity)
                        wait();

                    System.out.println("Producer produced: " + item);
                    buffer.add(item++);

                    notify();

                    Thread.sleep(1000);
                }
            }
        }

        // Consumer removes items from the buffer
        void consume() throws InterruptedException {
            while (true) {
                synchronized (this) {
                    while (buffer.isEmpty())
                        wait();

                    int consumed = buffer.poll();
                    System.out.println("Consumer consumed: " + consumed);

                    notify();

                    Thread.sleep(1000);
                }
            }
        }
    }

    public static void main(String[] args) {
        final ProducerConsumer pc = new ProducerConsumer();

        Thread producerThread = new Thread(() -> {
            try {
                pc.produce();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        Thread consumerThread = new Thread(() -> {
            try {
                pc.consume();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        producerThread.start();
        consumerThread.start();
    }
}
