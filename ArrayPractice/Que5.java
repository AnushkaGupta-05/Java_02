package ArrayPractice;

import java.util.Scanner;

public class Que5 {
    
    // Count the occurences of an specific element

    public static int elementOccurence(int arr[][] , int element){
        int occurences = 0;
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[0].length; j++){
                if (element == arr[i][j]) {
                    occurences++;
                }
            }
        }
        return occurences;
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
        System.out.println("enter the element");
        int element = sc.nextInt();
        System.out.println("the element occured " +elementOccurence(arr, element) +" times");
    }
}
