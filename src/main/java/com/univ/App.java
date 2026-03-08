package com.univ;

import java.util.HashSet;
import java.util.Set;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.univ.bean.DepartManyToOne;
import com.univ.bean.DepartOneToMany;
import com.univ.bean.EmpManyToOne;
import com.univ.bean.EmpOneToMany;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	Configuration cfg =new Configuration();
        cfg.configure();
        SessionFactory sf =cfg.buildSessionFactory();
        Session ses=sf.openSession();
        Transaction ts =ses.beginTransaction();
        
       
        
       // DepartMent2 dep =new DepartMent2(101,"C.S");
        DepartOneToMany dep =new DepartOneToMany(101,"C.S");
          
        
        
        EmpOneToMany emp1 =new EmpOneToMany(1,"Punit",dep);
        EmpOneToMany emp2 =new EmpOneToMany(2,"Rajat",dep);
        EmpOneToMany emp3 =new EmpOneToMany(3,"Rajat",dep);
        
        Set<EmpOneToMany> set =new HashSet<EmpOneToMany>();
        
        set.add(emp1);
        set.add(emp2);
        set.add(emp3);
        dep.setEmp(set);
        
        
        ses.persist(dep);
        ses.persist(emp1);
        ses.persist(emp2);
        ses.persist(emp3);
        
        
        
        
        
        ts.commit();
        ses.close(); 
        sf.close();
        
    }
}
