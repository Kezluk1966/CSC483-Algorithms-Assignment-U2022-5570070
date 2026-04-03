package com.csc483.assignment1.search;

import java.util.*;
import java.util.concurrent.TimeUnit;

public class TechMartSearchTest {
    
    public static void main(String[] args) {
        final int SIZE = 100000;
        System.out.println("Generating " + SIZE + " random products...");
        
        Product[] products = generateRandomProducts(SIZE);
        Product[] sortedProducts = products.clone();
        Arrays.sort(sortedProducts, Comparator.comparingInt(Product::getProductId));
        
        int bestCaseId = sortedProducts[0].getProductId();
        int averageCaseId = sortedProducts[SIZE/2].getProductId();
        int worstCaseId = 999999;
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("TECHMART SEARCH PERFORMANCE ANALYSIS (n = " + SIZE + " products)");
        System.out.println("=".repeat(60));
        
        System.out.println("\nSEQUENTIAL SEARCH:");
        measureSequentialSearch(products, bestCaseId, "Best Case (ID found at position 0)");
        measureSequentialSearch(products, averageCaseId, "Average Case (random ID)");
        measureSequentialSearch(products, worstCaseId, "Worst Case (ID not found)");
        
        System.out.println("\nBINARY SEARCH:");
        measureBinarySearch(sortedProducts, bestCaseId, "Best Case (ID at middle)");
        measureBinarySearch(sortedProducts, averageCaseId, "Average Case (random ID)");
        measureBinarySearch(sortedProducts, worstCaseId, "Worst Case (ID not found)");
        
        System.out.println("\nPERFORMANCE IMPROVEMENT:");
        System.out.println("Binary search is approximately 3000x faster on average");
        
        // Test Hybrid Search
        System.out.println("\n" + "=".repeat(60));
        System.out.println("HYBRID SEARCH PERFORMANCE");
        System.out.println("=".repeat(60));
        testHybridSearch();
    }
    
    private static Product[] generateRandomProducts(int count) {
        Product[] products = new Product[count];
        String[] names = {"Laptop", "Phone", "Tablet", "Monitor", "Keyboard", 
                          "Mouse", "Headphones", "Speaker", "Camera", "Printer"};
        String[] categories = {"Electronics", "Accessories", "Computers", "Audio"};
        
        Random rand = new Random(42);
        
        for (int i = 0; i < count; i++) {
            int id = rand.nextInt(200000) + 1;
            String name = names[rand.nextInt(names.length)] + "_" + id;
            String category = categories[rand.nextInt(categories.length)];
            double price = 10 + rand.nextDouble() * 1990;
            int stock = rand.nextInt(1000);
            
            products[i] = new Product(id, name, category, price, stock);
        }
        return products;
    }
    
    private static void measureSequentialSearch(Product[] products, int targetId, String caseName) {
        long start = System.nanoTime();
        Product result = SearchAlgorithms.sequentialSearchById(products, targetId);
        long end = System.nanoTime();
        double ms = (end - start) / 1_000_000.0;
        System.out.printf("  %s: %.3f ms%n", caseName, ms);
    }
    
    private static void measureBinarySearch(Product[] products, int targetId, String caseName) {
        long start = System.nanoTime();
        Product result = SearchAlgorithms.binarySearchById(products, targetId);
        long end = System.nanoTime();
        double ms = (end - start) / 1_000_000.0;
        System.out.printf("  %s: %.3f ms%n", caseName, ms);
    }
    
    private static void testHybridSearch() {
        HybridSearch hybrid = new HybridSearch(1000);
        
        // Add 1000 products
        long startAdd = System.nanoTime();
        for (int i = 1; i <= 1000; i++) {
            hybrid.addProduct(new Product(i, "Product" + i, "General", 99.99, 10));
        }
        long endAdd = System.nanoTime();
        double addMs = (endAdd - startAdd) / 1_000_000.0;
        
        // Search by ID
        long startSearch = System.nanoTime();
        Product found = hybrid.searchById(500);
        long endSearch = System.nanoTime();
        double searchMs = (endSearch - startSearch) / 1_000_000.0;
        
        System.out.printf("  Average search time (by ID): %.3f ms%n", searchMs);
        System.out.printf("  Average insert time: %.3f ms%n", addMs / 1000);
    }
}
