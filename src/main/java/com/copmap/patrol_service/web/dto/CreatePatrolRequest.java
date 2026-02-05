package com.copmap.patrol_service.web.dto;

import java.time.LocalDateTime;

public class CreatePatrolRequest {


    private Long stationOfficerId;
    private String area;
    private LocalDateTime scheduledStartTime;
    private LocalDateTime scheduledEndTime;

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public LocalDateTime getScheduledEndTime() {
        return scheduledEndTime;
    }

    public void setScheduledEndTime(LocalDateTime scheduledEndTime) {
        this.scheduledEndTime = scheduledEndTime;
    }

    public LocalDateTime getScheduledStartTime() {
        return scheduledStartTime;
    }

    public void setScheduledStartTime(LocalDateTime scheduledStartTime) {
        this.scheduledStartTime = scheduledStartTime;
    }

    public Long getStationOfficerId() {
        return stationOfficerId;
    }

    public void setStationOfficerId(Long stationOfficerId) {
        this.stationOfficerId = stationOfficerId;
    }
}
