package com.klu.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import com.klu.entity.Product;

public class MainApp {
	public static void main(String[] args) {
		  SessionFactory sf= new Configuration().configure().addAnnotatedClass(Product.class).buildSessionFactory();
		  Session session=sf.openSession();
		  Transaction tx=session.beginTransaction();
		    session.persist(new Product("Laptop","Electronics",60000,10));
	        session.persist(new Product("Mouse","Electronics",500,50));
	        session.persist(new Product("Keyboard","Electronics",1200,30));
	        session.persist(new Product("Notebook","Stationery",80,100));
	        session.persist(new Product("Pen","Stationery",20,200));
	        session.persist(new Product("Headphones","Electronics",2500,15));
	        session.persist(new Product("Chair","Furniture",3000,5));

	        tx.commit();
	        // Sort by price ASC
	        Query<Product> q1 = session.createQuery("FROM Product ORDER BY price ASC",Product.class);
	        q1.list().forEach(p -> System.out.println(p.getName()+" "+p.getPrice()));

	        // Sort by price DESC
	        Query<Product> q2 = session.createQuery("FROM Product ORDER BY price DESC",Product.class);
	        q2.list().forEach(p -> System.out.println(p.getName()+" "+p.getPrice()));

	        // Sort by quantity highest first
	        Query<Product> q3 = session.createQuery("FROM Product ORDER BY quantity DESC",Product.class);
	        q3.list().forEach(p -> System.out.println(p.getName()+" "+p.getQuantity()));

	        // Pagination first 3
	        Query<Product> q4 = session.createQuery("FROM Product",Product.class);
	        q4.setFirstResult(0);
	        q4.setMaxResults(3);
	        q4.list().forEach(p -> System.out.println(p.getName()));

	        // Pagination next 3
	        Query<Product> q5 = session.createQuery("FROM Product",Product.class);
	        q5.setFirstResult(3);
	        q5.setMaxResults(3);
	        q5.list().forEach(p -> System.out.println(p.getName()));

	        // Count total products
	        Query<Long> q6 = session.createQuery("SELECT COUNT(p) FROM Product p",Long.class);
	        System.out.println("Total Products = "+q6.getSingleResult());

	        // Count quantity > 0
	        Query<Long> q7 = session.createQuery("SELECT COUNT(p) FROM Product p WHERE p.quantity > 0",Long.class);
	        System.out.println("Available Products = "+q7.getSingleResult());

	        // Count grouped by description
	        Query<Object[]> q8 = session.createQuery(
	                "SELECT description, COUNT(*) FROM Product GROUP BY description");

	        for(Object[] r : q8.list()){
	            System.out.println(r[0]+" : "+r[1]);
	        }

	        // Min and Max price
	        Query<Object[]> q9 = session.createQuery(
	                "SELECT MIN(price), MAX(price) FROM Product");

	        Object[] result = q9.getSingleResult();
	        System.out.println("Min Price = "+result[0]);
	        System.out.println("Max Price = "+result[1]);

	        // Filter price range
	        Query<Product> q10 = session.createQuery(
	                "FROM Product WHERE price BETWEEN :min AND :max",Product.class);
	        q10.setParameter("min",100);
	        q10.setParameter("max",5000);
	        q10.list().forEach(p -> System.out.println(p.getName()+" "+p.getPrice()));

	        // Names starting with L
	        Query<Product> q11 = session.createQuery(
	                "FROM Product WHERE name LIKE 'L%'",Product.class);
	        q11.list().forEach(p -> System.out.println(p.getName()));

	        // Names ending with p
	        Query<Product> q12 = session.createQuery(
	                "FROM Product WHERE name LIKE '%p'",Product.class);
	        q12.list().forEach(p -> System.out.println(p.getName()));

	        // Names containing 'top'
	        Query<Product> q13 = session.createQuery(
	                "FROM Product WHERE name LIKE '%top%'",Product.class);
	        q13.list().forEach(p -> System.out.println(p.getName()));

	        // Names with exact length 5
	        Query<Product> q14 = session.createQuery(
	                "FROM Product WHERE length(name)=5",Product.class);
	        q14.list().forEach(p -> System.out.println(p.getName()));

	        session.close();
	        sf.close();
		
	}

   
}