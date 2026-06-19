package com.example.employeedemo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.sun.org.apache.bcel.internal.classfile.Utility;

import jakarta.transaction.Transaction;





public class EmployeeDAO {
	private SessionFactory sessionFactory;
	public EmployeeDAO()
	{
		sessionFactory=Utility.getSessionFactory();
	}
	private Session getSession()
	{
		return sessionFactory.openSession();
	}
	public void save(Employee p)
	{
		Session session=getSession();
		org.hibernate.Transaction tx=session.beginTransaction();
		session.persist(p);
		tx.commit();
		session.close();
	}

	
		// TODO Auto-generated method stub
   
	}


