package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
import java.util.Date;

public class ClientDemo {

 public static void main(String[] args) {

  SessionFactory factory = new Configuration().configure().buildSessionFactory();
  Session session = factory.openSession();

  Transaction tx = session.beginTransaction();

  Delivery d = new Delivery(1, "Package1", new Date(), "Delivered");
  session.save(d);

  System.out.println("Record Inserted");

  Query q = session.createQuery("delete from Delivery where id=?1");
  q.setParameter(1, 1);

  int result = q.executeUpdate();
  System.out.println("Deleted rows: " + result);

  tx.commit();

  session.close();
  factory.close();
 }
}
