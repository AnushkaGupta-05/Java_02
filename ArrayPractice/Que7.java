package ArrayPractice;

import java.util.Scanner;

public class Que7 {

    // Check whether array contains a given element

    public static boolean contains(int arr[][] , int element){
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[0].length; j++){
                if (arr[i][j] == element) {
                    return true;
                }
            }
        }
        return false;
    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the array elements");
        int arr[][] = new int[3][3];
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[0].length; j++){
                arr[i][j] = sc.nextInt();
            }
        } 
        System.out.println("enter the elements");
        int element = sc.nextInt();
        if (contains(arr, element)) {
            System.out.println("array contains the element");
        }
        else{
            System.out.println("array does not contains the element");
        }
    }
    
}
