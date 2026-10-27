package dsa1.introduction;

import java.util.Arrays;

public class MergeSort {
	
	public int[] sort(int[] unsorted) {
		int[] result = mergeSort(Arrays.copyOf(unsorted, unsorted.length));
		return result;
	}
	
	public int[] mergeSort(int[] original) {
		
		// stop criteria: length 2 and 1. If two, return reversed if unsorted.
		if (original.length == 2 && original[0] > original[1]) {
			return new int[] {original[1], original[0]};
		} 
		if (original.length <= 2) {
			return original;
		}
		
		// divide
		int[][] dividedArray = splitArrayInHalf(original);
		int[] a = dividedArray[0];
		int[] b = dividedArray[1];
		
		// recursive call
		a = mergeSort(a);
		b = mergeSort(b);
		
		// merge
		int[] result = new int[original.length];
		int i = 0;
		int j = 0;
		int k = 0;
		while (k < original.length) {
			
			if (a[i] < b[j]) {
				result[k] = a[i];
				i++;
			} else {
				result[k] = b[j];
				j++;
			}
			k++;
			
			// As both a & b are sorted themselves, if there are 5 from a and 0 from b, just append it to the resulting array
			if (i >= a.length) {
				appendLeftovers(result, b, k, j);
				break;
			} else if (j >= b.length) {
				appendLeftovers(result, a, k, i);
				break;
			}
		}
		return result;
	}
	
	private int[] appendLeftovers(int[] result, int[]leftovers, int k, int current) {
		System.arraycopy(leftovers, current, result, k, leftovers.length-current);
	    return result;
	}

	private int[][] splitArrayInHalf(int[] original) {
		// arbitrarily, a will have 2 elements and b 1 element when the original array has only three
		if (original.length == 3) {
			int[] a = {original[0], original[1]};
			int[] b = {original[2]};
			return new int[][] {a, b};
		}
		int leng = original.length;
		int half = (int) Math.ceil(leng/2);
		return new int[][] {
			Arrays.copyOfRange(original, 0, half),
			Arrays.copyOfRange(original, half, leng)
		};
	}
}