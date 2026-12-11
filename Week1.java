
public class Week1 {


    public static int Reverse_a_Number(int n){
        int new_num = 0;
        while(n!=0){
          new_num = new_num * 10 + n % 10;
          n = n/10;
        }
        return new_num;
    }



   public static String Reverse_a_String(String str){
     char[] arr = str.toCharArray();
     int left = 0;
     int right = arr.length-1;

     while(left <= right){
         char temp = arr[left];
         arr[left] = arr[right];
         arr[right] = temp;
         left++;
         right--;
        }
     return new String(arr);
    } 
    


    public static String PalindromeCheck(String str){
        int left = 0;
        int right = str.length()-1;

        while(left <= right){
            if((Character.toLowerCase(str.charAt(left))) != (Character.toLowerCase(str.charAt(right)))){
                return "Not Palindrome";
            }
            left++;
            right--;
        }
        return "Palindrome";
    }


    public static Boolean Prime(int n){
        if(n<=1){
            return false;
        }
        for(int i = 2; i*i <= n; i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }


    public static void Fibonnaci(int n){
        long n1 =0;
        long n2 = 1;

        for(int i = 1; i <= n; i++){
            System.out.print(n1 + " ");
            long series = n1 + n2;
            n1 = n2;
            n2 = series;
        }
    }


    public static int gcd(int a,int b){
        a = Math.abs(a);
        b = Math.abs(b);

        while(b!=0){
           int rem = a % b;
                a = b;
                b = rem;
            }
            return a;
        }

    public static void main(String[] args) {
        System.out.println(Reverse_a_Number(258));
        System.out.println(Reverse_a_String("used hsinaT awerO"));
        System.out.println(PalindromeCheck("707"));
        System.out.println(Prime(21));
        System.out.println(gcd(210,105));
        Fibonnaci(7);
       
    }
}
