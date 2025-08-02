package array2D;

public class SumOfUpperLowerDigonal {
	public static void main(String[] args) {
		int[][] j = {
				{24,2,4},
				{4,8,12},
				{10,4,18}
		};
		int sumOfUpperDi = 0;
		int sumOfLowerDi = 0;
		for (int i = 0; i < j.length; i++) {
			for (int k = 0; k < j[i].length; k++) {
				if (k>i) {
					sumOfUpperDi += j[i][k];
				}
				else if (i>k) {
					sumOfLowerDi +=j[i][k];
				}
			}
		}
		System.out.println("Sum Of Upper Digonal Element Are "+sumOfUpperDi);
		System.out.println("Sum Of Lower Digonal Element Are "+sumOfLowerDi);
		System.out.println(sumOfUpperDi==sumOfLowerDi?"Both Sum Are Same":"Both Sum are Diffrent");
	}
}
