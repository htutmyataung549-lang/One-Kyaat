package com.onekyaat.classifieds.mapper;

import com.onekyaat.classifieds.dto.ListingResponse;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ListingJavaMapper {

    ListingResponse getListingDtoById(Long id);

    List<ListingResponse> getAllListingDtos();

    int insertListing(ListingResponse listing);
    int updateListing(ListingResponse listing);
    int deleteListing(Long id);

    List<ListingResponse> getListingsWithFilter(@Param("categoryId") Long categoryId,
                                                @Param("locationCity") String locationCity,
                                                @Param("limit") int limit,
                                                @Param("offset") int offset);

}