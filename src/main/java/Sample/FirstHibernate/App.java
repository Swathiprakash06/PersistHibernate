package Sample.FirstHibernate;

import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App 
{
    public static void main( String[] args )
    {
    	    Scanner scanner = new Scanner(System.in);
        System.out.println("Enter name, marks, email");
        Student s1 = new Student(scanner.next(),scanner.nextInt(),scanner.next());
        //hibernate 7 steps

//       STEP 1:  LOAD THE CONFIGURE FILE
        Configuration configuration = new Configuration();
        configuration.configure("hibernate.cfg.xml");
        
//        STEP 2:  OPEN SESSIONFACTORY
        SessionFactory factory = configuration.buildSessionFactory();

//        STEP 3:  CREATE THE SESSION
        Session session =  factory.openSession();
        
//        STEP 4:  BEGIN TRANSACTION
        Transaction transaction = session.beginTransaction();
        
//        STEP 5:  PERFORM CRUD OPERATION
        session.persist(s1);
        
//        STEP 6:  COMMIT THE TRANSACTION
        transaction.commit();
        
//        STEP 7:  CLOSE SESSION & SESSIONFACTORY
        session.close();
        factory.close();
    }
}
/*Enter name, marks, email
sai
100
sai@jkhk.com
Dec 09, 2025 4:56:48 PM org.hibernate.Version logVersion
INFO: HHH000412: Hibernate ORM core version 5.6.9.Final
Dec 09, 2025 4:56:49 PM org.hibernate.annotations.common.reflection.java.JavaReflectionManager <clinit>
INFO: HCANN000001: Hibernate Commons Annotations {5.1.2.Final}
Dec 09, 2025 4:56:50 PM org.hibernate.engine.jdbc.connections.internal.DriverManagerConnectionProviderImpl configure
WARN: HHH10001002: Using Hibernate built-in connection pool (not for production use!)
Dec 09, 2025 4:56:50 PM org.hibernate.engine.jdbc.connections.internal.DriverManagerConnectionProviderImpl buildCreator
INFO: HHH10001005: using driver [com.mysql.cj.jdbc.Driver] at URL [jdbc:mysql://localhost:3306/hibernatedb]
Dec 09, 2025 4:56:50 PM org.hibernate.engine.jdbc.connections.internal.DriverManagerConnectionProviderImpl buildCreator
INFO: HHH10001001: Connection properties: {password=****, user=root}
Dec 09, 2025 4:56:50 PM org.hibernate.engine.jdbc.connections.internal.DriverManagerConnectionProviderImpl buildCreator
INFO: HHH10001003: Autocommit mode: false
Dec 09, 2025 4:56:50 PM org.hibernate.engine.jdbc.connections.internal.DriverManagerConnectionProviderImpl$PooledConnections <init>
INFO: HHH000115: Hibernate connection pool size: 20 (min=1)
Dec 09, 2025 4:56:51 PM org.hibernate.dialect.Dialect <init>
INFO: HHH000400: Using dialect: org.hibernate.dialect.MySQLDialect
Dec 09, 2025 4:56:52 PM org.hibernate.tuple.PojoInstantiator <init>
INFO: HHH000182: No default (no-argument) constructor for class: Sample.FirstHibernate.Student (class must be instantiated by Interceptor)
Dec 09, 2025 4:56:53 PM org.hibernate.engine.transaction.jta.platform.internal.JtaPlatformInitiator initiateService
INFO: HHH000490: Using JtaPlatform implementation: [org.hibernate.engine.transaction.jta.platform.internal.NoJtaPlatform]
Hibernate: 
    insert 
    into
        student
        (email, marks, name) 
    values
        (?, ?, ?)
Dec 09, 2025 4:56:54 PM org.hibernate.engine.jdbc.connections.internal.DriverManagerConnectionProviderImpl$PoolState stop
INFO: HHH10001008: Cleaning up connection pool [jdbc:mysql://localhost:3306/hibernatedb]
after this...the table value updated as
id name marks   email
1  sai	100	  sai@jkhk.com
			*/
