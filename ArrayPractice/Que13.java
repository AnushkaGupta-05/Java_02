package ArrayPractice;

import java.util.Scanner;

public class Que13 {

    // Index of first occurrence of a given element
    
    public static void firstOccerrence(int arr[] , int element){
        for(int i=0; i<arr.length; i++){
            if (arr[i] == element) {
                System.out.println("index of first occurrence is: " +i);
                return;
            }
        }
        System.out.println("index not found");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter array elements");
        int arr[] = new int[3];
        for(int i=0; i<arr.length; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("enter element");
        int element = sc.nextInt();
        firstOccerrence(arr, element);
    }
    
}
