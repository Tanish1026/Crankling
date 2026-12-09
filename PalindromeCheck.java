import java.util.Scanner;

public class PalindromeCheck {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number/String: ");
        String s = sc.nextLine();
        PalindromeCheck sol = new PalindromeCheck();
        System.out.println(sol. Scheck(s));
    }
    public String Scheck(String str){
      int left = 0;
      int right = str.length()-1;

      while(left < right){
        if((Character.toLowerCase(str.charAt(left))) !=(Character.toLowerCase(str.charAt(right)))){
            return "Not Palindrome";
        }
        left++;
        right--;
    }
    return "Palindrome";
      
    }
}

