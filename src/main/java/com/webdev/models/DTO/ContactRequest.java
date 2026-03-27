package com.webdev.models.DTO;

public record ContactRequest (
            String firstName,
            String lastName,
            String email,
            String message
){}

