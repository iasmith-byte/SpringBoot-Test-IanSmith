package com.webdev.models.DTO;

import lombok.Data;

import java.util.List;

@Data
public class GetMerchResponse {
    private Long id;
    private String name;
    private String category;
    private Double price;
    private Integer stock;
    private String url;
}
