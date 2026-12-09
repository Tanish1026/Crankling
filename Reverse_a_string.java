import java.util.Scanner;
public class Reverse_a_string {
    public static void main(String[] args){
     Scanner sc = new Scanner(System.in);
     System.out.print("Enter the String: ");
     String str = sc.next();
     Reverse_a_string program = new Reverse_a_string();
     String reversed = program.reverseString(str);
     System.out.println(reversed);
    
}
public String reverseString(String s){
    
    // String new_string = "";
    // for(int i = s.length()-1; i >= 0; i--){
    //     new_string = new_string + s.charAt(i);
    // }
    // return new_string;

    char[] arr = s.toCharArray();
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

}
