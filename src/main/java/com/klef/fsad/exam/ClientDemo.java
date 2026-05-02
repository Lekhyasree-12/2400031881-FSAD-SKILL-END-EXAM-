package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.Date;
import java.util.Scanner;

public class ClientDemo {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration().configure().buildSessionFactory();
        Session session = factory.openSession();

        Scanner sc = new Scanner(System.in);
        System.out.println("1. Insert Project");
        System.out.println("2. View Project by ID");
        System.out.print("Enter Choice: ");

        int choice = sc.nextInt();

        session.beginTransaction();
        if (choice == 1) {

            String name = "Lekhya";
            String desc = "New Project is created";
            String status = "Active";

            Project p = new Project(name, desc, new Date(), status);

            session.save(p);

            System.out.println("✅ Project Inserted Successfully!");

            System.out.println("ID of user : " + p.getId());
            System.out.println("Name of user : " + p.getName());
            System.out.println("Description: " + p.getDescription());
            System.out.println("Date of project: " + p.getDate());
            System.out.println("Status of project: " + p.getStatus());
        }
         else if (choice == 2) {

            System.out.print("Enter Project ID: ");
            int id = sc.nextInt();

            Project p = session.get(Project.class, id);

            if (p != null) {
                System.out.println("ID of user : " + p.getId());
                System.out.println("Name of user : " + p.getName());
                System.out.println("Description: " + p.getDescription());
                System.out.println("Date of project: " + p.getDate());
                System.out.println("Status of project: " + p.getStatus());
            } else {
                System.out.println("❌ Project Not Found!");
            }
        } else {
            System.out.println("Invalid Choice!");
        }

        session.getTransaction().commit();

        session.close();
        factory.close();
        sc.close();
    }
}