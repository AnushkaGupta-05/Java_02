package ArrayPractice;

import java.util.Scanner;

public class Que15 {

    // Shift all elements to left by one position

    public static void leftShift(int arr[]){
        int first = arr[0];
        for(int i=0; i<arr.length-1; i++){
            arr[i] = arr[i+1];
        }
        arr[arr.length -1 ] = first;

        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i] +" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter array elements");
        int arr[] = new int[6];
        for(int i=0; i<arr.length; i++){
            arr[i] = sc.nextInt();
        }
        leftShift(arr);
    }
    
}
