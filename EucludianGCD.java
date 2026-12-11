public class EucludianGCD {

    public static int gcd(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);

        while (b != 0) {
            int rem = a % b;
            a = b;
            b = rem;
        }
        return a;
    }

    public static void main(String[] args) {
        System.out.println(gcd(48, 18));   // Expected: 6
        System.out.println(gcd(12, 18));   // Expected: 6
        System.out.println(gcd(17, 13));   // Expected: 1 (co-prime)
        System.out.println(gcd(-24, 36));  // Expected: 12
        System.out.println(gcd(0, 7));     // Expected: 7
    }
}

