package dsa1.divideandconqueralgos;

import java.util.Arrays;

abstract class ValidMatrixMultiplication {
	
	abstract int[][] multiplicationAlgorithm(int[][] x, int[][] y); 
	
	public final int[][] multiplyMatrices(int[][] x, int[][] y) {
		this.validadeOneNonNullLineInBothArrays(x, y);
		x = changeNullLinesToZero(x);
		y = changeNullLinesToZero(y);
		this.validateMultiplication(x,y);
		return multiplicationAlgorithm(x,y);
	}
	
	private void validadeOneNonNullLineInBothArrays(int[][] x, int[][] y) {
		boolean anyNonNullLineX = Arrays.stream(x).anyMatch(line -> line != null);
		boolean anyNonNullLineY = Arrays.stream(y).anyMatch(line -> line != null);
		
		if (!(anyNonNullLineX && anyNonNullLineY)) {
			throw new IllegalArgumentException("At least one line from both matrices must be non-null or initialized.");
		}
	}

	private void validateMultiplication(int[][] x, int[][] y) {
		int xColumns = x[0].length;
		int xRows = x.length;
		int yColumns = y[0].length;
		int yRows = y.length;
		
		int xTotalElements = Arrays.stream(x)
								  .mapToInt(line -> line.length)
								  .sum();
		int yTotalElements = Arrays.stream(y)
				  .mapToInt(line -> line.length)
				  .sum();
		if (xRows*xColumns != xTotalElements || yRows*yColumns != yTotalElements) {
			throw new IllegalArgumentException("Both must be a regular n1xn2 matrix.");
		} 
		if (xColumns != yRows) {
			throw new IllegalArgumentException("First matrix columns must be the same lenght to the rows of the second matrix.");
		}
	}
	
	private int[][] changeNullLinesToZero(int[][] mat) {
		int colunas = 0;
		int i = 0;
		int[] currLine = null;
		while (colunas == 0) {
			currLine = mat[i];
			if (currLine != null) {
				colunas = currLine.length;
			}
			i++;
		}
		final int nonNullColumns = colunas;
		mat = Arrays.stream(mat)
			  .map(line ->  {
				  return line == null ? line = new int[nonNullColumns] : line;  
			  })
			  .toArray(int[][]::new);
		return mat;
	}
}