package com.testing;

public class BubbleSort {
    static void bubbleSort(int[] A){
        int n = A.length;
        for (int i = 0; i < n - 1; ++i){
            for (int j = 0; j < n - i - 1; ++j){
                if (A[j] > A[j+1]){
                    int X = A[j];
                    A[j] = A[j+1];
                    A[j+1] = X;
                }
            }
        }
    }
}