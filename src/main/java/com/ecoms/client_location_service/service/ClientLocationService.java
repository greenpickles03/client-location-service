package com.ecoms.client_location_service.service;

import com.ecoms.client_location_service.dto.ClientLocationRequest;
import com.ecoms.client_location_service.model.ClientLocation;
import com.ecoms.client_location_service.repository.ClientLocationRepository;
import com.ecoms.client_location_service.service.imp.ClientLocationImp;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Objects;
import java.util.Optional;

@Service
public class ClientLocationService implements ClientLocationImp {

    private final ClientLocationRepository clientLocationRepository;

    public ClientLocationService(ClientLocationRepository clientLocationRepository) {
        this.clientLocationRepository = clientLocationRepository;
    }

    @Override
    public Map<String, Object> saveClientLocation(ClientLocationRequest request) {

        Optional<ClientLocation> clientLocation = clientLocationRepository.findAll()
                .stream()
                .filter(x -> Objects.equals(x.getClientEmail(), request.getClientEmail()))
                .findFirst();

        if (clientLocation.isPresent()){
            return Map.of(
                    "message", "Client location already exists",
                    "details", clientLocation.get(),
                    "status", 400
            );
        }else{
            ClientLocation newClientLocation = new ClientLocation();
            newClientLocation.setClientEmail(request.getClientEmail());
            newClientLocation.setLatitude(request.getLatitude());
            newClientLocation.setLongitude(request.getLongitude());
            newClientLocation.setClientName(request.getClientName());
            clientLocationRepository.save(newClientLocation);
            return Map.of(
                    "message", "Client location saved successfully",
                    "details", newClientLocation,
                    "status", 201
            );
        }
    }

    @Override
    public Map<String, Object> fetchAllClientLocations() {

        return Map.of(
                "message", "Client locations fetched successfully",
                "details", clientLocationRepository.findAll(),
                "status", 200
        );
    }
}
