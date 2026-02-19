package com.exp3.hql.demo;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import com.exp3.hql.entity.Product;
import com.exp3.hql.loader.ProductDataLoader;
import com.exp3.hql.util.HibernateUtil;

public class HQLDemo {

    public static void main(String[] args) {

        SessionFactory factory = HibernateUtil.getSessionFactory();
        Session session = factory.openSession();

        // RUN ONLY ONCE, THEN COMMENT
         ProductDataLoader.loadData(session);

        // Sort by price ascending
        Query<Product> q1 = session.createQuery(
                "FROM Product p ORDER BY p.price ASC", Product.class);
        List<Product> products = q1.list();

        System.out.println("=== Products Sorted by Price (ASC) ===");
        for (Product p : products) {
            System.out.println(p);
        }

        // Count products
        Query<Long> q2 = session.createQuery(
                "SELECT COUNT(p) FROM Product p", Long.class);
        System.out.println("\nTotal Products: " + q2.uniqueResult());

        // Min & Max price
        Query<Object[]> q3 = session.createQuery(
                "SELECT MIN(p.price), MAX(p.price) FROM Product p", Object[].class);
        Object[] result = q3.uniqueResult();

        System.out.println("Min Price: " + result[0]);
        System.out.println("Max Price: " + result[1]);

        session.close();
        factory.close();
    }
}