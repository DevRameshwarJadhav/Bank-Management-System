package com.tech.main;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import com.tech.entity.Account;
import com.tech.utility.HibernateUtil;

public class Main {

    Scanner sc = new Scanner(System.in);
    int count = 0;
    public String IFSC = "SBIN0002472";
    public int an = 21712521;
    public String bn = "SBI"; // Bank Name
    public String bankusername = "State@Bank@Of@India?171955";
    public String bankpassword = "SBIbank@2004";

    SessionFactory sf = HibernateUtil.getsf();
    Session session = sf.openSession();

    public void CreatAccount() {
        Account ac = new Account();
        System.out.println("Enter Your Name");
        ac.setName(sc.nextLine());
        System.out.println("Enter Your Address");
        ac.setAdress(sc.nextLine());

        while (true) {
            System.out.println("Enter Your Mobile Number");
            String mo = sc.next();
            if (mo.length() == 10) {
                ac.setMo(mo);
                break;
            } else {
                System.out.println("Enter Valid Mobile Number With 10 Digits...");
            }
        }

        System.out.println("Enter Your Id");
        ac.setId(sc.nextInt());

        System.out.println("Enter Your First Deposit Amount");
        while (true) {
            int i = sc.nextInt();
            if (i >= 500) {
                ac.setMoney(i);
                break;
            } else {
                System.out.println("Please Deposit a minimum of 500");
            }
        }

        ac.setIfsccode(IFSC);
        ac.setAm(ac.getMoney());
        ac.setAccno(an);
        an++;

        session.save(ac);
        session.beginTransaction().commit();

        System.out.println("Congratulations!!! Your Account has been successfully created.");
        System.out.println("Your Account Number: " + bn + ac.getAccno());
    }

    public void showAccountDetail() {
        Session newSession = sf.openSession();
        while (true) {
            System.out.println("Enter Your Id ");
            int id = sc.nextInt();
            Account acc = newSession.get(Account.class, id);
            if (acc != null) {
                System.out.println("\nAccount Holder Id : " + acc.getId());
                System.out.println("Account Holder Name : " + acc.getName());
                System.out.println("Holder Account Number : " + bn + acc.getAccno());
                System.out.println("Account Holder Mobile : " + acc.getMo());
                System.out.println("Account Holder Address : " + acc.getAdress());
                System.out.println("Account Bank IFSC-CODE : " + acc.getIfsccode());
                System.out.println("Account Holder Balance : " + acc.getAm());
                break;
            } else {
                System.out.println("Incorrect Id. Please Try Again...");
            }
        }
        newSession.close();
    }

    public void BalanceEnquery() {
        Session newSession = sf.openSession();
        while (true) {
            System.out.println("Enter Your Id ");
            int id = sc.nextInt();
            Account acc = newSession.get(Account.class, id);
            if (acc != null) {
                System.out.println(acc.getName() + ", Your Account Balance: " + acc.getAm());
                break;
            } else {
                System.out.println("Incorrect Id. Please Try Again...");
            }
        }
        newSession.close();
    }

    public void DepositAmount() {
        Session newSession = sf.openSession();
        while (true) {
            System.out.println("Enter Your Id ");
            int id = sc.nextInt();
            Account acc = newSession.get(Account.class, id);
            if (acc != null) {
                System.out.println("Enter Your Deposit Amount");
                int j = sc.nextInt();
                acc.setAm(acc.getAm() + j);
                newSession.update(acc);
                newSession.beginTransaction().commit();
                System.out.println("Successfully Credited: " + j);
                System.out.println("Your Account Balance: " + acc.getAm());
                break;
            } else {
                System.out.println("Incorrect Id. Please Try Again...");
            }
        }
        newSession.close();
    }

    public void WithdrawalAmount() {
        Session newSession = sf.openSession();
        while (true) {
            System.out.println("Enter Your Id ");
            int id = sc.nextInt();
            Account acc = newSession.get(Account.class, id);
            if (acc != null) {
                System.out.println("Enter Your Withdrawal Amount");
                int j = sc.nextInt();
                if (j <= acc.getAm()) {
                    acc.setAm(acc.getAm() - j);
                    newSession.update(acc);
                    newSession.beginTransaction().commit();
                    System.out.println("Successfully Withdrawn: " + j);
                    System.out.println("Your Account Balance: " + acc.getAm());
                } else {
                    System.out.println("Insufficient Balance.");
                }
                break;
            } else {
                System.out.println("Incorrect Id. Please Try Again...");
            }
        }
        newSession.close();
    }

