package Arrays;

public class PrintSubarrays {

    public static void printSubarray(int arr[]){
        int tSubarray= 0;
        int sum= 0;
        int maxSum= Integer.MIN_VALUE;
        int minSum = Integer.MAX_VALUE;
        for(int i=0; i<arr.length; i++){

            for(int j=i; j<arr.length; j++){
                sum = 0;

                for(int k=i; k<=j; k++){             //print subarray
                    System.out.print(arr[k] +" ");
                    sum += arr[k];    
                }
                System.out.println();
                System.out.print("sum of subarray is: " +sum);
                if (sum > maxSum) {
                    maxSum = sum;
                }
                if (sum < minSum) {
                    minSum = sum;
                }
                tSubarray++;
                System.out.println();
            }
            System.out.println();
        }
        System.out.println(tSubarray);
        System.out.println(maxSum);
        System.out.println(minSum);
    }
    public static void main(String[] args) {
        int arr[] = {2, 4, 6, 8, 10};
        printSubarray(arr);
    }
    
}
