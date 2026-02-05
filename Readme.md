

# CopMap – Backend Screening Task

## Overview

This project is a backend system designed to support **real-world police patrolling operations**.  
The focus is on modeling **actual police workflows** (planning, assignment, authority, and audit)
rather than building generic CRUD APIs.

The system is intentionally scoped to **Patrolling**.  
**Bandobast / Nakabandi** is treated as a related operation but is not implemented due to time and scope constraints.

The goal of this submission is to demonstrate:
- product understanding
- backend architecture clarity
- correct workflow modeling
- clean data and state handling

---

## Problem Understanding

### What is Patrolling?

Patrolling is a **continuous, routine police operation** where officers are assigned to cover
a defined area during a specific time window to ensure:
- visibility
- deterrence
- quick response

Patrolling is planned at the station level and executed by field officers.

---

### How Patrolling Works in the Real World

1. A **Station Officer** plans the patrol (area and timing)
2. Officers are officially assigned
3. Patrol becomes active during the scheduled window
4. Officers perform patrolling on the ground
5. Officers request patrol completion
6. Final closure is approved by the Station Officer

A key principle followed is **chain of command and accountability**:
officers execute, supervisors approve.

---

## Actors & Roles

All users are stored in a single `users` table.  
Roles are modeled as **behavioral roles**, not separate user tables.

### Roles

#### STATION_OFFICER
- Creates patrols
- Assigns officers
- Approves or rejects patrol closure

#### PATROL_OFFICER
- Executes patrols
- Participates in assigned patrols

---

## Patrol Workflow

### Patrol Lifecycle (State Model)

```

DRAFT → ASSIGNED → ACTIVE → PENDING_APPROVAL → COMPLETED

```

- **DRAFT**: Patrol planned but not assigned
- **ASSIGNED**: Officers officially assigned
- **ACTIVE**: Patrol in progress
- **PENDING_APPROVAL**: Completion requested by officer
- **COMPLETED**: Closure approved by Station Officer

---

### Event Model (Audit Trail)

Each meaningful business decision generates an **immutable audit event**:

```

CREATED
ASSIGNED
STARTED
CLOSURE_REQUESTED
APPROVED
REJECTED

````

- **Patrol status** represents the current state
- **Events** represent how the patrol reached that state

---

## Architecture

### High-Level Design

- **Spring Boot** backend
- Clear separation of concerns:
  - Controller layer: HTTP handling only
  - Service layer: business rules and workflow enforcement
  - Repository layer: persistence
- Relational database as the **source of truth**

### Design Principles Followed
- Authority enforced in service layer
- One business operation = one transaction
- Audit events recorded for every state change
- No business logic in controllers

---

## Data Model

### Tables

#### users
- id
- name
- role (PATROL_OFFICER, STATION_OFFICER)

#### patrols
- id
- area
- scheduled_start_time
- scheduled_end_time
- status
- created_by
- created_at
- closed_at
- approved_by

#### patrol_assignments
- id
- patrol_id
- officer_id
- assigned_at  

Each row represents **one assignment fact**  
(an officer assigned to a patrol at a specific time).

#### patrol_events
- id
- patrol_id
- event_type
- triggered_by
- event_time
- notes  

Append-only audit log capturing all business decisions.

---

## API Contracts

### POST /patrols

**Called by:**  
Station Officer

**Preconditions:**  
None

**Request:**
```json
{
  "stationOfficerId": 1,
  "area": "Sector 5",
  "scheduledStartTime": "2024-04-05T10:00:00",
  "scheduledEndTime": "2024-04-05T14:00:00"
}
````

**DB Changes:**

* Insert into `patrols` with status = `DRAFT`

**Event Created:**

* `CREATED`

**Response:**

```json
{
  "id": 1001,
  "status": "DRAFT"
}
```

---

### POST /patrols/{id}/assign

**Called by:**
Station Officer

**Preconditions:**

* Patrol exists
* Patrol status = `DRAFT`

**Request:**

```json
{
  "stationOfficerId": 1,
  "officerIds": [21, 22]
}
```

**DB Changes:**

* Insert rows into `patrol_assignments`
* Update `patrols.status = ASSIGNED`

**Event Created:**

* `ASSIGNED`

**Response:**

```json
{
  "id": 1001,
  "status": "ASSIGNED"
}
```

---

## What I Implemented

* Patrol creation workflow
* Officer assignment workflow
* Patrol state transitions
* Immutable audit trail using patrol events
* Transactional consistency across operations
* Clean, layered backend architecture

---

## What I Skipped (and Why)

* **Authentication / Authorization**
  Assumed a trusted internal police system to keep focus on workflow correctness.

* **Bandobast / Nakabandi workflows**
  Skipped to avoid partial or superficial implementation.

* **Real-time tracking, Redis, WebSockets**
  Outside the scope of the required backend workflow demonstration.

* **Advanced reporting and analytics**
  Not required for core patrol lifecycle modeling.

These were intentionally skipped to maintain **clarity, correctness, and focus**.

---

## Trade-offs

* Chose **clarity over feature count**
* Prioritized **workflow correctness and auditability**
* Implemented one complete workflow end-to-end as required
* Avoided speculative or unfinished features

---

## How to Run

```bash
./mvnw spring-boot:run
```

---

## Final Note

This system is designed to reflect **real police operational workflows**, not just REST endpoints.
The architecture allows future extension without redesigning core concepts.


