package com.example.employeedemo;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {

    private static final Employee NULL = null;

	public static void main(String[] args) {

    	Configuration cfg = new Configuration();
    	cfg.configure("hibernate.cfg.xml");
    	cfg.addAnnotatedClass(Employee.class);

    	SessionFactory factory = cfg.buildSessionFactory();
    	Session session = factory.openSession();

    	Transaction tx = session.beginTransaction();
//INSERT
//    	Employee p = new Employee(8,"saisree","saisree@gmail.com" ,"bee", 28);
//     	Employee p2 = new Employee(4,"siri","siri@gmail.com" ,"bee", 23);
//    	session.persist(p);
//     	session.persist(p2);
 //READ
    
     	Employee s=session.get(Employee.class, 4);
//     	System.out.println("Name "+s.getName());
   //update
     	//s.setName("kavs");
//     	session.getTransaction().commit();
     	//System.out.println("updated successfully");
//DELETE
     	if(s!=NULL)
     	{
     		session.remove(s);
     		//System.out.println("removed successfully");
     	}
     	//System.out.println("removed successfully");
     	session.getTransaction().commit();
    	tx.commit();

    	session.close();
    	factory.close(); 

    }
}