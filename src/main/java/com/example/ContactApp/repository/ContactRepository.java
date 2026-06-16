package com.example.ContactApp.repository;

import com.example.ContactApp.entity.Category;
import com.example.ContactApp.entity.Contact;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ContactRepository extends JpaRepository<Contact, Long> {

    List<Contact> findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(String firstName, String lastName);

    List<Contact> findByPhoneNumberContaining(String phoneNumber);

    List<Contact> findByFavoriteTrue();

    List<Contact> findByCategory(Category category);

    List<Contact> findTop10ByOrderByCreatedAtDesc();
}
