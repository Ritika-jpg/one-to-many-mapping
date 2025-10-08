package com.tka.test;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.tka.config.Hibernateconfig;
import com.tka.entity.Employee;

public class saveEmployee {

	public static void main(String[] args) {
		SessionFactory factory = Hibernateconfig.getSessionFactory();
		Session session = factory.openSession();
		
		Employee employee=new Employee();
		employee.setName("cc");
		employee.setAge(31);
		
		Transaction tx = session.beginTransaction();
		session.save(employee);
		tx.commit();

	}

}
