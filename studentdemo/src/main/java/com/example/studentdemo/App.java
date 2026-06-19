package com.example.studentdemo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {

    public static void main(String[] args) {

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Student.class);

        SessionFactory factory = cfg.buildSessionFactory();

        Session session = factory.openSession();

         session.beginTransaction();
//INSERT
       Student p = new Student(1,"karuna","karuna@gmail.com" ,"cse", 20);
       Student p2 = new Student(2,"karuna1","karuna1@gmail.com" ,"cse1", 2);

       //System.out.println("Data Inserted Successfully");
       Student s=session.get(Student.class,1);
 //READ
System.out.println("name "+s.getName());
Student s2=session.get(Student.class,1);
//UPDATE
s2.setName("kavs");
session.getTransaction().commit();
System.out.println("updated successfully");

//        session.persist(p);
//        session.persist(p2);
//
//        tx.commit();
//
//        session.close();
//        factory.close();

        //System.out.println("Data Inserted Successfully");
    }
}