package ArrayPractice;

import java.util.Scanner;

public class Que8 {

    // Count the number of even and odd elements

    public static void evenOddCount(int arr[][]){
        int evenCount = 0;
        int oddCount = 0;
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[0].length; j++){
                if (arr[i][j] % 2 == 0) {
                    evenCount++;
                }
                else{
                    oddCount++;
                }
            }
        }
        System.out.println("number of even elements: " +evenCount);
        System.out.println("number of odd elements: " +oddCount);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter array elements");
        int arr[][] = new int[3][3];
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[0].length; j++){
                arr[i][j] = sc.nextInt();
            }
        }
        evenOddCount(arr);
    }
    
}
