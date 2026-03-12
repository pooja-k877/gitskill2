package main;

import dao.ProductDAO;
import dao.ProductHQL;
import entity.Product;

public class App {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        // Insert Products
        dao.insertProduct(new Product("Laptop","Electronics",60000,10));
        dao.insertProduct(new Product("Mobile","Electronics",20000,15));
        dao.insertProduct(new Product("Keyboard","Accessories",1500,25));
        dao.insertProduct(new Product("Mouse","Accessories",800,30));
        dao.insertProduct(new Product("Monitor","Electronics",12000,12));
        dao.insertProduct(new Product("Headphones","Accessories",2500,20));
        dao.insertProduct(new Product("Speaker","Electronics",3000,8));

        System.out.println("Products inserted successfully");

        // HQL Queries
        ProductHQL hql = new ProductHQL();

        System.out.println("\nSort by price ASC");
        hql.sortPriceAsc();

        System.out.println("\nSort by price DESC");
        hql.sortPriceDesc();

        System.out.println("\nSort by quantity highest first");
        hql.sortQuantityDesc();

        System.out.println("\nPagination Results");
        hql.pagination();

        System.out.println("\nAggregate Functions");
        hql.aggregateFunctions();

    }
}