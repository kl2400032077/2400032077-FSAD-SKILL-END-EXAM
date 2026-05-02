package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        SessionFactory sf = new Configuration().configure().buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        Project p = new Project();
        p.setName("AI Research");
        p.setDescription("Machine Learning Project");
        p.setStartDate(new Date());
        p.setStatus("In Progress");
        p.setBudget(50000);

        session.save(p);
        tx.commit();

        System.out.println("Inserted ID: " + p.getId());

        Project fetched = session.get(Project.class, p.getId());

        if(fetched != null)
        {
            System.out.println("Name: " + fetched.getName());
        }

        session.close();
        sf.close();
    }
}
