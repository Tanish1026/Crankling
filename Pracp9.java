public class Pracp9{
    public static void main(String args[]){
        int n = 5;
        int p = 1;

        int Bitmask = 1<<p;

        int NewNum = Bitmask | n;
        System.out.println(NewNum);
    }
}
