package ArrayPractice;

import java.util.Scanner;

public class Que12 {
    
    // Check equality of two arrays

    public static boolean checkEquality(int arr1[] , int arr2[] , int size){
        for(int i=0; i<size; i++){
            if (arr1[i] != arr2[i]) {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter size of array");
        int size = sc.nextInt();
        System.out.println("enter elements of array 1");
        int arr1[] = new int[size];
        for(int i=0; i<size; i++){
            arr1[i] = sc.nextInt();
        }
        System.out.println("enter elements of array 2");
        int arr2[] = new int[size];
        for(int i=0; i<size; i++){
            arr2[i] = sc.nextInt(); 
        }
        if (checkEquality(arr1, arr2, size)) {
            System.out.println("arrays are equal");
        }
        else{
            System.out.println("arrays are not equal");
        }
    }
    
}
