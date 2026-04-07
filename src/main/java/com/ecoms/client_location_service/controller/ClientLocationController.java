package com.ecoms.client_location_service.controller;

import com.ecoms.client_location_service.dto.ClientLocationRequest;
import com.ecoms.client_location_service.service.ClientLocationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/client-location")
public class ClientLocationController {

    private final ClientLocationService clientLocationService;

    public ClientLocationController(ClientLocationService clientLocationService) {
        this.clientLocationService = clientLocationService;
    }


    @PostMapping("/saveClientLocation")
    public ResponseEntity<?> saveClientLocation (@RequestBody ClientLocationRequest clientLocationRequest){
        return ResponseEntity.ok(clientLocationService.saveClientLocation(clientLocationRequest));
    }

    @GetMapping("/fetchAllClientLocations")
    public ResponseEntity<?> fetchAllClientLocations(){
        return ResponseEntity.ok(clientLocationService.fetchAllClientLocations());
    }
}
