package com.univ;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.univ.bean.DepartManyToOne;
import com.univ.bean.EmpManyToOne;

public class App1 {
public static void main(String[] args)
{
	Configuration cfg =new Configuration();
    cfg.configure();
    SessionFactory sf =cfg.buildSessionFactory();
    Session ses=sf.openSession();
    Transaction ts =ses.beginTransaction();
    
	  DepartManyToOne dep=new DepartManyToOne(1,"J.N.S");
      
      EmpManyToOne emp =new EmpManyToOne(101,"Rajat",dep);
      EmpManyToOne emp1=new EmpManyToOne(102,"Punit",dep);
      EmpManyToOne emp2= new EmpManyToOne(103,"Ashish",dep);
      
      ses.persist(dep);
      ses.persist(emp);
      ses.persist(emp1);
      ses.persist(emp2);
      
      ts.commit();
      ses.close(); 
      sf.close();
}
}
