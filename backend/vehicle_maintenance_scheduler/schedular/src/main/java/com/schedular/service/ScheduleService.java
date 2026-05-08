package com.schedular.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Service;

import com.schedular.dto.ScheduleResponse;
import com.schedular.logging.LogService;
import com.schedular.model.Vehicle;

@Service
public class ScheduleService {

    private final LogService logService;

    public ScheduleService(LogService logService) {
        this.logService = logService;
    }

    public ScheduleResponse generateSchedule() {

        logService.Log(
                "backend",
                "info",
                "service",
                "Vehicle scheduling algorithm started"
        );

        // Sample data for now
        // Later replace this with external API data
        List<Vehicle> vehicles = new ArrayList<>();

        Vehicle v1 = new Vehicle();
        v1.setVehicleId("V001");
        v1.setServiceDuration(3);
        v1.setImpactScore(40);

        Vehicle v2 = new Vehicle();
        v2.setVehicleId("V002");
        v2.setServiceDuration(4);
        v2.setImpactScore(50);

        Vehicle v3 = new Vehicle();
        v3.setVehicleId("V003");
        v3.setServiceDuration(5);
        v3.setImpactScore(70);

        vehicles.add(v1);
        vehicles.add(v2);
        vehicles.add(v3);

        int availableMechanicHours = 8;

        ScheduleResponse response = knapsackSchedule(vehicles, availableMechanicHours);

        logService.Log(
                "backend",
                "success",
                "service",
                "Vehicle scheduling algorithm completed"
        );

        return response;
    }

    private ScheduleResponse knapsackSchedule(List<Vehicle> vehicles, int capacity) {

        int n = vehicles.size();
        int[][] dp = new int[n + 1][capacity + 1];

        for (int i = 1; i <= n; i++) {
            Vehicle vehicle = vehicles.get(i - 1);

            int duration = vehicle.getServiceDuration();
            int impact = vehicle.getImpactScore();

            for (int hour = 0; hour <= capacity; hour++) {
                if (duration <= hour) {
                    dp[i][hour] = Math.max(
                            dp[i - 1][hour],
                            impact + dp[i - 1][hour - duration]
                    );
                } else {
                    dp[i][hour] = dp[i - 1][hour];
                }
            }
        }

        List<Vehicle> selectedVehicles = new ArrayList<>();
        int hour = capacity;
        int totalDuration = 0;

        for (int i = n; i > 0; i--) {
            if (dp[i][hour] != dp[i - 1][hour]) {
                Vehicle selected = vehicles.get(i - 1);
                selectedVehicles.add(selected);
                totalDuration += selected.getServiceDuration();
                hour -= selected.getServiceDuration();
            }
        }

        Collections.reverse(selectedVehicles);

        return new ScheduleResponse(
                dp[n][capacity],
                totalDuration,
                selectedVehicles
        );
    }
}