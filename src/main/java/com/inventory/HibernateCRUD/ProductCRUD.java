package com.inventory.HibernateCRUD;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class ProductCRUD {

    public static void main(String[] args) {

        // Hibernate configuration without XML
        Configuration cfg = new Configuration();

        cfg.setProperty("hibernate.connection.driver_class", "com.mysql.cj.jdbc.Driver");
        cfg.setProperty("hibernate.connection.url", "jdbc:mysql://localhost:3306/inventorydb");
        cfg.setProperty("hibernate.connection.username", "root");
        cfg.setProperty("hibernate.connection.password", "Vedahasini@2007");   // change if your mysql has password
        cfg.setProperty("hibernate.dialect", "org.hibernate.dialect.MySQL8Dialect");
        cfg.setProperty("hibernate.hbm2ddl.auto", "update");
        cfg.setProperty("hibernate.show_sql", "true");

        cfg.addAnnotatedClass(Product.class);

        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();

        // =====================
        // CREATE (Insert)
        // =====================
        session.beginTransaction();

        Product p1 = new Product("Laptop", "Electronics", 50000, 10);
        Product p2 = new Product("Mouse", "Accessories", 500, 50);
        Product p3 = new Product("Keyboard", "Accessories", 1500, 30);

        session.save(p1);
        session.save(p2);
        session.save(p3);

        session.getTransaction().commit();

        System.out.println("Products inserted successfully");

        // =====================
        // READ (Retrieve by ID)
        // =====================
        session.beginTransaction();

        Product product = session.get(Product.class, 1);

        if (product != null) {
            System.out.println("Product Found: " + product.getName() + " Price: " + product.getPrice());
        }

        session.getTransaction().commit();

        // =====================
        // UPDATE
        // =====================
        session.beginTransaction();

        Product updateProduct = session.get(Product.class, 1);

        if (updateProduct != null) {
            updateProduct.setPrice(55000);
            session.update(updateProduct);
            System.out.println("Product price updated");
        }

        session.getTransaction().commit();

        // =====================
        // DELETE
        // =====================
        session.beginTransaction();

        Product deleteProduct = session.get(Product.class, 3);

        if (deleteProduct != null) {
            session.delete(deleteProduct);
            System.out.println("Product deleted");
        }

        session.getTransaction().commit();

        session.close();
        factory.close();
    }
}