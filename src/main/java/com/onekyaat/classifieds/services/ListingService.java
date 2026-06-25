package com.onekyaat.classifieds.services;

import com.onekyaat.classifieds.dto.ListingResponse;
import com.onekyaat.classifieds.mapper.ListingJavaMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ListingService {

    private final ListingJavaMapper listingMapper;

    public List<ListingResponse> getAllListings() {
        return listingMapper.getAllListingDtos();
    }

    public ListingResponse getListingById(Long id) {
        return listingMapper.getListingDtoById(id);
    }

    // ✨ CRUD Services
    public ListingResponse createListing(ListingResponse listing) {
        listingMapper.insertListing(listing);
        return listing;
    }

    public boolean updateListing(Long id, ListingResponse listingDetails) {
        ListingResponse existing = listingMapper.getListingDtoById(id);
        if (existing != null) {
            listingDetails.setId(id);
            return listingMapper.updateListing(listingDetails) > 0;
        }
        return false;
    }

    public boolean deleteListing(Long id) {
        return listingMapper.deleteListing(id) > 0;
    }

    public List<ListingResponse> getListings(Long categoryId, String city, int page, int size){
        int offset = (page - 1) * size;
        return listingMapper.getListingsWithFilter(categoryId, city, size, offset);
    }
}