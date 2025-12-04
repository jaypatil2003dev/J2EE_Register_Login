package com.project.dao;

public class main {
    public static void main(String[] args) {

        UserDAO dao = new UserDAO();

        System.out.println("\n=== Registering User ===");
        boolean reg = dao.registerUser("jay", "jay123", "jay@gmail.com");

        if (reg) {
            System.out.println("Registration Successful!");
        } else {
            System.out.println("Registration Failed!");
        }

        System.out.println("\n=== Logging In ===");
        boolean login = dao.loginUser("jay", "jay123");

        if (login) {
            System.out.println("Login Successful!");
        } else {
            System.out.println("Login Failed!");
        }

        System.out.println("\nProgram finished.");
    }
}
