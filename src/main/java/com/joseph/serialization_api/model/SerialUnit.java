package com.joseph.serialization_api.model;

public class SerialUnit {

    private String serialNumber;
    private SerialStatus status;

    public SerialUnit(String serialNumber, SerialStatus status) {
        this.serialNumber = serialNumber;
        this.status = status;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public SerialStatus getStatus() {
        return status;
    }
}
