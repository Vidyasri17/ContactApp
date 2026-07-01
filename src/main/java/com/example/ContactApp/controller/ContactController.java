package com.example.ContactApp.controller;

import com.example.ContactApp.dto.ContactRequestDto;
import com.example.ContactApp.dto.ContactResponseDto;
import com.example.ContactApp.service.ContactService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/contacts")
@RequiredArgsConstructor
public class ContactController {

    private final ContactService service;

    @PostMapping
    @Operation(summary = "Create Contact")
    public ResponseEntity<ContactResponseDto> create(@Valid @RequestBody ContactRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(dto));
    }

    @GetMapping
    @Operation(summary = "Get All Contacts")
    public ResponseEntity<List<ContactResponseDto>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{contactId}")
    @Operation(summary = "Get Contact by ID")
    public ResponseEntity<ContactResponseDto> getById(@PathVariable Long contactId) {
        return ResponseEntity.ok(service.getById(contactId));
    }

    @PutMapping("/{contactId}")
    @Operation(summary = "Update Contact")
    public ResponseEntity<ContactResponseDto> update(@PathVariable Long contactId,
                                                     @Valid @RequestBody ContactRequestDto dto) {
        return ResponseEntity.ok(service.update(contactId, dto));
    }

    @DeleteMapping("/{contactId}")
    @Operation(summary = "Delete Contact")
    public ResponseEntity<Void> delete(@PathVariable Long contactId) {
        service.delete(contactId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    @Operation(summary = "Search Contacts")
    public ResponseEntity<List<ContactResponseDto>> search(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String phone) {
        if (name != null) {
            return ResponseEntity.ok(service.searchByName(name));
        } else if (phone != null) {
            return ResponseEntity.ok(service.searchByPhone(phone));
        }
        return ResponseEntity.badRequest().body(List.of());
    }

    @GetMapping("/favorites")
    @Operation(summary = "Get Favorite Contacts")
    public ResponseEntity<List<ContactResponseDto>> getFavorites() {
        return ResponseEntity.ok(service.getFavorites());
    }

    @PatchMapping("/{id}/favorite")
    @Operation(summary = "Mark Contact as Favorite")
    public ResponseEntity<Map<String, String>> markFavorite(@PathVariable Long id) {
        service.markFavorite(id);
        return ResponseEntity.ok(Map.of("message", "Contact marked as favorite"));
    }

    @PatchMapping("/{id}/unfavorite")
    @Operation(summary = "Remove Contact from Favorites")
    public ResponseEntity<Map<String, String>> removeFavorite(@PathVariable Long id) {
        service.removeFavorite(id);
        return ResponseEntity.ok(Map.of("message", "Contact removed from favorites"));
    }

    @GetMapping("/category/{category}")
    @Operation(summary = "Get Contacts by Category")
    public ResponseEntity<List<ContactResponseDto>> getByCategory(@PathVariable String category) {
        return ResponseEntity.ok(service.getByCategory(category));
    }

    @GetMapping("/count")
    @Operation(summary = "Count Contacts")
    public ResponseEntity<Map<String, Long>> count() {
        return ResponseEntity.ok(Map.of("count", service.count()));
    }

    @GetMapping("/recent")
    @Operation(summary = "Get Recent Contacts")
    public ResponseEntity<List<ContactResponseDto>> getRecent() {
        return ResponseEntity.ok(service.getRecent());
    }

    @PatchMapping("/block/{phoneNumber}")
    @Operation(summary = "Block Contact by Phone Number")
    public ResponseEntity<Map<String, String>> blockContact(@PathVariable String phoneNumber) {
        service.blockContact(phoneNumber);
        return ResponseEntity.ok(Map.of("message", "Contact blocked successfully"));
    }

    @PatchMapping("/unblock/{phoneNumber}")
    @Operation(summary = "Unblock Contact by Phone Number")
    public ResponseEntity<Map<String, String>> unblockContact(@PathVariable String phoneNumber) {
        service.unblockContact(phoneNumber);
        return ResponseEntity.ok(Map.of("message", "Contact unblocked successfully"));
    }
}
