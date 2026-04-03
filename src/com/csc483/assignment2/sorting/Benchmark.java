package com.csc483.assignment2.sorting;

import java.util.*;

public class Benchmark {
    
    public static void main(String[] args) {
        int[] sizes = {100, 1000, 10000};
        
        System.out.println("=".repeat(80));
        System.out.println("SORTING ALGORITHMS COMPARISON - RANDOM DATA");
        System.out.println("=".repeat(80));
        System.out.printf("%-10s %-15s %-15s %-15s %-15s%n", 
                          "Size", "Insertion(ms)", "Merge(ms)", "Quick(ms)", "Heap(ms)");
        System.out.println("-".repeat(80));
        
        for (int size : sizes) {
            int[] original = generateRandomArray(size);
            
            double insertionTime = testAlgorithm("insertion", original.clone());
            double mergeTime = testAlgorithm("merge", original.clone());
            double quickTime = testAlgorithm("quick", original.clone());
            double heapTime = testAlgorithm("heap", original.clone());
            
            System.out.printf("%-10d %-15.2f %-15.2f %-15.2f %-15.2f%n", 
                              size, insertionTime, mergeTime, quickTime, heapTime);
        }
        
        System.out.println("\n" + "=".repeat(80));
        System.out.println("DIFFERENT DATA PATTERNS (n=10,000)");
        System.out.println("=".repeat(80));
        
        testDataPatterns();
    }
    
    private static double testAlgorithm(String name, int[] arr) {
        long start = System.nanoTime();
        
        switch(name) {
            case "insertion": SortingAlgorithms.insertionSort(arr); break;
            case "merge": SortingAlgorithms.mergeSort(arr); break;
            case "quick": SortingAlgorithms.quickSort(arr); break;
            case "heap": SortingAlgorithms.heapSort(arr); break;
        }
        
        long end = System.nanoTime();
        return (end - start) / 1_000_000.0;
    }
    
    private static void testDataPatterns() {
        int size = 10000;
        
        int[] random = generateRandomArray(size);
        int[] sorted = generateSortedArray(size);
        int[] reverse = generateReverseSortedArray(size);
        int[] nearlySorted = generateNearlySortedArray(size);
        int[] duplicates = generateDuplicatesArray(size);
        
        System.out.printf("%-15s %-12s %-12s %-12s %-12s%n", 
                          "Pattern", "Insertion", "Merge", "Quick", "Heap");
        System.out.println("-".repeat(65));
        
        System.out.printf("%-15s %-12.2f %-12.2f %-12.2f %-12.2f%n", 
                          "Random", 
                          testAlgorithm("insertion", random.clone()),
                          testAlgorithm("merge", random.clone()),
                          testAlgorithm("quick", random.clone()),
                          testAlgorithm("heap", random.clone()));
        
        System.out.printf("%-15s %-12.2f %-12.2f %-12.2f %-12.2f%n", 
                          "Sorted",
                          testAlgorithm("insertion", sorted.clone()),
                          testAlgorithm("merge", sorted.clone()),
                          testAlgorithm("quick", sorted.clone()),
                          testAlgorithm("heap", sorted.clone()));
        
        System.out.printf("%-15s %-12.2f %-12.2f %-12.2f %-12.2f%n", 
                          "Reverse",
                          testAlgorithm("insertion", reverse.clone()),
                          testAlgorithm("merge", reverse.clone()),
                          testAlgorithm("quick", reverse.clone()),
                          testAlgorithm("heap", reverse.clone()));
        
        System.out.printf("%-15s %-12.2f %-12.2f %-12.2f %-12.2f%n", 
                          "Nearly Sorted",
                          testAlgorithm("insertion", nearlySorted.clone()),
                          testAlgorithm("merge", nearlySorted.clone()),
                          testAlgorithm("quick", nearlySorted.clone()),
                          testAlgorithm("heap", nearlySorted.clone()));
        
        System.out.printf("%-15s %-12.2f %-12.2f %-12.2f %-12.2f%n", 
                          "Duplicates",
                          testAlgorithm("insertion", duplicates.clone()),
                          testAlgorithm("merge", duplicates.clone()),
                          testAlgorithm("quick", duplicates.clone()),
                          testAlgorithm("heap", duplicates.clone()));
    }
    
    private static int[] generateRandomArray(int size) {
        Random rand = new Random(42);
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) arr[i] = rand.nextInt(size * 10);
        return arr;
    }
    
    private static int[] generateSortedArray(int size) {
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) arr[i] = i;
        return arr;
    }
    
    private static int[] generateReverseSortedArray(int size) {
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) arr[i] = size - i;
        return arr;
    }
    
    private static int[] generateNearlySortedArray(int size) {
        int[] arr = generateSortedArray(size);
        Random rand = new Random(42);
        int swaps = size / 10;
        for (int i = 0; i < swaps; i++) {
            int pos1 = rand.nextInt(size);
            int pos2 = rand.nextInt(size);
            int temp = arr[pos1];
            arr[pos1] = arr[pos2];
            arr[pos2] = temp;
        }
        return arr;
    }
    
    private static int[] generateDuplicatesArray(int size) {
        Random rand = new Random(42);
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) arr[i] = rand.nextInt(10);
        return arr;
    }
}
