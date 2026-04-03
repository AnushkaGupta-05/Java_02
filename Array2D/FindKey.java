package Array2D;

import java.util.Scanner;

public class FindKey {

    public static void keyIndex(int matrix[][] , int key){
        for(int i=0; i<matrix.length; i++){
            for(int j=0; j<matrix[0].length; j++){
                if (matrix[i][j] == key) {
                    System.out.println("Element found at index " +"(" +i +"," +j +")");
                    return;
                }
            }
        }
        System.out.println("key not found");
    }

    public static void printArr(int matrix[][]){
        for(int i=0; i<matrix.length; i++){
            for(int j=0; j<matrix[0].length; j++){
                System.out.print(matrix[i][j] +" ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        int matrix[][] = new int[3][3];
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the matrix elements");
        for(int i=0; i<matrix.length; i++){
            for(int j=0; j<matrix[0].length; j++){
                matrix[i][j] = sc.nextInt();
            }
        }
        printArr(matrix);
        System.out.println("enter the key");
        int key= sc.nextInt();
        keyIndex(matrix, key);
    }
    
}
