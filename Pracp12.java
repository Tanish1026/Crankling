import java.util.*;
public class Pracp12 {
    public static void main(String Args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number: ");
        int num = sc.nextInt();

        for(int i = 0; i < num/10 ; i++){
            if((Math.pow(2,i))== num){
                System.out.println("In power of 2");
            }else{
                System.out.println("Not in power of 2");
            }
        }
    }
}
