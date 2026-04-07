package com.ecoms.client_location_service.repository;

import com.ecoms.client_location_service.model.ClientLocation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClientLocationRepository extends JpaRepository<ClientLocation, Integer> {
}
