package array2D;

public class SumOf2DArray {
	public static void main(String[] args) {
		int[][] a = {
				{24,4,4},
				{4,4,4},
				{24,3,2023}
		};
		int sum = 0;
		long product = 1;
		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < a[i].length; j++) {
				sum += a[i][j];
				product *= a[i][j];
			}
		}
		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < a.length; j++) {
				System.out.print(a[i][j]+" ");
			}
			System.out.println();
		}
		System.out.println("Sum Of Elements Are "+sum);
		System.out.println("Product Of Elements Are "+product);
	}
}
