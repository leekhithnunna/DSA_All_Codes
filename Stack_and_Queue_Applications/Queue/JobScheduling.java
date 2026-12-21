import java.util.LinkedList;
import java.util.Queue;

public class JobScheduling {

    public static void main(String[] args) {
        Queue<String> jobQueue = new LinkedList<>();

        // Adding jobs to the queue
        jobQueue.add("Job1");
        jobQueue.add("Job2");
        jobQueue.add("Job3");

        // Simulating job execution
        while (!jobQueue.isEmpty()) {
            String job = jobQueue.poll();
            System.out.println("Executing: " + job);
        }
    }
}
