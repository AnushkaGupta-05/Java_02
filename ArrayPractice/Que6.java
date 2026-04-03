package ArrayPractice;

import java.util.Scanner;

public class Que6 {
    
    // Replace the occurences of a specific number

    public static void replaceOcurrences(int arr[][] , int element){
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[0].length; j++){
                if (arr[i][j] == element){  
                    arr[i][j] = 0;
                }
            }
        }
    }

    public static void printArr(int arr[][]){
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[0].length; j++){
                System.out.print(arr[i][j] +" ");
            }
        }    
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the array elements");
        int arr[][] = new int[3][3];
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[0].length; j++){
                arr[i][j] = sc.nextInt();
            }
        }
        System.out.println("enter the element");
        int element = sc.nextInt();
        replaceOcurrences(arr, element);
        printArr(arr);
    }
}
