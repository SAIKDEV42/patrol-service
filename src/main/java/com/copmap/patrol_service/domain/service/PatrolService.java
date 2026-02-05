package com.copmap.patrol_service.domain.service;

import com.copmap.patrol_service.domain.entity.User;
import com.copmap.patrol_service.domain.entity.*;
import com.copmap.patrol_service.domain.repository.PatrolAssignmentRepo;
import com.copmap.patrol_service.domain.repository.PatrolEventRepo;
import com.copmap.patrol_service.domain.repository.PatrolRepo;
import com.copmap.patrol_service.domain.repository.UserRepo;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PatrolService {

    private final UserRepo userRepository;
    private final PatrolAssignmentRepo patrolAssignmentRepository;
    private final PatrolRepo patrolRepository;
    private final PatrolEventRepo patrolEventRepository;

    public PatrolService(UserRepo userRepository, PatrolAssignmentRepo patrolAssignmentRepository, PatrolRepo patrolRepository, PatrolEventRepo patrolEventRepository) {
        this.userRepository = userRepository;
        this.patrolAssignmentRepository = patrolAssignmentRepository;
        this.patrolRepository = patrolRepository;
        this.patrolEventRepository = patrolEventRepository;
    }


    public Patrol createPatrol(
            Long stationOfficerId,
            String area,
            LocalDateTime scheduledStart,
            LocalDateTime scheduledEnd
    ) {


        User stationOfficer = userRepository.findById(stationOfficerId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        if (stationOfficer.getRole() != Role.STATION_OFFICER) {
            throw new IllegalStateException("only station officiers can create patrols");
        }


        Patrol patrol = new Patrol();
        patrol.setArea(area);
        patrol.setScheduledStartTime(scheduledStart);
        patrol.setScheduledEndTime(scheduledEnd);
        patrol.setCreatedAt(LocalDateTime.now());
        patrol.setStatus(PatrolStatus.DRAFT);
        patrol.setCreatedBy(stationOfficer);

        Patrol savedPatrol = patrolRepository.save(patrol);

        PatrolEvent patrolEvent = new PatrolEvent();
        patrolEvent.setPatrol(savedPatrol);
        patrolEvent.setEventType(PatrolEventType.CREATED);
        patrolEvent.setTriggeredBy(stationOfficer);
        patrolEvent.setEventTime(LocalDateTime.now());
        patrolEvent.setNotes("Patrol created");

        patrolEventRepository.save(patrolEvent);

        return savedPatrol;
    }


    public Patrol assignOfficers(
            Long patrolId,
            List<Long> officerIds,
            Long stationOfficerId
    ) {
        User stationOfficer = userRepository.findById(stationOfficerId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        if (stationOfficer.getRole() != Role.STATION_OFFICER) {
            throw new IllegalStateException("only station officers can assign patrols");
        }

        Patrol patrol = patrolRepository.findById(patrolId)
                .orElseThrow(() -> new IllegalArgumentException("PAtrol not found"));


        if (patrol.getStatus() != PatrolStatus.DRAFT) {
            throw new IllegalStateException("Officers can only be assigned to DRAFT patrols");
        }

        for (Long oficierId : officerIds) {

            User patrolOfficer = userRepository.findById(oficierId)
                    .orElseThrow(() -> new IllegalArgumentException("Officer not found"));

            if (patrolOfficer.getRole() != Role.PATROL_OFFICER) {
                throw new IllegalStateException("Only patrol officers can be assigned");
            }
            PatrolAssignment patrolAssignment = new PatrolAssignment();
            patrolAssignment.setPatrol(patrol);
            patrolAssignment.setAssignedAt(LocalDateTime.now());
            patrolAssignment.setOfficer(patrolOfficer);

            patrolAssignmentRepository.save(patrolAssignment);

        }

        patrol.setStatus(PatrolStatus.ASSGIN);
        Patrol updatedPetrol=patrolRepository.save(patrol);

        PatrolEvent event=new PatrolEvent();
        event.setPatrol(updatedPetrol);
        event.setEventType(PatrolEventType.ASSIGNED);
        event.setEventTime(LocalDateTime.now());
        event.setNotes("Officers assigned");

        patrolEventRepository.save(event);

        return updatedPetrol;
    }

}
