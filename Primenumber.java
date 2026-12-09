import java.util.Scanner;

public class Primenumber {
   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number/String: ");
        // String s = sc.nextLine();
        Primenumber sol = new Primenumber();
       System.out.println(isPrime(1));   // Expected: false
        System.out.println(isPrime(2));   // Expected: true
        System.out.println(isPrime(29));  // Expected: true
        System.out.println(isPrime(36));  // Expected: false
    }

    public static boolean isPrime(int n) {
        if(n <= 1){
            return false;
        }else{
        for(int i = 2; i *i <= n; i++){
            if( n % i == 0)
                return false;
            }
        }
        return true;
    }
}

