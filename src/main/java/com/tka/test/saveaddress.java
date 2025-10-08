package com.tka.test;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.tka.config.Hibernateconfig;
import com.tka.entity.Address;
import com.tka.entity.Employee;

public class saveaddress {

	public static void main(String[] args) {


		SessionFactory factory = Hibernateconfig.getSessionFactory();
		Session session = factory.openSession();
		
		Employee employee=new Employee();
		employee.setEid(2);
		
		Address address=new Address("katraj", "haveli", "pune",employee);
		
		Transaction tx = session.beginTransaction();
		session.save(address);
		tx.commit();

	}

}
