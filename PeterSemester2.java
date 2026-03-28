/* In this project, we have 5 goals that we have to code ourselves;
		  
		  1. Locate the neighboring values surrounding the randomly chosen number. (3x3)
		  
		  2. Add up the sum of all neighboring values in a 3x3 square around the randomly chosen number.
		 	  
		  3. Calculate the average of the neighboring values. (3x3 grid).
		 
		  4. Make sure the program will correctly display the Row and Column values with the correct numbers (Rows and Columns are counted like this 0,1,2,3,4).
		  
		  5. Anything that is not in the 5x5 grid will be ignored (5x5 is the whole grid).
		  
 */

package PeterProjectSemester2;

import java.util.Random;

public class S2PP {
	private static final int ROWS = 5;
	private static final int COLS = 5;

	public static void main(String[] args) {
		// initiate the array
		int[][] numbers = new int[ROWS][COLS];
		Random random = new Random();
		
		System.out.println("\nGenerated numbers:\n");										
		
		for (int i = 0; i < numbers.length; i++) {
			for (int j = 0; j < numbers[0].length; j++) {
				numbers[i][j] = random.nextInt(100);
				System.out.printf("%4d", numbers[i][j]);
			}
			System.out.println();
		}
		// set a point in my array
		int row = random.nextInt(ROWS);
		int col = random.nextInt(COLS);
		System.out.printf("\nRow: %d, Column : %d\n", row, col);
		
		// Your code goes here:		
		
	}
}
