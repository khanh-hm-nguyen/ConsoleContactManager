package com.library;

import java.util.Scanner;


public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        boolean isRunning = true;

        while (isRunning) {

            System.out.println("--- CONTACT MANAGER MENU ---\n" +
                    "1. Add Contact\n" +
                    "2. View All Contacts\n" +
                    "3. Search Contact\n" +
                    "4. Delete Contact\n" +
                    "5. Exit\n" +
                    "Enter your choice:");

            int option = input.nextInt();
            input.nextLine();

            switch (option) {
                case 1 : {
                    System.out.println("1. Add Contact\n");
                    break;
                }
                case 2 : {
                    System.out.println("2. View All Contacts\n");
                    break;
                }
                case 3 : {
                    System.out.println("3. Search Contact\n");
                    break;
                }
                case 4 : {
                    System.out.println("4. Delete Contact\n");
                    break;
                }
                case 5 : {
                    System.out.println("5. Exit\n");
                    isRunning = false;
                    break;
                }
                default :{
                    System.out.println("Please enter valid option");
                }
            }

        }

    }
}
