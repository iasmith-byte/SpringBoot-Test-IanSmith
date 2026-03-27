package com.webdev.models.entity;
import jakarta.persistence.*;
import lombok.Data;


@Entity
@Table(name = "shows")
@Data
public class Show {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String venue;

    @Column(name ="city_state")
    private String cityState;

    private String description;

    @Column(name = "show_time")
    private java.time.LocalTime showTime;

    @Column(name = "show_date")
    private java.time.LocalDate showDate;

    @Column(name = "ticket_url")
    private String ticketUrl;

    @Column(name = "tour_img")
    private String tourImgUrl;

    @Column(name = "is_sold_out")
    private boolean soldOut = false;

}
