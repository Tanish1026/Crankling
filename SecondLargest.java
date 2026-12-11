public class SecondLargest {
    public static int niLargest( int arr[]){
       if(arr.length < 2){
        return -1;
       }

       int largest = Integer.MIN_VALUE;
       int SecondLargest = Integer.MIN_VALUE;

       for(int num : arr){
        if(num > largest){
            SecondLargest = largest;
            largest = num;
        }
        else if(num > SecondLargest || num != largest){
            SecondLargest = num;
        }
       }
       return (SecondLargest == Integer.MIN_VALUE) ? -1 : SecondLargest;
    }

    public static void main(String[] args) {
        System.out.println(niLargest(new int[]{12, 35, 35, 10, 34})); // Output: 34
        System.out.println(niLargest(new int[]{-10, -3, -20}));       // Output: -10
        System.out.println(niLargest(new int[]{5, 5, 5}));            // Output: -1
    }
}

