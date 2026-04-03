package ArrayPractice;

import java.util.Scanner;

public class Que16 {

    // Shift all elements to right by one position

    public static void rightShift(int arr[]){
        int last = arr[arr.length - 1];
        for(int i=arr.length - 2; i>=0; i--){
            arr[i+1] = arr[i];
        }
        arr[0] = last;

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
        rightShift(arr);
    }
}
