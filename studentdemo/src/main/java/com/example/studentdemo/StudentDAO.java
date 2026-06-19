package com.example.studentdemo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.sun.org.apache.bcel.internal.classfile.Utility;

import jakarta.transaction.Transaction;





public class StudentDAO {
	private SessionFactory sessionFactory;
	public StudentDAO()
	{
		sessionFactory=Utility.getSessionFactory();
	}
	private Session getSession()
	{
		return sessionFactory.openSession();
	}
	public void save(Student s)
	{
		Session session=getSession();
		org.hibernate.Transaction tx=session.beginTransaction();
		session.persist(s);
		tx.commit();
		session.close();
	}

	
		// TODO Auto-generated method stub
   
	}


