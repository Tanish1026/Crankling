import java.util.Scanner;
class Reverse_a_integer{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number: ");
        int Num = sc.nextInt();
        System.out.println(reverseNum(Num));
    }


        public static int reverseNum(int a){
        
        int new_num = 0;
        while( a!=0){
            if ((new_num > Integer.MAX_VALUE || a % 10 > 8) || (new_num < Integer.MIN_VALUE || a % 10 < -8)){
                return 0;
                }
            new_num = new_num * 10 + a % 10;
            a = a / 10;
        }
         return new_num;
    
}
}
