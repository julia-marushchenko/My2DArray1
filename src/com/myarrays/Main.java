/**
 *  Java program to create and print 2D array.
 */
package com.myarrays;

import java.util.Arrays;

/**
 *  Main class.
 */
public class Main {

    // Main method to run java program.
    public static void main(String[] args) {

        // 2D array.

        int[][] intMatrix = {
                {1, 1, 1, 1, 1, 8},
                {2, 4, 6, 8, 0, 6},
                {9, 8, 7, 6, 5, 4},
                {5, 9, 6, 9, 4, 0},
                {0, 3, 1, 4, 3, 9},
                {5, 4, 2, 7, 6, 2}
        };

        for (int index = 0; index < intMatrix.length; index++) {

            System.out.print(Arrays.toString(intMatrix[index]) + "\n");

        }
    }
}