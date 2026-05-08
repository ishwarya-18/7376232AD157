package com.schedular.dto;

import java.util.List;

import com.schedular.model.Vehicle;

public class ScheduleResponse {

    private int totalImpactScore;
    private int totalServiceDuration;
    private List<Vehicle> selectedVehicles;

    public ScheduleResponse(int totalImpactScore,
                            int totalServiceDuration,
                            List<Vehicle> selectedVehicles) {
        this.totalImpactScore = totalImpactScore;
        this.totalServiceDuration = totalServiceDuration;
        this.selectedVehicles = selectedVehicles;
    }

    public int getTotalImpactScore() {
        return totalImpactScore;
    }

    public int getTotalServiceDuration() {
        return totalServiceDuration;
    }

    public List<Vehicle> getSelectedVehicles() {
        return selectedVehicles;
    }
}