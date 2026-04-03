package ArrayPractice;

public class Que2 {
    
    // Average of the array elements

    public static float average(int arr[]){
        int sum = 0;
        for(int i=0; i<arr.length; i++){
            sum+= arr[i];
        }
        int average = sum / arr.length;
        return average ;  
    }
    public static void main(String[] args) {
        int arr[] = {2, 4, 6, 8, 10};
        System.out.println("average of the given array is: " +average(arr));
    }
}
