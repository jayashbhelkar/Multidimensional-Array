package array2D;

import java.util.Arrays;

public class NinetyDegreeRotate {
	public static void main(String[] args) {
		int[][] pachi = {
				{4,5,3,6},
				{2,9,3,7},
				{3,6,9,4},
				{1,5,9,3}};
		for (int i = 0; i < pachi.length; i++) {
			System.out.println(Arrays.toString(pachi[i]));
		}
		System.out.println();
		rotate90(pachi);
		for (int i = 0; i < pachi.length; i++) {
			System.out.println(Arrays.toString(pachi[i]));
		}
		
	}
	public static void rotate90(int a[][])
	{
		for (int i = 0; i < a.length; i++) {
			int temp;
			for (int j = 0; j < a[i].length; j++) {
				if (j>i) {
					temp = a[i][j];
					a[i][j] = a[j][i];
					a[j][i] = temp;
				}
			}
			
		}
		for (int j = 0; j < a.length; j++) {
			reverse(a[j]);
		}
	}
	public static void reverse(int ar[])
	{
		for (int i = 0; i < ar.length/2; i++) {
			int j = ar.length-1-i;
			int temp = ar[i];
			ar[i] = ar[j];
			ar[j] = temp; 
		}
	}
}
