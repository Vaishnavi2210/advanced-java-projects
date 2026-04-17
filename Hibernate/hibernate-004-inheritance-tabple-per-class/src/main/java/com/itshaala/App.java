package com.itshaala;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {
    public static void main(String[] args) {


        Employee emp = new Employee();
        emp.setName("Jay");

        FullTimeEmployee fte = new FullTimeEmployee();
        fte.setName("Gayatri");
        fte.setSalary(80000);

        ContractEmployee cte = new ContractEmployee();
        cte.setName("Vaishnavi");
        cte.setInvoiceAmount(65000);

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sessionFactory = cfg.buildSessionFactory();
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

        session.persist(emp);
        session.persist(fte);
        session.persist(cte);

        transaction.commit();;
        session.close();
        sessionFactory.close();
        System.out.println("employee objects saved");


    }
}