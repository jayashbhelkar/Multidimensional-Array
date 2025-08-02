package array2D;

public class SumOfBorderElement {

	public static void main(String[] args) {
		int[][] a = {
				{1,2,3,4},
				{5,6,7,8},
				{4,2,6,8},
				{1,3,5,7}
				};
		
		int sum = 0 ;
		
		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < a[i].length; j++) {
				if (i==0 || j==0 || j == a[i].length-1 || i == a.length-1) {
					sum += a[i][j];
					System.out.print(a[i][j]+" ");
				}
				else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
		System.out.println("Sum Of Border Of Elements Are : "+sum);
	}
}
