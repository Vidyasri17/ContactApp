package com.example.ContactApp.service;

import com.example.ContactApp.dto.ContactRequestDto;
import com.example.ContactApp.dto.ContactResponseDto;
import com.example.ContactApp.entity.Contact;
import com.example.ContactApp.exception.ContactNotFoundException;
import com.example.ContactApp.mapper.ContactMapper;
import com.example.ContactApp.repository.ContactRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ContactServiceImpl implements ContactService {

    private final ContactRepository repository;
    private final ContactMapper mapper;

    @Override
    public ContactResponseDto create(ContactRequestDto dto) {
        Contact contact = mapper.toEntity(dto);
        contact = repository.save(contact);
        return mapper.toResponseDto(contact);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ContactResponseDto> getAll() {
        return repository.findAll().stream()
                .map(mapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public ContactResponseDto getById(Long id) {
        Contact contact = repository.findById(id)
                .orElseThrow(() -> new ContactNotFoundException("Contact not found with id: " + id));
        return mapper.toResponseDto(contact);
    }

    @Override
    public ContactResponseDto update(Long id, ContactRequestDto dto) {
        Contact contact = repository.findById(id)
                .orElseThrow(() -> new ContactNotFoundException("Contact not found with id: " + id));
        contact.setFirstName(dto.getFirstName());
        contact.setLastName(dto.getLastName());
        contact.setPhoneNumber(dto.getPhoneNumber());
        contact.setEmail(dto.getEmail());
        contact.setAddress(dto.getAddress());
        contact.setCategory(dto.getCategory());
        if (dto.getBirthday() != null) {
            contact.setBirthday(dto.getBirthday());
        }
        contact = repository.save(contact);
        return mapper.toResponseDto(contact);
    }

    @Override
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ContactNotFoundException("Contact not found with id: " + id);
        }
        repository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ContactResponseDto> searchByName(String name) {
        return repository.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(name, name)
                .stream().map(mapper::toResponseDto).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ContactResponseDto> searchByPhone(String phone) {
        return repository.findByPhoneNumberContaining(phone)
                .stream().map(mapper::toResponseDto).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ContactResponseDto> getFavorites() {
        return repository.findByFavoriteTrue()
                .stream().map(mapper::toResponseDto).collect(Collectors.toList());
    }

    @Override
    public ContactResponseDto markFavorite(Long id) {
        Contact contact = repository.findById(id)
                .orElseThrow(() -> new ContactNotFoundException("Contact not found with id: " + id));
        contact.setFavorite(true);
        contact = repository.save(contact);
        return mapper.toResponseDto(contact);
    }

    @Override
    public ContactResponseDto removeFavorite(Long id) {
        Contact contact = repository.findById(id)
                .orElseThrow(() -> new ContactNotFoundException("Contact not found with id: " + id));
        contact.setFavorite(false);
        contact = repository.save(contact);
        return mapper.toResponseDto(contact);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ContactResponseDto> getByCategory(String category) {
        return repository.findByCategory(category)
                .stream().map(mapper::toResponseDto).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public long count() {
        return repository.count();
    }

    @Override
    @Transactional(readOnly = true)
    public List<ContactResponseDto> getRecent() {
        return repository.findTop10ByOrderByCreatedAtDesc()
                .stream().map(mapper::toResponseDto).collect(Collectors.toList());
    }

    @Override
    public ContactResponseDto blockContact(String phoneNumber) {
        Contact contact = repository.findByPhoneNumber(phoneNumber)
                .orElseThrow(() -> new ContactNotFoundException("Contact not found with phone: " + phoneNumber));
        contact.setIsBlocked(true);
        contact = repository.save(contact);
        return mapper.toResponseDto(contact);
    }

    @Override
    public ContactResponseDto unblockContact(String phoneNumber) {
        Contact contact = repository.findByPhoneNumber(phoneNumber)
                .orElseThrow(() -> new ContactNotFoundException("Contact not found with phone: " + phoneNumber));
        contact.setIsBlocked(false);
        contact = repository.save(contact);
        return mapper.toResponseDto(contact);
    }
}
