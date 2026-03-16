package com.webdev.models.DTO;

import lombok.Data;

@Data
public class HelloResponse {
    private String message;
    private Integer number = 1;
}
