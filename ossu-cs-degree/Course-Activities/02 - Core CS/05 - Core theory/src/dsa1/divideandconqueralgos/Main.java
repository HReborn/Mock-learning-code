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
    	int[][] g = {
        	    {1, 0, -1, 2, 3, 0, 1, -2, 4, 1, 0, 2, -1, 3, 1, 0, 1},
        	    null,
        	    {2, 1, 0, -1, 1, 3, 2, 4, 0, -1, 2, 1, 0, 3, -2, 1, 4}
        	};
    	int[][] h = {
    	    {2, 1, 0, 3, -1, 4, 1, 0, 2, 1},
    	    {1, -2, 3, 0, 1, 2, -1, 4, 0, 3},
    	    {0, 4, 1, -1, 2, 0, 3, 1, -2, 1},
    	    {3, 1, -2, 4, 0, 1, 2, -1, 3, 0},
    	    null,
    	    {1, 0, 2, -3, 1, 4, 0, 2, -1, 1},
    	    {-1, 3, 0, 1, 2, -4, 1, 3, 0, 2},
    	    {2, 1, -1, 0, 3, 1, 4, -2, 1, 0},
    	    {0, 2, 4, 1, -1, 0, 2, 3, 1, -2},
    	    {3, -1, 0, 2, 4, 1, -3, 0, 2, 1},
    	    null,
    	    {1, 4, -2, 0, 1, 3, 2, -1, 4, 0},
    	    {-2, 1, 3, 4, 0, -1, 1, 2, 0, 3},
    	    {4, 0, 1, -2, 3, 2, -1, 0, 4, 1},
    	    {0, 3, -1, 1, 2, 4, 0, -3, 1, 2},
    	    null,
    	    {2, -1, 4, 0, 3, 1, -2, 4, 1, 0}
    	};

	    ValidMatrixMultiplication iterativeAlgorithm = new IterativeMatrixMultiplication();
	    ValidMatrixMultiplication quadrantAlgorithm = new QuadrantMatrixMultiplication();
	    ValidMatrixMultiplication straussAlgorithm = new StraussMatrixMultiplication();
	    
	    System.out.println("\n--- Testando erros dimensões não pode multiplicar: ---");
	    try {imprimirMatriz(iterativeAlgorithm.multiplyMatrices(a, c));} catch (Exception err) {System.out.println(err);};
	    System.out.println("\n--- Testando erro pelo menos uma linha não nula: ---");
	    try {imprimirMatriz(iterativeAlgorithm.multiplyMatrices(c, e));} catch (Exception err) {System.out.println(err);};
	    System.out.println("\n--- Testando erro as duas matrizes tem que ser regulares: ---");
	    try {imprimirMatriz(iterativeAlgorithm.multiplyMatrices(f, d));} catch (Exception err) {System.out.println(err);};
	    
	    
	    System.out.println("\nmatriz a: ");
	    imprimirMatriz(a);
	    System.out.println("\nmatriz b: ");
	    imprimirMatriz(b);
	    System.out.println("\nmatriz c: ");
	    imprimirMatriz(c);
	    System.out.println("\nmatriz d: ");
	    imprimirMatriz(d);
	    System.out.println("\nmatriz g: ");
	    imprimirMatriz(g);
	    System.out.println("\nmatriz h: ");
	    imprimirMatriz(h);
	    
	    System.out.println("\nAlgoritmo iterativo: Resultado 1 a x b: ");
	    imprimirMatriz(iterativeAlgorithm.multiplyMatrices(a, b));
	    System.out.println("\nAlgoritmo iterativo: Resultado 2 c x d: ");
	    imprimirMatriz(iterativeAlgorithm.multiplyMatrices(c, d));
	    System.out.println("\nAlgoritmo iterativo: Resultado 3 g x h: ");
	    imprimirMatriz(iterativeAlgorithm.multiplyMatrices(g, h));
	    
	    
	    System.out.println("\nAlgoritmo quadrante: Resultado 1 a x b: ");
	    imprimirMatriz(quadrantAlgorithm.multiplyMatrices(a, b));
	    System.out.println("\nAlgoritmo quadrante: Resultado 2 c x d: ");
	    imprimirMatriz(quadrantAlgorithm.multiplyMatrices(c, d));
	    System.out.println("\nAlgoritmo quadrante: Resultado 3 g x h: ");
	    imprimirMatriz(quadrantAlgorithm.multiplyMatrices(g, h));
	    
	    
	    System.out.println("\nAlgoritmo strauss: Resultado 1: ");
	    imprimirMatriz(straussAlgorithm.multiplyMatrices(a, b));
	    System.out.println("\nAlgoritmo strauss: Resultado 2: ");
	    imprimirMatriz(straussAlgorithm.multiplyMatrices(c, d));
	    System.out.println("\nAlgoritmo strauss: Resultado 3 g x h: ");
	    imprimirMatriz(straussAlgorithm.multiplyMatrices(g, h));
	}

    private static void imprimirMatriz(int[][] matriz) {
        for (int[] linha : matriz) {
            System.out.println(Arrays.toString(linha));
        }
    }
}