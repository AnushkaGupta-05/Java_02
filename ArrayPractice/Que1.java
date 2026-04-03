package ArrayPractice;

public class Que1 {
    
    //Sum of all elements in an array

    public static int sumElenemts(int arr[]){
        int sum = 0;
        for (int i=0; i<arr.length; i++){
            sum+= arr[i];
        }
        return sum;
    }
    public static void main(String[] args) {
        int arr[] = {2, 4, 6, 8, 10};
        System.out.println("sum of the elements is: " +sumElenemts(arr));
    }
}
