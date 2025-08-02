package array2D;

import java.util.Arrays;

public class SumOfTwoArraysMatrix {
	public static void main(String[] args) {
		int[][] a= {
				{1,2,3},
				{4,5,6},
				{7,8,9}
		};
		int[][] b= {
				{11,12,13},
				{14,15,16},
				{17,18,19}
		};
		if (a.length == b.length) {
			int i = 0;
			for (i = 0; i < b.length; i++) {
				if (a[i].length != b[i].length) {
					break;
				}
			}
			if (i == a.length) {
				int[][] ans = new int[a.length][a[0].length];
				for (int j = 0; j < a.length; j++) {
					for (int j2 = 0; j2 < a[j].length; j2++) {
						ans[j][j2] = a[j][j2]+b[j][j2];
					}
				}
				for (int j = 0; j < ans.length; j++) {
					System.out.println(Arrays.toString(ans[j]));
				}
			}
		}
	}
}
