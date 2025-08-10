package com.tech.main;

import java.util.Scanner;

public class UserInput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Main m = new Main();

        while (true) {
            System.out.println("\nChoose Your Option:");
            System.out.println("1. Create Account");
            System.out.println("2. Show Account Details");
            System.out.println("3. Balance Enquiry");
            System.out.println("4. Deposit Amount");
            System.out.println("5. Withdrawal Amount");
            System.out.println("6. Forgot Account Number");
            System.out.println("7. Update Profile");
            System.out.println("8. Delete Account");
            System.out.println("9. Bank Authorised Center");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    m.CreatAccount();
                    break;
                case 2:
                    m.showAccountDetail();
                    break;
                case 3:
                    m.BalanceEnquery(); // Consider renaming this to BalanceEnquiry for clarity
                    break;
                case 4:
                    m.DepositAmount(); // Consider renaming this to DepositAmount for accuracy
                    break;
                case 5:
                    m.WithdrawalAmount();
                    break;
                case 6:
                    m.ForgotAccountnum();
                    break;
                case 7:
                    m.UpdateProfile(); // Consider renaming this to UpdateProfile
                    break;
                case 8:
                    m.DeleteAccount(); // Consider renaming this to DeleteAccount
                    break;
                case 9:
                    m.BankAuthorisedCenter();
                    break;
                default:
                    System.out.println("Please Enter a Valid Option");
            }
        }
    }
}
