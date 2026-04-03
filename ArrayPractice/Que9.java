package ArrayPractice;

import java.util.Scanner;

public class Que9 {

    // Separate even and odd elements into two different arrays

    public static void separateElements(int arr[][]){
        int even[] = new int[arr.length * arr[0].length];
        int odd[] = new int[arr.length * arr[0].length];
        int eIndex = 0;
        int oIndex = 0;
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[0].length; j++){
                if (arr[i][j] % 2 ==0) {
                    even[eIndex] = arr[i][j];
                    eIndex++;
                }
                else{
                    odd[oIndex] = arr[i][j];
                    oIndex++;
                }
            }
        }
        System.out.println("even elements");
        for(int i=0; i<eIndex; i++){
            System.out.print(even[i] +" ");
        }
        System.out.println();
        
        System.out.println("odd elements");
        for(int i=0; i<oIndex; i++){
            System.out.print(odd[i] +" ");
        }
        System.out.println();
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
        separateElements(arr);
    }
    
}
