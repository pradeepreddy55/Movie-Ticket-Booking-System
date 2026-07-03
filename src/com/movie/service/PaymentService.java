package com.movie.service;
import com.movie.data.DataStore;
import com.movie.model.Payment;
import java.util.Scanner;
public class PaymentService {
    Scanner sc = new Scanner(System.in);
    //method
    public void makePayment(int bookingId, double amount) {
        System.out.println("\n========== PAYMENT ==========");
        System.out.println("Total Amount : ₹" + amount);
        System.out.println("1. Card Payment");
        System.out.println("2. UPI Payment");
        System.out.println("3. Wallet Payment");
        System.out.print("Choose Payment Method : ");
        int choice = sc.nextInt();
        sc.nextLine();
        if (choice == 1) {
            System.out.print("Enter Card Number : ");
            String cardNumber = sc.nextLine();
            System.out.println("Card Payment Successful!");
            int paymentId = DataStore.payments.size() + 1;

            Payment payment = new Payment(
                    paymentId,
                    bookingId,
                    "Card",
                    amount,
                    "SUCCESS"
            );

            DataStore.payments.add(payment);
            System.out.println("\n========== PAYMENT RECEIPT ==========");
            System.out.println("Payment Method : Card");
            System.out.println("Amount Paid : ₹" + amount);
            System.out.println("Payment Status : SUCCESS");
            System.out.println("=====================================");
        }
        else if (choice == 2) {
            System.out.print("Enter UPI ID : ");
            String upiId = sc.nextLine();
            System.out.println("UPI Payment Successful!");
            int paymentId = DataStore.payments.size() + 1;

            Payment payment = new Payment(
                    paymentId,
                    bookingId,
                    "UPI",
                    amount,
                    "SUCCESS"
            );

            DataStore.payments.add(payment);
            System.out.println("\n========== PAYMENT RECEIPT ==========");
            System.out.println("Payment Method : UPI");
            System.out.println("Amount Paid : ₹" + amount);
            System.out.println("Payment Status : SUCCESS");
            System.out.println("=====================================");
        }
        else if (choice == 3) {
            System.out.print("Enter Wallet Name : ");
            String wallet = sc.nextLine();
            System.out.println("Wallet Payment Successful!");
            int paymentId = DataStore.payments.size() + 1;

            Payment payment = new Payment(
                    paymentId,
                    bookingId,
                    "Wallet",
                    amount,
                    "SUCCESS"
            );

            DataStore.payments.add(payment);
            System.out.println("\n========== PAYMENT RECEIPT ==========");
            System.out.println("Payment Method : Wallet");
            System.out.println("Amount Paid : ₹" + amount);
            System.out.println("Payment Status : SUCCESS");
            System.out.println("=====================================");
        }else {
            System.out.println("Invalid Payment Method!");
        }



    }

}