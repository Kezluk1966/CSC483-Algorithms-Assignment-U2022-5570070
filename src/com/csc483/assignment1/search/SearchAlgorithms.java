package com.csc483.assignment1.search;

public class SearchAlgorithms {
    
    public static Product sequentialSearchById(Product[] products, int targetId) {
        for (Product p : products) {
            if (p != null && p.getProductId() == targetId) {
                return p;
            }
        }
        return null;
    }
    
    public static Product binarySearchById(Product[] products, int targetId) {
        int left = 0;
        int right = products.length - 1;
        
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
    
    public static Product searchByName(Product[] products, String targetName) {
        for (Product p : products) {
            if (p != null && p.getProductName().equalsIgnoreCase(targetName)) {
                return p;
            }
        }
        return null;
    }
    
    public static Product[] addProductSorted(Product[] products, Product newProduct) {
        Product[] newArray = new Product[products.length + 1];
        int insertPos = 0;
        
        while (insertPos < products.length && 
               products[insertPos].getProductId() < newProduct.getProductId()) {
            newArray[insertPos] = products[insertPos];
            insertPos++;
        }
        
        newArray[insertPos] = newProduct;
        
        for (int i = insertPos; i < products.length; i++) {
            newArray[i + 1] = products[i];
        }
        
        return newArray;
    }
}
