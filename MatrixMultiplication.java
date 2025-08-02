package array2D;

import java.util.Arrays;

public class MatrixMultiplication {
	public static int[][] multiplication(int[][] a , int[][] b)
	{
		if (checkSymmetry(a, b)&&a[0].length == b.length) {
			int[][] ans = new int[a.length][b[0].length];
			for (int i = 0; i < a.length; i++) {
				for (int j = 0; j < b[0].length; j++) {
					for (int k = 0; k < b.length; k++) {
						ans[i][j] += a[i][k]*b[k][j];
					}
				}
			}
			return ans;
		}
		return null;
	}
	public static boolean checkSymmetry(int[][]a , int[][] b)
	{
		boolean check1 = true , check2 = true;
		for (int i = 0; i < a.length; i++) {
			if (a[0].length != a[i].length) {
				check1 = false;
				break;
			}
		}
		for (int i = 0; i < b.length; i++) {
			if (b[0].length != b[i].length) {
				check2 = false;
				break;
			}
		}
		return check1&&check2;
	}
	public static void main(String[] args) {
		int[][] a = {
				{1},
				{4},
				{7}
				
		};
		int[][] b = {
				{1,2,3}
		};
		int[][] ans = multiplication(a, b);
		
		for (int i = 0; i < ans.length; i++) {
			System.out.println(Arrays.toString(ans[i]));
		}
	}
}