    public void ForgotAccountnum() {
        Session newSession = sf.openSession();
        while (true) {
            System.out.println("Enter Your Id ");
            int id = sc.nextInt();
            Account acc = newSession.get(Account.class, id);
            if (acc != null) {
                System.out.println("Enter Your First Name");
                String fname = sc.next();
                System.out.println("Enter Your Last Name");
                String lname = sc.next();
                System.out.println("Enter Your Mobile Number");
                String mo = sc.next();
                String fullName = fname + " " + lname;
                if (acc.getName().equalsIgnoreCase(fullName) && acc.getMo().equalsIgnoreCase(mo)) {
                    System.out.println("\n" + acc.getName() + ", Your Account Number Is: " + bn + acc.getAccno());
                } else {
                    System.out.println("Your input information is not valid...");
                }
                break;
            } else {
                System.out.println("Incorrect Id. Please Try Again...");
            }
        }
        newSession.close();
    }

    public void UpdateProfile() {
        Session newSession = sf.openSession();
        while (true) {
            System.out.println("Enter Your Id ");
            int id = sc.nextInt();
            Account acc = newSession.get(Account.class, id);
            if (acc != null) {
                System.out.println("Update Profile:");
                System.out.println("1. Update Name");
                System.out.println("2. Update Mobile");
                System.out.println("3. Update Address");
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        System.out.println("Enter New Name");
                        acc.setName(sc.nextLine());
                        break;
                    case 2:
                        while (true) {
                            System.out.println("Enter New Mobile Number");
                            String mo = sc.next();
                            if (mo.length() == 10) {
                                acc.setMo(mo);
                                break;
                            } else {
                                System.out.println("Enter a valid 10-digit number.");
                            }
                        }
                        break;
                    case 3:
                        System.out.println("Enter New Address");
                        acc.setAdress(sc.nextLine());
                        break;
                    default:
                        System.out.println("Invalid choice.");
                        return;
                }

                newSession.update(acc);
                newSession.beginTransaction().commit();
                System.out.println("Profile updated successfully.");
                break;
            } else {
                System.out.println("Incorrect Id Please try again");
            }
        }
        newSession.close();
    }

    public void DeleteAccount() {
        Session newSession = sf.openSession();
        while (true) {
            System.out.println("Enter Your Id ");
            int id = sc.nextInt();
            Account acc = newSession.get(Account.class, id);
            if (acc != null) {
                newSession.delete(acc);
                newSession.beginTransaction().commit();
                System.out.println("Account deleted with Id " + id + " successfully.");
                break;
            } else {
                System.out.println("Incorrect Id. Please Try Again...");
            }
        }
        newSession.close();
    }

    public void BankAuthorisedCenter() {
        Session newSession = sf.openSession();
        sc.nextLine();
        System.out.println("Enter Bank Username");
        String user = sc.nextLine();
        System.out.println("Enter Bank Password");
        String pass = sc.nextLine();

        if (bankusername.equals(user) && bankpassword.equals(pass)) {
            while (true) {
                System.out.println("1. Get All Account Details");
                System.out.println("2. Get All Account Numbers");
                int choice = sc.nextInt();
                sc.nextLine();

                Query<Account> query = newSession.createQuery("from Account", Account.class);
                List<Account> list = query.list();

                if (choice == 1) {
                    for (Account ac : list) {
                        System.out.println("\nAccount Holder Id : " + ac.getId());
                        System.out.println("Account Holder Name : " + ac.getName());
                        System.out.println("Account Number : " + bn + ac.getAccno());
                        System.out.println("Mobile : " + ac.getMo());
                        System.out.println("Address : " + ac.getAdress());
                        System.out.println("IFSC : " + ac.getIfsccode());
                        System.out.println("Balance : " + ac.getAm());
                        System.out.println("----------------------");
                    }
                } else if (choice == 2) {
                    for (Account ac : list) {
                        System.out.println("Account Number : " + bn + ac.getAccno());
                        System.out.println("----------------------");
                    }
                } else {
                    System.out.println("Invalid choice.");
                }
                break;
            }
        } else {
            System.out.println("Incorrect Username or Password.");
        }

        newSession.close();
    }
}
