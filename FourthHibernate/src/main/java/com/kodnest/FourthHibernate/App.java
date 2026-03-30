package com.kodnest.FourthHibernate;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	
    	// test change
    	Scanner sc = new Scanner(System.in);
        // Hibernate steps
    	
    	
    	SessionFactory factory=new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
    	Session s= factory.openSession();
    	Transaction t=s.beginTransaction();
    	System.out.println("Enter is of the student to update name and email update");
    	int id=sc.nextInt();
    	Student obj=s.get(Student.class, id);
    	if(obj!=null) {
    		System.out.println("Enter new name and new email");
    		String name=sc.next();
    		String email=sc.next();
    		obj.setName(name);
    		obj.setEmail(email);
    		s.merge(obj);
    		System.out.println("UpdatedSuccessfully");
    	}
    	else {
    		System.out.println("Student with id "+id+"not found to update");
    	}
    	t.commit();
    	s.close();
    	factory.close();
    }
}
