package com.example.ContactApp.dto;

import com.example.ContactApp.entity.Category;
import lombok.*;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ContactResponseDto {

    private Long contactId;
    private String fullName;
    private String phoneNumber;
    private String email;
    private Boolean favorite;
    private Category category;
    private LocalDateTime createdAt;
}
