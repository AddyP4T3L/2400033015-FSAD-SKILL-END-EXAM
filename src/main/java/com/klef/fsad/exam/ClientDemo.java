package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;


public class ClientDemo {

    public static void main(String[] args) {

        
        SessionFactory sessionFactory = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();

        
        Session session1 = sessionFactory.openSession();
        Transaction tx1 = session1.beginTransaction();

        Course course = new Course();
        course.setName("Full Stack Application Development");
        course.setDescription("A comprehensive course covering frontend and backend web development technologies.");
        course.setDate(new Date()); 
        course.setStatus("Active");
        course.setInstructor("Dr. Prateek Mishra");
        course.setDuration(60);
        course.setCredits(4);

        session1.persist(course);
        tx1.commit();

       
        System.out.println("Record Inserted Successfully!");
        System.out.println("Generated Course ID: " + course.getId());
        

        session1.close();

      
        Session session2 = sessionFactory.openSession();

        int courseId = course.getId();
        Course fetchedCourse = session2.get(Course.class, courseId);

        
        System.out.println("Fetching Course Record with ID: " + courseId);
        

        if (fetchedCourse != null) {
            System.out.println("Course ID        : " + fetchedCourse.getId());
            System.out.println("Course Name      : " + fetchedCourse.getName());
            System.out.println("Description      : " + fetchedCourse.getDescription());
            System.out.println("Date             : " + fetchedCourse.getDate());
            System.out.println("Status           : " + fetchedCourse.getStatus());
            System.out.println("Instructor       : " + fetchedCourse.getInstructor());
            System.out.println("Duration (hrs)   : " + fetchedCourse.getDuration());
            System.out.println("Credits          : " + fetchedCourse.getCredits());
        } else {
            System.out.println("No course found with ID: " + courseId);
        }

        
        

        session2.close();
        sessionFactory.close();
    }
}
