package array2D;

import java.util.Arrays;

public class TransposeArray {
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
		for (int i = 0; i < pachi.length; i++) {
			int temp;
			for (int j = 0; j < pachi[i].length; j++) {
				if (j>i) {
					temp = pachi[i][j];
					pachi[i][j] = pachi[j][i];
					pachi[j][i] = temp;
				}
			}
		}
		for (int i = 0; i < pachi.length; i++) {
			System.out.println(Arrays.toString(pachi[i]));
		}
	}
}
