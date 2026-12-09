public class Pracp11 {
    public static void main(String args[]){
        int n = 5;
        int p = 2;

        int Bitmask = 1<<p;
        int notBitmask = ~(Bitmask);

        int NewNum = notBitmask & n;
        System.out.println(NewNum);
    }
}


