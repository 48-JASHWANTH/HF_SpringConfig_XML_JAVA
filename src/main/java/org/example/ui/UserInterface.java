package org.example.ui;

import org.example.dao.PersonDao;
import org.example.dao.PersonDaoImpl;
import org.example.entity.Person;
import org.example.service.PersonService;
import org.example.service.PersonServiceImpl;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.List;
import java.util.Scanner;

@Configuration
@ComponentScan("org.example")
public class UserInterface {
//    @Bean
//    public PersonDao pdao(){
//        return new PersonDaoImpl();
//    }
//
//    @Bean
//    public PersonService ps(PersonDao pDao){
//        return new PersonServiceImpl(pDao);
//    }

    public static void main(String[] args){
        ApplicationContext ctxt = new AnnotationConfigApplicationContext(UserInterface.class);
//        ApplicationContext ctxt = new ClassPathXmlApplicationContext("ApplicationContext.xml");
        PersonService ps = (PersonService)ctxt.getBean(PersonService.class);
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.println("Choose 1)addperson 2)findById 3)deleteById 4)findAll 5)fnameContains 6)SortPersons 7)Exists By Id ? 8)Exit..");
            int n = sc.nextInt();
            switch(n){
                case 1:
                    System.out.print("Enter fname:");
                    String fname = sc.next();
                    System.out.print("Enter lname:");
                    String lname = sc.next();
                    ps.addPerson(new Person(fname,lname));
                    break;
                case 2:
                    System.out.print("Enter id to search:");
                    int id = sc.nextInt();
                    Person per = ps.findById(id);
                    System.out.println(per);
                    break;
                case 3:
                    System.out.print("Enter id to delete:");
                    int id1 = sc.nextInt();
                    ps.deleteById(id1);
                    break;
                case 4:
                    List<Person> plist = ps.findAll();
                    System.out.println(plist);
                    break;
                case 5:
                    System.out.print("Enter a string to search based on fname:");
                    String s = sc.next();
                    List<Person> plist1 = ps.findByFnameContaining(s);
                    System.out.println(plist1);
                    break;
                case 6:
                    List<Person> plist2 = ps.sortPersons();
                    System.out.println(plist2);
                    break;
                case 7:
                    System.out.print("Enter id to search:");
                    int id4 = sc.nextInt();
                    Boolean ans = ps.isExistsById(id4);
                    System.out.println(ans);
                case 8:
                    return;
            }
        }
    }

}
