package arrays;

import java.util.Arrays;

public class ArrayApp {
  public static void main(String[] args) {
    int[] numbers = {
        1, 2323, 32323, 45454, 121, 33232
    };

    int[][] arrays = {
        { 1, 2, 3, 4, 5, 6, 7, 8, 9 },
        { 1, 3, 4, 5, 6, 7, 8, 9, 8 }
    };

    boolean areEqual = Arrays.equals(arrays[0], arrays[0]);
    System.out.println(areEqual);

    Arrays.sort(numbers);
    int[] result = Arrays.copyOf(numbers, 4);
    System.out.println(Arrays.toString(numbers));
    System.out.println(Arrays.binarySearch(numbers, 2323));
    System.out.println(Arrays.toString(result));
  }
}
