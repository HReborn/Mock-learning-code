package dsa1.divideandconqueralgos;

public class StraussMatrixMultiplication extends ValidMatrixMultiplication implements QuadrantDivision {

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
		
		int[][] M1 = executarMultiplicacaoRecursiva(QuadrantDivision.somar(A, D), QuadrantDivision.somar(E, H));
	    int[][] M2 = executarMultiplicacaoRecursiva(QuadrantDivision.somar(C, D), E);
	    int[][] M3 = executarMultiplicacaoRecursiva(A, QuadrantDivision.subtrair(F, H));
	    int[][] M4 = executarMultiplicacaoRecursiva(D, QuadrantDivision.subtrair(G, E));
	    int[][] M5 = executarMultiplicacaoRecursiva(QuadrantDivision.somar(A, B), H);
	    int[][] M6 = executarMultiplicacaoRecursiva(QuadrantDivision.subtrair(C, A), QuadrantDivision.somar(E, F));
	    int[][] M7 = executarMultiplicacaoRecursiva(QuadrantDivision.subtrair(B, D), QuadrantDivision.somar(G, H));
	    
	    // --- MONTANDO OS QUADRANTES DO RESULTADO ---
	    int[][] R11 = QuadrantDivision.somar(QuadrantDivision.subtrair(QuadrantDivision.somar(M1, M4), M5), M7);
	    int[][] R12 = QuadrantDivision.somar(M3, M5);
	    int[][] R21 = QuadrantDivision.somar(M2, M4);
	    int[][] R22 = QuadrantDivision.somar(QuadrantDivision.subtrair(QuadrantDivision.somar(M1, M3), M2), M6);
	    
	    // JUNTA OS 4 QUADRANTES DE VOLTA EM UMA MATRIZ MAIOR
	    return QuadrantDivision.joinMatrix(R11, R12, R21, R22);
	}
}
