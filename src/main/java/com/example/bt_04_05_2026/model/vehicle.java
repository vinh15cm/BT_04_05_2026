package com.example.bt_04_05_2026.model;

public class vehicle {
    private long id;
    private String licensePlate;
    private String driverName;
    private Integer manufacturerYear;
    private String joinDate;
    private String vehicleImage;
    private String categories;
    private boolean isActive;
    public vehicle() {
    }

    public vehicle(boolean isActive, String categories, String vehicleImage, String joinDate, Integer manufacturerYear, String driverName, String licensePlate, long id) {
        this.isActive = isActive;
        this.categories = categories;
        this.vehicleImage = vehicleImage;
        this.joinDate = joinDate;
        this.manufacturerYear = manufacturerYear;
        this.driverName = driverName;
        this.licensePlate = licensePlate;
        this.id = id;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public void setLicensePlate(String licensePlate) {
        this.licensePlate = licensePlate;
    }

    public String getDriverName() {
        return driverName;
    }

    public void setDriverName(String driverName) {
        this.driverName = driverName;
    }

    public Integer getManufacturerYear() {
        return manufacturerYear;
    }

    public void setManufacturerYear(Integer manufacturerYear) {
        this.manufacturerYear = manufacturerYear;
    }

    public String getJoinDate() {
        return joinDate;
    }

    public void setJoinDate(String joinDate) {
        this.joinDate = joinDate;
    }

    public String getVehicleImage() {
        return vehicleImage;
    }

    public void setVehicleImage(String vehicleImage) {
        this.vehicleImage = vehicleImage;
    }

    public String getCategories() {
        return categories;
    }

    public void setCategories(String categories) {
        this.categories = categories;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }
}
