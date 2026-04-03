package Array2D;

public class DiagonalSum {
    
    public static int diagonalSum(int arr[][]){
        int diaSum = 0;
        /*
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[0].length; j++){
                if (i == j) {
                    diaSum+= arr[i][j];
                }
                else if (i+j == arr.length-1) {
                    diaSum+= arr[i][j];
                }
            }
        }
        */
        for(int i=0; i<arr.length; i++){
            diaSum+= arr[i][i];
            if (i!= arr.length-1-i) {
                diaSum+= arr[i][arr.length-1-i];
            }
        }
        return diaSum;
    }
    public static void main(String[] args) {
        int arr[][] = {{1, 2, 3, 4},
                       {5, 6, 7, 8},
                       {9, 10, 11, 12},
                       {13, 14, 15, 16}};
        System.out.println("the sum of the diagonal elements is: " +diagonalSum(arr));               
    }
    
}
