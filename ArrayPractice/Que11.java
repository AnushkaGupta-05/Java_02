package ArrayPractice;

import java.util.Scanner;

public class Que11 {

    // Merge two arrays into a third array

    public static void mergeArray(int arr1[][] , int arr2[][] , int r1, int r2, int c){
        int arr3[][] = new int[r1+r2][c];
        for(int i=0; i<r1; i++){
            for(int j=0; j<c; j++){
                arr3[i][j] = arr1[i][j];
            }
        }
        for(int i=0; i<r2; i++){
            for(int j=0; j<c; j++){
                arr3[i+r1][j] = arr2[i][j];
            }
        }
        for(int i=0; i<arr3.length; i++){
            for(int j=0; j<arr3[0].length; j++){
                System.out.print(arr3[i][j] +" ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter num of rows for array 1");
        int r1 = sc.nextInt();
        System.out.println("enter num of coloums for array 1");
        int c = sc.nextInt();
        System.out.println("enter array elements");
        int arr1[][] = new int[r1][c];
        for(int i=0; i<arr1.length; i++){
            for(int j=0; j<arr1[0].length; j++){
                arr1[i][j] = sc.nextInt();
            }
        }
        System.out.println("enter num of rows for array 2");
        int r2 = sc.nextInt();
        System.out.println("enter array elements");
        int arr2[][] = new int[r2][c];
        for(int i=0; i<arr2.length; i++){
            for(int j=0; j<arr2[0].length; j++){
                arr2[i][j] = sc.nextInt();
            }
        }
        mergeArray(arr1, arr2, r1, r2, c);
    }
    
}
