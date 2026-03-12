package dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import entity.Product;
import util.HibernateUtil;

public class ProductDAO {

    // INSERT PRODUCT
    public void insertProduct(Product p){
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.save(p);

        tx.commit();
        session.close();
    }

    // GET PRODUCT BY ID
    public Product getProduct(int id){
        Session session = HibernateUtil.getSessionFactory().openSession();

        Product p = session.get(Product.class, id);

        session.close();
        return p;
    }

    // UPDATE PRODUCT
    public void updateProduct(int id, double price, int quantity){
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Product p = session.get(Product.class, id);

        if(p != null){
            p.setPrice(price);
            p.setQuantity(quantity);

            session.update(p);
            System.out.println("Product updated successfully");
        }
        else{
            System.out.println("Product not found");
        }

        tx.commit();
        session.close();
    }

    // DELETE PRODUCT
    public void deleteProduct(int id){
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Product p = session.get(Product.class, id);

        if(p != null){
            session.delete(p);
            System.out.println("Product deleted successfully");
        }
        else{
            System.out.println("Product not found");
        }

        tx.commit();
        session.close();
    }
}