package com.klef.fsad.exam;

import java.util.Date;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo {

	public static void main(String[] args) {

		SessionFactory sf = new Configuration().configure().buildSessionFactory();
		Session session = sf.openSession();

		Transaction tx = session.beginTransaction();

		// Insert records using persistent objects
		Transport t1 = new Transport(3,"Bus",new Date(),"Active");
		Transport t2 = new Transport(4,"Train",new Date(),"Available");
		session.save(t1);
		session.save(t2);

		tx.commit();

		// HQL Query using named parameter
		Query<Transport> query =
				session.createQuery("from Transport t where t.id >= :id",Transport.class);

		query.setParameter("id",0);

		List<Transport> list = query.list();

		System.out.println("Transport Records");

		for(Transport t:list)
		{
			System.out.println(
					t.getId()+" "+
					t.getName()+" "+
					t.getDate()+" "+
					t.getStatus());
		}

		session.close();
		sf.close();
	}
}