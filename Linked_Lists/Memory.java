public class Memory {

    public static void main(String[] args) {
        
        int myVal = 13;
        
        System.out.printf("Value of integer 'myVal': %d\n", myVal);
        System.out.printf("Size of integer 'myVal': %d bytes\n", Integer.BYTES); // 4 bytes
        System.out.printf("Address to 'myVal': %s\n", System.identityHashCode(myVal));
        System.out.printf("Size of the address to 'myVal': %d bytes\n", Long.BYTES); // 8 bytes
    }
}
