package com.ecoms.client_location_service.service.imp;

import com.ecoms.client_location_service.dto.ClientLocationRequest;

import java.util.Map;

public interface ClientLocationImp {

    Map<String, Object> saveClientLocation(ClientLocationRequest request);
    Map<String, Object> fetchAllClientLocations();

}
