package com.library;

import com.library.model.Contact;
import com.library.service.ContactService;

import java.util.Scanner;


public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        ContactService contactService = new ContactService();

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

                    System.out.print("Please enter contact name: ");
                    String name = input.nextLine();
                    System.out.print("Please enter contact phone number: ");
                    String phoneNumber = input.nextLine();
                    System.out.print("Please enter contact email: ");
                    String email = input.nextLine();

                    boolean isAdded = contactService.addContact(name,
                            phoneNumber, email);
                    if (isAdded) {
                        System.out.println("Contact Created successfully");
                    } else {
                        System.out.println("Please fill in value for each variable");
                    }
                    break;
                }
                case 2 : {
                    System.out.println("2. View All Contacts\n");

                    if (contactService.getAllContacts().isEmpty()) {
                        System.out.println("The contact list is empty.");
                    }

                    for (Contact contact : contactService.getAllContacts()) {
                        System.out.println(contact);
                    }

                    break;
                }
                case 3 : {
                    System.out.println("3. Search Contact\n");

                    System.out.print("Please enter contact name to search: ");
                    String name = input.nextLine();

                    if (contactService.searchContact(name).isEmpty()) {
                        System.out.println("The contact list is empty.");
                    }

                    for (Contact contact : contactService.searchContact(name)) {
                        System.out.println(contact);
                    }

                    break;
                }
                case 4 : {
                    System.out.println("4. Delete Contact\n");
                    System.out.print("Please enter contact name to delete: ");
                    String name = input.nextLine();


                    if (contactService.deleteContact(name)) {
                        System.out.println("Contact deleted successfully!");
                    } else {
                        System.out.println("Contact not found");
                    }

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
