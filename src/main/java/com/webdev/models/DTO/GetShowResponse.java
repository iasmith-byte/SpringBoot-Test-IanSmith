package com.webdev.models.DTO;

import lombok.Data;

@Data
public class GetShowResponse {
    private Long id;
    private String name;
    private String venue;
    private String description;
    private java.time.LocalTime showTime;
    private java.time.LocalDate showDate;
    private String ticketUrl;
    private String tourImgUrl;
    private boolean soldOut;

}
