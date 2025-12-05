package com.example.demo.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class OwnerDTO {
    private Long id;
    @NotBlank(message = "Name cannot be blank")
    private String name;

    @Email(message = "Invalid email")
    private String email;

    public OwnerDTO() {}
    public OwnerDTO(Long id, String name, String email) { this.id = id; this.name = name; this.email = email; }

    // getters
    public Long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
}
