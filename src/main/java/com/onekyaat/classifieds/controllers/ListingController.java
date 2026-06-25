package com.onekyaat.classifieds.controllers;

import com.onekyaat.classifieds.dto.ListingResponse;
import com.onekyaat.classifieds.services.ListingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/listings")
@CrossOrigin(origins = "http://localhost:3000")
public class ListingController {

    private final ListingService listingService;

    @GetMapping
    public ResponseEntity<List<ListingResponse>> getAllListing() {
        return ResponseEntity.ok(listingService.getAllListings());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ListingResponse> getListingById(@PathVariable Long id) {
        ListingResponse response = listingService.getListingById(id);
        if (response == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<ListingResponse> createListing(@RequestBody ListingResponse listing) {
        ListingResponse created = listingService.createListing(listing);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateListing(@PathVariable Long id, @RequestBody ListingResponse listing) {
        boolean updated = listingService.updateListing(id, listing);
        if (updated) {
            return ResponseEntity.ok(Map.of("message", "Listing updated successfully!"));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteListing(@PathVariable Long id) {
        boolean deleted = listingService.deleteListing(id);
        if (deleted) {
            return ResponseEntity.ok(Map.of("message", "Listing deleted successfully!"));
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/search")
    public ResponseEntity<List<ListingResponse>> getListingsWithFilter(
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) String city,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        try {
            List<ListingResponse> listings = listingService.getListings(categoryId, city, page, size);
            return ResponseEntity.ok(listings);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).build();
        }
    }
}