package array2D;

import java.util.Arrays;

public class DiagonalElementSum {
	public static void main(String[] args) {
		int[][] a = {
				{1,2,3,4},
				{5,6,7,8},
				{4,2,6,8},
				{1,3,5,7}
				};
		
		int sum = 0 ;
		
		for(int i = 0; i < a.length ; i++)
		{
			for (int j = 0; j < a[i].length; j++) {
				if (i==j) {
					sum+=a[i][j];
				}
			}
		}
		for (int i = 0; i < a.length; i++) {
			System.out.println(Arrays.toString(a[i]));
		}
		System.out.println("Sum Of Digonal Elements Are "+sum);
	}
	
}
