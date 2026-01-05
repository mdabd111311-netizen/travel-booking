package com.travel.travel_booking.repository;

import com.travel.travel_booking.model.Listing;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ListingRepository extends JpaRepository<Listing, Long> {
    List<Listing> findByAgentId(Long agentId);

    List<Listing> findByApprovedTrue();
}
