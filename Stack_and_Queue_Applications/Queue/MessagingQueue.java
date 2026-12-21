import java.util.Queue;
import java.util.LinkedList;

public class MessagingQueue {

    public static void main(String[] args) {
        Queue<String> messageQueue = new LinkedList<>();

        // Adding messages to the queue
        messageQueue.add("Message1");
        messageQueue.add("Message2");
        messageQueue.add("Message3");

        // Processing messages
        while (!messageQueue.isEmpty()) {
            String message = messageQueue.poll();
            System.out.println("Processing message: " + message);
        }
    }
}
