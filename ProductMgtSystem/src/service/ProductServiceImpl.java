package service;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import entity.Products;
import util.HibernateCfg;

public class ProductServiceImpl implements ProductsService{
	 SessionFactory  sf =HibernateCfg.getSessionFactory();
	 
	
	@Override
	public void addProducts() {
		
		Session s =sf.openSession();
		Transaction tx = s.beginTransaction();
		Products p = new Products();
		p.setPname("Laptop");
		p.setCategory("Electronics");
		p.setPrice(56000);
		s.save(p);
		tx.commit();
		System.out.println("Product added!!");
		
	}

	@Override
	public void getProduct() {
		Session s = sf.openSession();
		Products p =s.get(Products.class, 2);
//		System.out.println(p);
		System.out.println("Product details: "+ p);
		
	}

	@Override
	public void updateProduct() {
		
	
		
	}

	@Override
	public void deleteProduct() {
		// TODO Auto-generated method stub
		
	}

}
