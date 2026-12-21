import java.util.PriorityQueue;

public class CallCenter {

    static class Call {
        int priority;
        String message;

        public Call(int priority, String message) {
            this.priority = priority;
            this.message = message;
        }
    }

    public static void main(String[] args) {
        PriorityQueue<Call> callQueue = new PriorityQueue<>((c1, c2) -> c2.priority - c1.priority);

        // Adding calls to the queue (priority: 1 - low, 3 - high)
        callQueue.add(new Call(2, "Call from Customer1"));
        callQueue.add(new Call(3, "Call from Customer2"));
        callQueue.add(new Call(1, "Call from Customer3"));

        // Handling calls based on priority
        while (!callQueue.isEmpty()) {
            Call call = callQueue.poll();
            System.out.println("Handling call: " + call.message + " (Priority: " + call.priority + ")");
        }
    }
}
