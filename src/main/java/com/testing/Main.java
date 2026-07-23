package com.testing;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello");
        int[][] sortNumbers = new int[][] {
            {70, 61, 72, 83, 38},
            {7, 2, 76, 4, 99},
            {28, 9, 13, 78, 19},
            {68, 84, 41, 62, 18},
            {37, 57, 40, 13, 50}
        };
        int len = sortNumbers.length;
        for (int i = 0; i < len; ++i){
            int[] sortingArray = sortNumbers[i];
            System.out.println("Old Array");
            System.out.print(Arrays.toString(sortingArray));
            System.out.println();
            BubbleSort.bubbleSort(sortingArray);
            System.out.println("New Array");
            System.out.print(Arrays.toString(sortingArray));
            System.out.println();
        }
    }
}