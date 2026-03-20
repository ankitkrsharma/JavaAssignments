package com.model;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Launch {

    public static void main(String[] args) {

        // load hibernate configuration
        Configuration cfg = new Configuration();
        cfg.configure();
        cfg.addAnnotatedClass(Employee.class);

        // create session factory
        SessionFactory sf = cfg.buildSessionFactory();
        

        // Insert a row
        Session s = sf.openSession();
        Transaction t = s.beginTransaction();

        Employee emp = new Employee(1, "Ankit", 50000);
        s.save(emp);

        t.commit();
        s.close();

        // Get a row
        Session s2 = sf.openSession();
        Transaction t2 = s2.beginTransaction();

        Employee e = s2.get(Employee.class, 1); // fetch by id
        System.out.println(e);

        t2.commit();
        s2.close();

        // update salary
        Session s3 = sf.openSession();
        Transaction t3 = s3.beginTransaction();

        Employee e2 = s3.get(Employee.class, 1);
        e2.setSalary(70000);
        s3.update(e2);

        t3.commit();
        s3.close();

        // deleting a tow
        Session s4 = sf.openSession();
        Transaction t4 = s4.beginTransaction();

        Employee e3 = s4.get(Employee.class, 1);
        s4.delete(e3);

        t4.commit();
        s4.close();

        // close session factory
        sf.close();
    }
}