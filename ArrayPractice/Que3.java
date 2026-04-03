package ArrayPractice;

public class Que3 {
    
     //Maximum , Minimum element in an array

    public static int maxValue(int arr[]){
        int maxElement = Integer.MIN_VALUE;
        for(int i=0; i<arr.length; i++){
            if (arr[i] > maxElement) {
                maxElement = arr[i];
            }
        }
        return maxElement;
    }

    public static int minValue(int arr[]){
        int minElement = Integer.MAX_VALUE;
        for(int i=0; i<arr.length; i++){
            if (arr[i] < minElement) {
                minElement = arr[i];
            }
        }
        return minElement;
    }
    public static void main(String[] args) {
        int arr[] = {2, 4, 6, 8, 10};
        System.out.println("maximum element is: " +maxValue(arr));
        System.out.println("minimum element is: " +minValue(arr));
    }
    
}
