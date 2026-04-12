package org.kp;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.kp.entities.Student;
import org.kp.utils.HibernateUtil;

public class App
{
    public static void main( String[] args )
    {
        Student student = new Student();
        student.setName("Krishna More");
        student.setFatherName("Haridas");
        student.setActive(true);
        student.setAbout("This is practice session");
        student.setPhone("7758070569");
        student.setCollege("Nowrosji wadia college pune");
        SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
      //  System.out.println(sessionFactory);
        //Create as session
        Session session = sessionFactory.openSession();

//        create a Transaction
        Transaction transaction = null;
        try{

             transaction = session.beginTransaction();
      //       session.persist(student);
//            Object student1 = session.find(Student.class, 1l);
//            System.out.println(student1.toString());
//            session.remove(student);
//            session.save() deprecated
//            session.update(); deprecated
//            session.get(Student.class, 1l);
            transaction.commit();
            System.out.println(
                    "Student saved successfully"
            );


        }catch (Exception ex){
            if( transaction != null){
                transaction.rollback();
            }
            ex.printStackTrace();
        }
        finally {
            session.close();
        }

    }


}
