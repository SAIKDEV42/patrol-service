package com.copmap.patrol_service.web.controller;


import com.copmap.patrol_service.domain.entity.Patrol;
import com.copmap.patrol_service.domain.service.PatrolService;
import com.copmap.patrol_service.web.dto.AssignOfficersRequest;
import com.copmap.patrol_service.web.dto.CreatePatrolRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/patrols")
public class PatrolController {

    private final PatrolService patrolService;


    public PatrolController(PatrolService patrolService) {
        this.patrolService = patrolService;
    }

    @PostMapping
    public ResponseEntity<?> createPatrol(@RequestBody CreatePatrolRequest request) {

        Patrol patrol = patrolService.createPatrol(request.getStationOfficerId(), request.getArea(), request.getScheduledStartTime(), request.getScheduledEndTime());
        return ResponseEntity.ok(patrol);
    }

    @PostMapping("/{id}/assign")
    public ResponseEntity<?> assignOfficers(
            @PathVariable Long id, @RequestBody AssignOfficersRequest request
    ) {
        Patrol patrol = patrolService.assignOfficers(id, request.getPatrolOfficerIds(), request.getStationOfficerId());

        return ResponseEntity.ok(patrol);
    }


}
