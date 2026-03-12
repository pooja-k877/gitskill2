package dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import entity.Product;
import util.HibernateUtil;

public class ProductHQL {

    // Sort by price ascending
    public void sortPriceAsc() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Query<Product> q = session.createQuery(
                "from Product order by price asc", Product.class);

        List<Product> list = q.list();

        list.forEach(p -> System.out.println(p.getName()+" "+p.getPrice()));

        session.close();
    }

    // Sort by price descending
    public void sortPriceDesc() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Query<Product> q = session.createQuery(
                "from Product order by price desc", Product.class);

        q.list().forEach(p -> System.out.println(p.getName()+" "+p.getPrice()));

        session.close();
    }

    // Sort by quantity highest first
    public void sortQuantityDesc() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Query<Product> q = session.createQuery(
                "from Product order by quantity desc", Product.class);

        q.list().forEach(p -> System.out.println(p.getName()+" "+p.getQuantity()));

        session.close();
    }

    // Pagination
    public void pagination() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Query<Product> q = session.createQuery("from Product", Product.class);

        q.setFirstResult(0);
        q.setMaxResults(3);

        System.out.println("First 3 Products");

        q.list().forEach(p -> System.out.println(p.getName()));

        Query<Product> q2 = session.createQuery("from Product", Product.class);

        q2.setFirstResult(3);
        q2.setMaxResults(3);

        System.out.println("Next 3 Products");

        q2.list().forEach(p -> System.out.println(p.getName()));

        session.close();
    }

    // Aggregate functions
    public void aggregateFunctions() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        System.out.println("Total Products: "
                + session.createQuery("select count(*) from Product").uniqueResult());

        System.out.println("Products with quantity > 0: "
                + session.createQuery("select count(*) from Product where quantity>0").uniqueResult());

        System.out.println("Minimum Price: "
                + session.createQuery("select min(price) from Product").uniqueResult());

        System.out.println("Maximum Price: "
                + session.createQuery("select max(price) from Product").uniqueResult());

        session.close();
    }
}