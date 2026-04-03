package ArrayPractice;

import java.util.Scanner;

public class Que10 {

    // Copy elements from one array to another array

    public static void copyElements(int arr1[][]){
        int arr2[][] = new int[arr1.length][arr1[0].length];
        
        for(int i=0; i<arr1.length; i++){
            for(int j=0; j<arr1[0].length; j++){
                arr2[i][j] = arr1[i][j];
                
            }
        }
        System.out.println("new array is");
        for(int i=0; i<arr2.length; i++){
            for(int j=0; j<arr2[0].length; j++){
                System.out.print(arr2[i][j] +" ");
            }
            System.out.println(); 
        }
    }

    public static void printArr(int arr1[][]){
        for(int i=0; i<arr1.length; i++){
            for(int j=0; j<arr1[0].length; j++){
                System.out.print(arr1[i][j] +" ");
            }
             System.out.println();
        }
        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter num of rows");
        int r = sc.nextInt();
        System.out.println("enter num of coloums");
        int c = sc.nextInt();
        System.out.println("enter array elements");
        int arr1[][] = new int[r][c];
        for(int i=0; i<arr1.length; i++){
            for(int j=0; j<arr1[0].length; j++){
                arr1[i][j] = sc.nextInt();
            }
        }
        printArr(arr1);
        copyElements(arr1);
        sc.close();
    }
}

