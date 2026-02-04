package com.library.service;

import com.library.model.Contact;

import java.util.ArrayList;
import java.util.List;

public class ContactService {

    private List<Contact> contactList = new ArrayList<>();

    public boolean addContact (String name, String phoneNumber, String email) {
        if (name == null || name.isBlank() || phoneNumber == null || phoneNumber.isBlank() || email == null || email.isBlank()) {
            return false;
        }

        Contact contact = new Contact(name, phoneNumber, email);
        contactList.add(contact);
        return true;
    }

    public List<Contact> getAllContacts() {
        return contactList;
    }

    public List<Contact> searchContact(String name) {

        List<Contact> foundContact = new ArrayList<>();

        for (Contact contact : contactList) {
            if (contact.getName().toLowerCase().contains(name.toLowerCase())) {
                foundContact.add(contact);
            }
        }

        return foundContact;
    }

    public boolean deleteContact (String name) {
        return contactList.removeIf(contact -> contact.getName().equalsIgnoreCase(name.toLowerCase()));
    }
}
