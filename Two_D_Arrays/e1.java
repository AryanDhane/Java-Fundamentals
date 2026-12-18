// Taking a matrix as an input and printing its elements.
package Two_D_Arrays;

import java.util.Scanner;

public class e1 {

    public static void main(String [] args){

        Scanner sc = new Scanner(System.in);

        int row = sc.nextInt();
        int columns = sc.nextInt();

        int[][] numbers = new int[row][columns];


        // input 
        // rows
        for(int i=0; i<row; i++){
        // columns     
            for(int j=0; j<columns; j++){
                numbers[i][j] = sc.nextInt();
            
            }
        }

        for(int i=0; i<row; i++){
            for(int j=0; j<columns; j++){
                System.out.print(numbers[i][j]);
            }
            System.out.println();
        }

    }
    
}
