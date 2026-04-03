package com.csc483.assignment1.search;

import java.util.*;

public class HybridSearch {
    private Product[] products;
    private Map<String, List<Product>> nameIndex;
    private int size;
    
    public HybridSearch(int initialCapacity) {
        products = new Product[initialCapacity];
        nameIndex = new HashMap<>();
        size = 0;
    }
    
    public void addProduct(Product newProduct) {
        if (size == products.length) {
            products = Arrays.copyOf(products, products.length * 2);
        }
        
        int insertPos = findInsertionPosition(newProduct.getProductId());
        
        for (int i = size; i > insertPos; i--) {
            products[i] = products[i - 1];
        }
        
        products[insertPos] = newProduct;
        
        nameIndex.computeIfAbsent(newProduct.getProductName(), k -> new ArrayList<>()).add(newProduct);
        
        size++;
    }
    
    public Product searchById(int targetId) {
        int left = 0;
        int right = size - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (products[mid].getProductId() == targetId) {
                return products[mid];
            } else if (products[mid].getProductId() < targetId) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return null;
    }
    
    public List<Product> searchByName(String name) {
        return nameIndex.getOrDefault(name, new ArrayList<>());
    }
    
    private int findInsertionPosition(int id) {
        int left = 0;
        int right = size - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (products[mid].getProductId() < id) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return left;
    }
    
    public int size() { return size; }
}
