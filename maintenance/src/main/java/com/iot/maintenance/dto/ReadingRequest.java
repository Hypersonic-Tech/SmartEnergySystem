
package com.iot.maintenance.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ReadingRequest {

    @NotBlank(message = "Device ID is required")
    private String deviceId;

    @NotNull(message = "Voltage is required")
    @DecimalMin(value = "0.0", message = "Voltage cannot be negative")
    private Double voltage;

    @NotNull(message = "Current is required")
    @DecimalMin(value = "0.0", message = "Current cannot be negative")
    private Double current;

    @NotNull(message = "Power is required")
    @DecimalMin(value = "0.0", message = "Power cannot be negative")
    private Double power;

    @NotNull(message = "Energy is required")
    @DecimalMin(value = "0.0", message = "Energy cannot be negative")
    private Double energy;

    // Getters and Setters

    public String getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }

    public Double getVoltage() {
        return voltage;
    }

    public void setVoltage(Double voltage) {
        this.voltage = voltage;
    }

    public Double getCurrent() {
        return current;
    }

    public void setCurrent(Double current) {
        this.current = current;
    }

    public Double getPower() {
        return power;
    }

    public void setPower(Double power) {
        this.power = power;
    }

    public Double getEnergy() {
        return energy;
    }

    public void setEnergy(Double energy) {
        this.energy = energy;
    }
}
