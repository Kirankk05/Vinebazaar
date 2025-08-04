package com.vinebazaar.dao;

import java.util.List;
import com.vinebazaar.model.Product;

/**
 * ProductDAO defines operations related to product management
 * including creation, update, deletion, and retrieval.
 */
public interface ProductDAO {

    /**
     * Adds a new product to the database.
     * 
     * @param product the Product object to add
     * @return true if the product was added successfully, false otherwise
     */
    boolean addProduct(Product product);

    /**
     * Updates an existing product.
     * 
     * @param product the Product object with updated fields
     * @return true if update was successful, false otherwise
     */
    boolean updateProduct(Product product);

    /**
     * Deletes a product by its ID.
     * 
     * @param productId the ID of the product to delete
     * @return true if deletion was successful, false otherwise
     */
    boolean deleteProduct(int productId);

    /**
     * Retrieves a product by its ID.
     * 
     * @param productId the ID of the product to retrieve
     * @return the Product object, or null if not found
     */
    Product getProductById(int productId);

    /**
     * Retrieves all products from the database.
     * 
     * @return a List of Product objects
     */
    List<Product> getAllProducts();

    /**
     * Retrieves products by a specific category.
     * Example categories: "fertilizer", "pesticide", "seed"
     * 
     * @param category the category name
     * @return a List of Product objects under the given category
     */
    List<Product> getProductsByCategory(String category);
}
