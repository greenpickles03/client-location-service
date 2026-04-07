package com.ecoms.client_location_service.dto;

public class ClientLocationRequest {

    private String clientName;
    private String clientEmail;
    private double latitude;
    private double longitude;

    public ClientLocationRequest() {
    }

    public ClientLocationRequest(String clientName, String clientEmail, double latitude, double longitude) {
        this.clientName = clientName;
        this.clientEmail = clientEmail;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public String getClientEmail() {
        return clientEmail;
    }

    public void setClientEmail(String clientEmail) {
        this.clientEmail = clientEmail;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }
}
