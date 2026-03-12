package main;

import dao.ProductDAO;
import entity.Product;

public class App {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        // Insert Products
        Product p1 = new Product("Laptop", "Dell Laptop", 60000, 10);
        dao.insertProduct(p1);

        Product p2 = new Product("Mobile", "Samsung Phone", 20000, 15);
        dao.insertProduct(p2);

        // Retrieve Product
        Product product = dao.getProduct(1);
        System.out.println("Product Name: " + product.getName());

        // Update Product
        dao.updateProduct(1, 55000, 8);

        // Delete Product
        dao.deleteProduct(2);

        System.out.println("CRUD Operations Completed");
    }
}