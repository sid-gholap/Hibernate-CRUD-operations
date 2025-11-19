package com.dao;

import java.util.Arrays;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.Entity.Department;
import com.Entity.Student;
import com.mysql.cj.x.protobuf.MysqlxDatatypes.Array;

public class Mainapp {
public static void main(String[] args) {
	Configuration cf = new Configuration().configure("hibernate.cfg.xml");
	SessionFactory sf = cf.buildSessionFactory();
	Session op = sf.openSession();
	Transaction bt = op.beginTransaction();
	Department d= new Department();
	d.setName("computer science");
	
	Student st1 = new Student();
	st1.setName("siddharth");
	st1.setDept(d);
	
	Student st2 = new Student();
	st2.setName("gaurav");
	st2.setDept(d);
	
	d.setStd(Arrays.asList(st1,st2));
	op.persist(d);
	bt.commit();
	op.close();
	sf.close();
	
	System.out.println("✅"+ " Department and Students saved successfully!");
	
			
}
}
