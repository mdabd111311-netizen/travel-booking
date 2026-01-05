package com.travel.travel_booking.service;

import com.travel.travel_booking.model.Listing;
import com.travel.travel_booking.repository.ListingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ListingService {

    @Autowired
    private ListingRepository listingRepository;

    public Listing saveListing(Listing listing) {
        return listingRepository.save(listing);
    }

    public void approveListing(Long id) {
        Optional<Listing> listing = listingRepository.findById(id);
        if (listing.isPresent()) {
            Listing l = listing.get();
            l.setApproved(true);
            listingRepository.save(l);
        }
    }

    public List<Listing> getAllListings() {
        return listingRepository.findAll();
    }

    public List<Listing> getApprovedListings() {
        return listingRepository.findByApprovedTrue();
    }

    public Optional<Listing> getListingById(Long id) {
        return listingRepository.findById(id);
    }
}
