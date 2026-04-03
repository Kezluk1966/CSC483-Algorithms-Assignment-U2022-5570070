package com.csc483.assignment1.search;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

class SearchTest {
    private Product[] products;
    private Product[] sortedProducts;
    
    @BeforeEach
    void setUp() {
        products = new Product[]{
            new Product(3, "Tablet", "Computers", 399.99, 15),
            new Product(1, "Laptop", "Electronics", 999.99, 10),
            new Product(2, "Phone", "Electronics", 699.99, 20)
        };
        
        sortedProducts = new Product[]{
            new Product(1, "Laptop", "Electronics", 999.99, 10),
            new Product(2, "Phone", "Electronics", 699.99, 20),
            new Product(3, "Tablet", "Computers", 399.99, 15)
        };
    }
    
    @Test
    void testSequentialSearchFound() {
        Product result = SearchAlgorithms.sequentialSearchById(products, 2);
        assertNotNull(result);
        assertEquals(2, result.getProductId());
        assertEquals("Phone", result.getProductName());
    }
    
    @Test
    void testSequentialSearchNotFound() {
        Product result = SearchAlgorithms.sequentialSearchById(products, 99);
        assertNull(result);
    }
    
    @Test
    void testBinarySearchFound() {
        Product result = SearchAlgorithms.binarySearchById(sortedProducts, 2);
        assertNotNull(result);
        assertEquals(2, result.getProductId());
    }
    
    @Test
    void testBinarySearchNotFound() {
        Product result = SearchAlgorithms.binarySearchById(sortedProducts, 99);
        assertNull(result);
    }
    
    @Test
    void testSearchByNameFound() {
        Product result = SearchAlgorithms.searchByName(products, "Phone");
        assertNotNull(result);
        assertEquals("Phone", result.getProductName());
    }
    
    @Test
    void testSearchByNameNotFound() {
        Product result = SearchAlgorithms.searchByName(products, "NonExistent");
        assertNull(result);
    }
    
    @Test
    void testAddProductSorted() {
        Product newProduct = new Product(2, "NewPhone", "Electronics", 499.99, 5);
        Product[] original = new Product[]{sortedProducts[0], sortedProducts[2]};
        Product[] result = SearchAlgorithms.addProductSorted(original, newProduct);
        
        assertEquals(3, result.length);
        assertEquals(1, result[0].getProductId());
        assertEquals(2, result[1].getProductId());
        assertEquals(3, result[2].getProductId());
    }
    
    @Test
    void testHybridSearch() {
        HybridSearch hybrid = new HybridSearch(10);
        Product p1 = new Product(1, "Laptop", "Electronics", 999.99, 10);
        Product p2 = new Product(2, "Phone", "Electronics", 699.99, 20);
        
        hybrid.addProduct(p1);
        hybrid.addProduct(p2);
        
        assertEquals(2, hybrid.size());
        assertNotNull(hybrid.searchById(1));
        assertEquals("Laptop", hybrid.searchById(1).getProductName());
        assertNotNull(hybrid.searchByName("Laptop"));
        assertEquals(1, hybrid.searchByName("Laptop").size());
    }
    
    @Test
    void testEmptyArraySequential() {
        Product[] empty = new Product[0];
        Product result = SearchAlgorithms.sequentialSearchById(empty, 1);
        assertNull(result);
    }
    
    @Test
    void testEmptyArrayBinary() {
        Product[] empty = new Product[0];
        Product result = SearchAlgorithms.binarySearchById(empty, 1);
        assertNull(result);
    }
}
