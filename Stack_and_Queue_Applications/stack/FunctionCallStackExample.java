public class FunctionCallStackExample {

    public static void main(String[] args) {
        // Function calls
        function1();
    }

    public static void function1() {
        System.out.println("Inside function1");
        function2();
    }

    public static void function2() {
        System.out.println("Inside function2");
    }
}
