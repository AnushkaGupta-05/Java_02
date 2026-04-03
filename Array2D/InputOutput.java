package Array2D;

import java.util.Scanner;

public class InputOutput {

    public static void printArr(int arr[][]){
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[0].length; j++){
                System.out.print(arr[i][j] +" ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        int arr[][] = new int[3][3];
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the matrix");
        int n = arr.length , m = arr[0].length;
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                arr[i][j] = sc.nextInt();
            }
        }
        printArr(arr);
    }
}
