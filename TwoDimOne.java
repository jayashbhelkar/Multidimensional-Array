package array2D;

import java.util.Arrays;
import java.util.Scanner;

public class TwoDimOne {
	public static void main(String[] args) {
		int [][] ar = new int[4][3];
		Scanner sc  = new Scanner(System.in);
		System.out.println("Enter The Element : ");
		for (int i = 0; i < ar.length; i++) {
			for (int j = 0; j < ar[i].length; j++) {
				ar[i][j] = sc.nextInt();
			}
		}
		System.out.println();
		for (int i = 0; i < ar.length; i++) {
			System.out.println(Arrays.toString(ar[i]));
		}
	}
}
