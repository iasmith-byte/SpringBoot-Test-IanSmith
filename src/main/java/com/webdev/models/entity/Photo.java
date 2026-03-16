package com.webdev.models.entity;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "band_photos")
@Data
public class Photo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String description;
    private String category;

    @Column(name = "image_url_src")
    private String urlSrc;

    @Column(name = "image_url_thumbnail")
    private String urlThumb;
}
