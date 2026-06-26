package com.onekyaat.classifieds.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Listing {
    private Long id;
    private Long userId;
    private Long categoryId;
    private String title;
    private String imageUrl;
    private String description;
    private Double price;
    private String condition; // NEW, USED
    private String locationCity;
    private String locationTownship;
    private String status; // ACTIVE, SOLD
    private LocalDateTime createdAt;
}