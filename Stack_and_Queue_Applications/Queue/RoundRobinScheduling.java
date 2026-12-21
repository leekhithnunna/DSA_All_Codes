import java.util.LinkedList;
import java.util.Queue;

public class RoundRobinScheduling {

    public static void main(String[] args) {
        Queue<String> processQueue = new LinkedList<>();

        // Adding processes to the queue
        processQueue.add("Process1");
        processQueue.add("Process2");
        processQueue.add("Process3");

        // Simulating round-robin scheduling
        while (!processQueue.isEmpty()) {
            String process = processQueue.poll();
            System.out.println("Executing: " + process);

            // Adding the process back to the queue for next turn
            processQueue.add(process);
        }
    }
}
