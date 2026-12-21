import java.util.Queue;
import java.util.LinkedList;

public class BufferManagement {

    public static void main(String[] args) {
        Queue<Integer> bufferQueue = new LinkedList<>();

        // Simulating buffer management
        for (int i = 1; i <= 5; i++) {
            bufferQueue.add(i); // Adding data to buffer
        }

        // Processing buffer data
        while (!bufferQueue.isEmpty()) {
            int data = bufferQueue.poll();
            System.out.println("Processing data: " + data);
        }
    }
}
