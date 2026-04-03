package Arrays;

import java.util.Scanner;

public class InputOutput {
    public static void main(String[] args) {
        int marks[] = new int[50];
        Scanner sc= new Scanner(System.in);

        System.out.println("length of the array: " +marks.length);
        
        System.out.println("enter the marks");
        marks[0] = sc.nextInt();        
        marks[1] = sc.nextInt();        
        marks[2] = sc.nextInt();        
        marks[3] = sc.nextInt();        
        marks[4] = sc.nextInt();  

        System.out.println("phy: " +marks[0]);      
        System.out.println("math: " +marks[1]);      
        System.out.println("chem: " +marks[2]);      
        System.out.println("eng: " +marks[3]);      
        System.out.println("hin: " +marks[4]); 
        
        marks[1] = marks[1] + 1;
        System.out.println("newMath: " +marks[1]);

        int percentage= (marks[0] + marks[1] + marks[2] + marks[3] + marks[4]) / 5;
        System.out.println("percentage: " +percentage +"%");

    }
    
}
    

