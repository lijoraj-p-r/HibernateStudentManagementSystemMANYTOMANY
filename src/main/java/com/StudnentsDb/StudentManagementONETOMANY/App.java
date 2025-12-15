package com.StudnentsDb.StudentManagementONETOMANY;

import java.util.HashSet;
import java.util.Set;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {
  public static void main(String[] args) {
	 
   //Step 2: Create Clubs
   Club club1 = new Club();
   club1.setClub_name("Science Club");
   
   Club club2 = new Club();
   club1.setClub_name("Arts Club");
   
   //Step 3: Create Student
   Student student = new Student();
   student.setName("Raja varma");
   student.setEmail("ravi@gmail.com");
   
   // Step 4: Link student and clubs
   Set<Club> clubs = new HashSet<>();
   clubs.add(club1);
   clubs.add(club2);
   student.setClubs(clubs);
   //step 1: load hibernate and build a sessionFactory
   SessionFactory sessionFactory =  new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
   // Step 5: Open a Hibernate session and begin a transaction
   Session session = sessionFactory.openSession();
   
   Transaction transaction = session.beginTransaction();

   // Step 6: Save the student (clubs will be saved automatically because of the relationship)
   session.persist(club1);
   session.persist(club2);

   session.persist(student);

   // Step 7: Commit transaction and close resources
   transaction.commit();
   session.close();
   sessionFactory.close();

   System.out.println("Student and their clubs saved successfully!");
  }
}
