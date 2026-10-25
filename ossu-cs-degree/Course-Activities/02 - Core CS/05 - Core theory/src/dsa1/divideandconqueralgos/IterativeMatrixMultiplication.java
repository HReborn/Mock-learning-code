package dsa1.divideandconqueralgos;

// by extending this class, it'll validate the multiplication everytime we run the parent method
public class IterativeMatrixMultiplication extends ValidMatrixMultiplication {
		
	@Override
	public int[][] multiplicationAlgorithm(int[][] x, int[][] y) {
		int xRows = x.length;
		int yColumns = y[0].length;
		int[][] result = new int[xRows][yColumns];
		for (int i=0;i<xRows;i++) {
			for (int j=0;j<yColumns;j++) {
				// k goes up to inner matrix dimensions xcolumns or yrows
				// because xColumns must be equal to yRows
				for (int k=0;k<y.length;k++) {
					result[i][j] += x[i][k]*y[k][j];
				}
			}
		}
		return result;
	}
}
