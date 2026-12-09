public class IterativeFibonacci {
   

   public static void printFibonacci(int n) {
    long first = 0;
    long second = 1;

    for (int i = 1; i <= n; i++) {
        System.out.print(first + " "); // 1. Print current
        long next = first + second;    // 2. Calculate next
        first = second;                // 3. Shift left
        second = next;
    }
}

    public static void main(String[] args) {
        printFibonacci(0);   // Expected: (nothing)
        printFibonacci(1);   // Expected: 0
        printFibonacci(7);   // Expected: 0 1 1 2 3 5 8
    }
}

