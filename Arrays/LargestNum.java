package Arrays;

public class LargestNum {

    public static int largestNum(int numbers[]){
        int largest= Integer.MIN_VALUE;                 // -infinity= Integer.MIN_VALUE
        int smallest= Integer.MAX_VALUE;                // +infinity= Integer.MAX_VALUE
        
        for(int i=0; i<numbers.length; i++){
            if (numbers[i] < smallest) {
                smallest = numbers[i];
            }
        }
        System.out.println("the smallest value in the given array is: " +smallest);
        
        for(int i=0; i<numbers.length; i++){                    
            if (numbers[i] > largest) {
                largest = numbers[i];
            }
        }
        return largest;
    }
    public static void main(String[] args) {
        int numbers[]= {2, 4, 10, 28, 6, 1, 12, 19};
        System.out.println("the largest value in the given array is: " +largestNum(numbers));
    }
    
}
