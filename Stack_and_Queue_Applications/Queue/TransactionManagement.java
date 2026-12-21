import java.util.LinkedList;
import java.util.Queue;

public class TransactionManagement {

    public static void main(String[] args) {
        Queue<String> transactionQueue = new LinkedList<>();

        // Adding transactions to the queue
        transactionQueue.add("Transaction1");
        transactionQueue.add("Transaction2");
        transactionQueue.add("Transaction3");

        // Processing transactions
        while (!transactionQueue.isEmpty()) {
            String transaction = transactionQueue.poll();
            System.out.println("Processing transaction: " + transaction);
        }
    }
}
