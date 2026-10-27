package dsa1.divideandconqueralgos;

public interface QuadrantDivision {
	
	static int[][][] segmentMatrix(int[][] mat) {
	    int halfLines = mat.length / 2;
	    int halfColumns = mat[0].length / 2;
	    
	    int[][][] result = new int[4][halfLines][halfColumns];
	    
	    for (int i = 0; i < halfLines; i++) {
	        // Lado Superior
	        System.arraycopy(mat[i], 0, result[0][i], 0, halfColumns);
	        System.arraycopy(mat[i], halfColumns, result[1][i], 0, halfColumns);
	        
	        // Lado Inferior
	        int linhaInferior = i + halfLines;
	        System.arraycopy(mat[linhaInferior], 0, result[2][i], 0, halfColumns);
	        System.arraycopy(mat[linhaInferior], halfColumns, result[3][i], 0, halfColumns);
	    }
	    
	    return result;
	}

	
	static int[][] removePadding(int[][] mat, int originalRows, int originalColumns) {
	    int[][] result = new int[originalRows][originalColumns];
	    for (int i = 0; i < originalRows; i++) {
	        System.arraycopy(mat[i], 0, result[i], 0, originalColumns);
	    }
	    return result;
	}

	static int[][] addPaddingIfNecessary(int[][] mat) {
	    int lines = mat.length;
	    int columns = mat[0].length;
	    
	    // 1. Se já for quadrada E for uma potência de 2, não precisa mexer
	    if (lines == columns && isPowerOfTwo(lines)) {
	        return mat;
	    }
	    
	    // 2. Encontra o maior valor entre a quantidade de linhas e colunas (ex: entre 2 e 5, escolhe 5)
	    int maxDimension = Math.max(lines, columns);
	    
	    // 3. Calcula a próxima potência de 2 estável baseada nesse maior valor (ex: de 5, vai para 8)
	    int targetSize = nextPowerOfTwo(maxDimension);
	    
	    // 4. Descobre quantas linhas (i) e colunas (j) faltam para chegar no tamanho alvo comum (8x8)
	    int i = targetSize - lines;
	    int j = targetSize - columns;
	    
	    // 5. Aloca a nova matriz perfeitamente quadrada (ex: 8x8) cheia de zeros
	    int[][] result = new int[mat.length + i][mat[0].length + j];
	    for (int line = 0; line < mat.length; line++) {
	        System.arraycopy(mat[line], 0, result[line], 0, mat[line].length);
	    }
	    
	    return result;
	}


	// Verifica se um número é potência de 2 usando truque binário (Ultra rápido)
	private static boolean isPowerOfTwo(int number) {
	    return number > 0 && (number & (number - 1)) == 0;
	}

	// Método auxiliar para encontrar a próxima potência de 2 maior ou igual ao número
	private static int nextPowerOfTwo(int number) {
	    if (number <= 1) return 1;
	    int power = 1;
	    while (power < number) {
	        power *= 2;
	    }
	    return power;
	}
	
	static int[][] joinMatrix(int[][] A, int[][] B, int[][] C, int[][] D) {
	    int halfLines = A.length;
	    int halfColumns = A[0].length; // 👈 CORREÇÃO: era A.length
	    
	    int[][] result = new int[halfLines * 2][halfColumns * 2];
	    
	    for (int i = 0; i < halfLines; i++) {
	        // Metade Superior
	        System.arraycopy(A[i], 0, result[i], 0, halfColumns);
	        System.arraycopy(B[i], 0, result[i], halfColumns, halfColumns);
	        
	        // Metade Inferior
	        int linhaInferior = i + halfLines;
	        System.arraycopy(C[i], 0, result[linhaInferior], 0, halfColumns);
	        System.arraycopy(D[i], 0, result[linhaInferior], halfColumns, halfColumns);
	    }
	    
	    return result;
	}
	
	static int[][] somar(int[][] a, int[][] b) {
	    int linhas = a.length;
	    int colunas = a[0].length;
	    int[][] resultado = new int[linhas][colunas];
	    
	    for (int i = 0; i < linhas; i++) {
	        for (int j = 0; j < colunas; j++) {
	            resultado[i][j] = a[i][j] + b[i][j];
	        }
	    }
	    return resultado;
	}

    static int[][] subtrair(int[][] a, int[][] b) {
        int linhas = a.length;
        int colunas = a[0].length;
        int[][] resultado = new int[linhas][colunas];
        
        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j < colunas; j++) {
                resultado[i][j] = a[i][j] - b[i][j];
            }
        }
        return resultado;
    }
}
