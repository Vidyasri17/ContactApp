package com.example.ContactApp.mapper;

import com.example.ContactApp.dto.ContactRequestDto;
import com.example.ContactApp.dto.ContactResponseDto;
import com.example.ContactApp.entity.Contact;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ContactMapper {

    @Mapping(target = "contactId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "favorite", ignore = true)
    Contact toEntity(ContactRequestDto dto);

    @Mapping(target = "fullName", expression = "java(contact.getFirstName() + \" \" + (contact.getLastName() != null ? contact.getLastName() : \"\"))")
    ContactResponseDto toResponseDto(Contact contact);
}
