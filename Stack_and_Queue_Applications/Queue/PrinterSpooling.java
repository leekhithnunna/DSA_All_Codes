import java.util.Queue;
import java.util.LinkedList;

public class PrinterSpooling {

    public static void main(String[] args) {
        Queue<String> printQueue = new LinkedList<>();

        // Adding print jobs to the queue
        printQueue.add("Document1");
        printQueue.add("Document2");
        printQueue.add("Document3");

        // Simulating print job execution
        while (!printQueue.isEmpty()) {
            String document = printQueue.poll();
            System.out.println("Printing: " + document);
        }
    }
}
