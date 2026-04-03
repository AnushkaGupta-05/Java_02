package ArrayPractice;

import java.util.Scanner;

public class Que14 {

    // Index of laxt occurrence of a given element

    public static void lastOccurrence(int arr[] , int element){
        int lastIndex = 0;
        for(int i=0; i<arr.length; i++){
            if (arr[i] == element) {
                lastIndex = i; 
            }
        }
        System.out.println("last index of occurrence is: " +lastIndex);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter array elements");
        int arr[] = new int[6];
        for(int i=0; i<arr.length; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("enter the element");
        int element = sc.nextInt();
        lastOccurrence(arr, element);
    }
    
}
