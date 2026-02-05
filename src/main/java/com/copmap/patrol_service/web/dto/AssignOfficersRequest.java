package com.copmap.patrol_service.web.dto;

import java.util.List;

public class AssignOfficersRequest {

private Long stationOfficerId;
public List<Long>patrolOfficerIds;

    public List<Long> getPatrolOfficerIds() {
        return patrolOfficerIds;
    }

    public void setPatrolOfficerIds(List<Long> patrolOfficerIds) {
        this.patrolOfficerIds = patrolOfficerIds;
    }

    public Long getStationOfficerId() {
        return stationOfficerId;
    }

    public void setStationOfficerId(Long stationOfficerId) {
        this.stationOfficerId = stationOfficerId;
    }
}
