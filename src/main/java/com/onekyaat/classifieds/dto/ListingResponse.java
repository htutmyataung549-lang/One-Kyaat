package com.onekyaat.classifieds.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime; // LocalDateTime အတွက် import ပါ

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ListingResponse {
    private Long id;
    private Long userId;
    private Long categoryId;
    private String title;
    private String imageUrl;
    private String description;
    private Double price;
    private String condition;
    private String locationCity;
    private String locationTownship;
    private String status;
    private LocalDateTime createdAt;
}