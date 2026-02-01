package com.joseph.serializationapi.model;

import java.time.LocalDate;

public class SerialUnit {
    private String gtin;
    private String serialNumber;
    private String lot;
    private LocalDate expiryDate;
    private SerialStatus status;

    public SerialUnit() { } // needed for JSON -> object

    public SerialUnit(String gtin, String serialNumber, String lot, LocalDate expiryDate, SerialStatus status) {
        this.gtin = gtin;
        this.serialNumber = serialNumber;
        this.lot = lot;
        this.expiryDate = expiryDate;
        this.status = status;
    }

    public String getGtin() { return gtin; }
    public void setGtin(String gtin) { this.gtin = gtin; }

    public String getSerialNumber() { return serialNumber; }
    public void setSerialNumber(String serialNumber) { this.serialNumber = serialNumber; }

    public String getLot() { return lot; }
    public void setLot(String lot) { this.lot = lot; }

    public LocalDate getExpiryDate() { return expiryDate; }
    public void setExpiryDate(LocalDate expiryDate) { this.expiryDate = expiryDate; }

    public SerialStatus getStatus() { return status; }
    public void setStatus(SerialStatus status) { this.status = status; }
}
