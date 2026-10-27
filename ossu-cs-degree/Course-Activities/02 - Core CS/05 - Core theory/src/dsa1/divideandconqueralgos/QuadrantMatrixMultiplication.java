package dsa1.divideandconqueralgos;

public class QuadrantMatrixMultiplication extends ValidMatrixMultiplication implements QuadrantDivision {

	@Override
    int[][] multiplicationAlgorithm(int[][] x, int[][] y) {
        int originalRows = x.length;
        int originalColumns = y[0].length;
        
        int[][] resultPadded = executarMultiplicacaoRecursiva(x, y);
        
        return QuadrantDivision.removePadding(resultPadded, originalRows, originalColumns);
    }
	
	private int[][] executarMultiplicacaoRecursiva(int[][] x, int[][] y) {
		// keeps the expected result to use on the remove padding function
		
		boolean areBothOneByOne = x.length == 1 && x[0].length == 1 && y.length == 1 && y[0].length == 1;
		if (areBothOneByOne) {
			return new int[][] {{x[0][0]*y[0][0]}};
		}
		
		//Padding will be necessary if uneven lines and/or columns number
		int[][] paddedX = QuadrantDivision.addPaddingIfNecessary(x);
		int[][] paddedY = QuadrantDivision.addPaddingIfNecessary(y);
		int[][][] segmentedX = QuadrantDivision.segmentMatrix(paddedX);
		int[][][] segmentedY = QuadrantDivision.segmentMatrix(paddedY);
		int[][] A = segmentedX[0];
		int[][] B = segmentedX[1];
		int[][] C = segmentedX[2];
		int[][] D = segmentedX[3];
		int[][] E = segmentedY[0];
		int[][] F = segmentedY[1];
		int[][] G = segmentedY[2];
		int[][] H = segmentedY[3];
		
		int[][] AE = this.executarMultiplicacaoRecursiva(A, E);
		int[][] BG = this.executarMultiplicacaoRecursiva(B, G);
		int[][] AF = this.executarMultiplicacaoRecursiva(A, F);
		int[][] BH = this.executarMultiplicacaoRecursiva(B, H);
		int[][] CE = this.executarMultiplicacaoRecursiva(C, E);
		int[][] DG = this.executarMultiplicacaoRecursiva(D, G);
		int[][] CF = this.executarMultiplicacaoRecursiva(C, F);
		int[][] DH = this.executarMultiplicacaoRecursiva(D, H);
		
		int[][] firstQuadrant = QuadrantDivision.somar(AE, BG);
		int[][] secondQuadrant = QuadrantDivision.somar(AF, BH);	
		int[][] thirdQuadrant = QuadrantDivision.somar(CE, DG);
		int[][] fourthQuadrant = QuadrantDivision.somar(CF, DH);
		
		return QuadrantDivision.joinMatrix(firstQuadrant, secondQuadrant, thirdQuadrant, fourthQuadrant);
	}
}