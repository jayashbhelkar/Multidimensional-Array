package array2D;

public class TwoDim1 {
	public static void main(String[] args) {
		int[][] no = {
				{24,55,67},
				{43,65,12,87,65},
				{64,53,228,98}
		};
		for (int i = 0; i < no.length; i++) {
			for (int j = 0; j < no[i].length; j++) {
				System.out.print(no[i][j]+",");
			}
			System.out.println();
		}
	}
}
