package dsa1.divideandconqueralgos;

import java.util.Arrays;

public class Main {
	public static void main(String[] args) {
	    int[][] a = {
	        {1, 2, 3},
	        null};
	    int[][] b = {
	        {4, 5},
	        {0, 1},
	        {2, 3}};
	    int[][] c = {
	    	    {1, 2, -1, 0, 3},
	    	    {0, 3,  2, 1, -2},
	    	    {2, 1,  0, 4,  1},
	    	    {-1, 0, 1, 2,  3}};
    	int[][] d = {
    	    {2,  1, 0},
    	    {-1, 3, 4},
    	    null,
    	    {3, -1, 0},
    	    {1,  0, 2}};
    	int[][] e = {null,null,null,null,null};
    	int[][] f = {
	    	    {1, 2, -1, 0, 3},
	    	    {0, 3,  2, 1, -2},
	    	    {2, 0, 4, 1},
	    	    {-1, 2, 3}};
	    ValidMatrixMultiplication iterativeAlgorithm = new IterativeMatrixMultiplication();
	    ValidMatrixMultiplication quadrantAlgorithm = new QuadrantMatrixMultiplication();
	    ValidMatrixMultiplication straussAlgorithm = new StraussMatrixMultiplication();
	    
	    System.out.println("\n--- Testando erros dimensões não pode multiplicar: ---");
	    try {imprimirMatriz(iterativeAlgorithm.multiplyMatrices(a, c));} catch (Exception err) {System.out.println(err);};
	    System.out.println("\n--- Testando erro pelo menos uma linha não nula: ---");
	    try {imprimirMatriz(iterativeAlgorithm.multiplyMatrices(c, e));} catch (Exception err) {System.out.println(err);};
	    System.out.println("\n--- Testando erro as duas matrizes tem que ser regulares: ---");
	    try {imprimirMatriz(iterativeAlgorithm.multiplyMatrices(f, d));} catch (Exception err) {System.out.println(err);};
	    
	    System.out.println("\nAlgoritmo interativo: Resultado 1: ");
	    imprimirMatriz(iterativeAlgorithm.multiplyMatrices(a, b));
	    System.out.println("\nAlgoritmo interativo: Resultado 2: ");
	    imprimirMatriz(iterativeAlgorithm.multiplyMatrices(c, d));
	    
	    /*
	    System.out.println("\nAlgoritmo quadrante: Resultado 1: ");
	    imprimirMatriz(quadrantAlgorithm.multiplyMatrices(a, b));
	    System.out.println("\nAlgoritmo quadrante: Resultado 2: ");
	    imprimirMatriz(quadrantAlgorithm.multiplyMatrices(c, d));
	    
	    System.out.println("\nAlgoritmo strauss: Resultado 1: ");
	    imprimirMatriz(straussAlgorithm.multiplyMatrices(a, b));
	    System.out.println("\nAlgoritmo strauss: Resultado 2: ");
	    imprimirMatriz(straussAlgorithm.multiplyMatrices(c, d));
	    */
	}

    private static void imprimirMatriz(int[][] matriz) {
        for (int[] linha : matriz) {
            System.out.println(Arrays.toString(linha));
        }
    }
}