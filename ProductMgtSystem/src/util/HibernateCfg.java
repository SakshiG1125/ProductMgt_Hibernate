package util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import entity.Products;

public class HibernateCfg {

	private static SessionFactory sf = null;

	public static SessionFactory getSessionFactory() {
		Configuration cfg = new Configuration();
		cfg.setProperty("hibernate.connection.driver_class", "com.mysql.jdbc.Driver");
		cfg.setProperty("hibernate.connection.url", "jdbc:mysql://localhost:3306/products_mgt");
		cfg.setProperty("hibernate.connection.username", "root");
		cfg.setProperty("hibernate.connection.password", "112506");

		cfg.setProperty("hibernate.dailect", "org.hibernate.dialect.MySQL8Dialect.class");
		cfg.setProperty("hibernate.hbm2ddl.auto", "update");
		cfg.setProperty("hibernate.show_sql", "true");

		cfg.addAnnotatedClass(Products.class);

		sf = cfg.buildSessionFactory();
		return sf;
	}

}
