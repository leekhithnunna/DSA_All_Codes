import java.util.LinkedList;
import java.util.Queue;

public class TaskManagement {

    public static void main(String[] args) {
        Queue<String> taskQueue = new LinkedList<>();

        // Adding tasks to the queue
        taskQueue.add("Task1");
        taskQueue.add("Task2");
        taskQueue.add("Task3");

        // Processing tasks
        while (!taskQueue.isEmpty()) {
            String task = taskQueue.poll();
            System.out.println("Processing task: " + task);
        }
    }
}
