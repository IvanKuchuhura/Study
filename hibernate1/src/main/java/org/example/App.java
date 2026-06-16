package org.example;

import org.example.model.Item;
import org.example.model.Person;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args ) {
        Configuration cfg = new Configuration().addAnnotatedClass(
                Person.class).addAnnotatedClass(Item.class);

        SessionFactory sessionFactory = cfg.buildSessionFactory();

        try(sessionFactory) {
            Session session = sessionFactory.getCurrentSession();
            session.beginTransaction();

//            Item item = session.find(Item.class, 1);
//            System.out.println("Got an item");
//
//            // EAGER
//
//            System.out.println(item.getOwner());

            Person person = session.find(Person.class, 1);
            System.out.println("Get a person from table");
            System.out.println(person);
            // LAZY
            
            session.getTransaction().commit();
        }
    }
}
