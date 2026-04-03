package ArrayPractice;

import java.util.Scanner;

public class Que4 {
    
    // Linear Search

    public static void linearSearch(int arr[][] , int element){
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[0].length; j++){
                if (element == arr[i][j]) {
                    System.out.println("element found at index: " +i +"," +j);
                    return;
                }
            }
        }
        System.out.println("element not found");
    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the array elements");
        int arr[][] = new int[3][3];
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[0].length; j++){
                arr[i][j]= sc.nextInt();
            }
        }
        System.out.println("enter key element");
        int element = sc.nextInt();
        linearSearch(arr, element);
    }
}
