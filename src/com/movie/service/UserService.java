package com.movie.service;
import com.movie.data.DataStore;
import com.movie.model.User;

import java.util.Scanner;

public class UserService {
    Scanner sc = new Scanner(System.in);
    public void registerUser() {
        System.out.println("===== User Registration =====");

        System.out.print("Enter User ID : ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter User Name : ");
        String name = sc.nextLine();

        System.out.print("Enter Email : ");
        String email = sc.nextLine();

        System.out.print("Enter Password : ");
        String password = sc.nextLine();

        System.out.print("Enter Phone Number : ");
        String phone = sc.nextLine();

        User user = new User(id, name, email, password, phone);
        DataStore.users.put(email, user);
        System.out.println("\nUser Registered Successfully!");

    }

    // method 2
    public void loginUser() {
        System.out.println("===== User Login =====");
        System.out.print("Enter Email : ");
        String email = sc.nextLine();
        System.out.print("Enter Password : ");
        String password = sc.nextLine();

        User user = DataStore.users.get(email);
        if (user != null) {
            if (user.getPassword().equals(password)) {
                System.out.println("Login Successful!");
            }
            else {
                System.out.println("Invalid Password!");
            }
        }
        else {
            System.out.println("User Not Found!");
        }

    }


}
