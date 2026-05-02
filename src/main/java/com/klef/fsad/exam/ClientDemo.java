package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;
import java.util.Scanner;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Scanner sc = new Scanner(System.in);

        while(true)
        {
            System.out.println("\n===== INVENTORY MENU =====");
            System.out.println("1. Insert Record");
            System.out.println("2. Delete Record");
            System.out.println("3. Exit");
            System.out.print("Enter Choice: ");

            if(!sc.hasNextInt()) {
                System.out.println("❌ Please enter a number!");
                sc.next(); // clear wrong input
                continue;
            }
            int choice = sc.nextInt();

            Session session = sf.openSession();
            Transaction tx = session.beginTransaction();

            if(choice == 1)
            {
                Inventory inv = new Inventory();

                System.out.print("Enter Name: ");
                inv.setName(sc.next());

                System.out.print("Enter Description: ");
                inv.setDescription(sc.next());

                inv.setDate(new Date());

                System.out.print("Enter Status: ");
                inv.setStatus(sc.next());

                session.save(inv);
                tx.commit();

                System.out.println("✅ Record Inserted Successfully!");
            }
            else if(choice == 2)
            {
                System.out.print("Enter ID to delete: ");
                int id = sc.nextInt();

                Inventory inv = session.get(Inventory.class, id);

                if(inv != null)
                {
                    session.delete(inv);
                    tx.commit();
                    System.out.println("✅ Record Deleted Successfully!");
                }
                else
                {
                    System.out.println("❌ Record Not Found!");
                    tx.rollback();
                }
            }
            else if(choice == 3)
            {
                session.close();
                break;
            }
            else
            {
                System.out.println("❌ Invalid Choice!");
                tx.rollback();
            }

            session.close();
        }

        sf.close();
        sc.close();
        System.out.println("Program Ended.");
    }
}