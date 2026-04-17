package com.entity;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;


public class Main {
    public static void main(String[] args) {

        // hibernate.cfg.xmll to read file we need to create object of Configuration class.
        Configuration cfg = new Configuration();
        cfg.configure();
        System.out.println("1");

        cfg.addAnnotatedClass(Employee.class);
        System.out.println("2");
        // to get session from sessionFactory
        SessionFactory sessionFactory = cfg.buildSessionFactory();
        System.out.println("3");

        Session session = sessionFactory.openSession(); // we can perform database operation from session
        System.out.println("4");
    }
}
