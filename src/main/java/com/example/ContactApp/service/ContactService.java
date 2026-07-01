package com.example.ContactApp.service;

import com.example.ContactApp.dto.ContactRequestDto;
import com.example.ContactApp.dto.ContactResponseDto;
import java.util.List;

public interface ContactService {

    ContactResponseDto create(ContactRequestDto dto);

    List<ContactResponseDto> getAll();

    ContactResponseDto getById(Long id);

    ContactResponseDto update(Long id, ContactRequestDto dto);

    void delete(Long id);

    List<ContactResponseDto> searchByName(String name);

    List<ContactResponseDto> searchByPhone(String phone);

    List<ContactResponseDto> getFavorites();

    ContactResponseDto markFavorite(Long id);

    ContactResponseDto removeFavorite(Long id);

    List<ContactResponseDto> getByCategory(String category);

    long count();

    List<ContactResponseDto> getRecent();

    ContactResponseDto blockContact(String phoneNumber);

    ContactResponseDto unblockContact(String phoneNumber);
}
