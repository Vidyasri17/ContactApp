package com.example.ContactApp.dto;

import lombok.*;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ContactResponseDto {

    private Long contactId;
    private String firstName;
    private String lastName;
    private String fullName;
    private String phoneNumber;
    private String email;
    private String address;
    private Boolean favorite;
    private Boolean isBlocked;
    private String category;
    private LocalDateTime birthday;
    private LocalDateTime createdAt;
}
