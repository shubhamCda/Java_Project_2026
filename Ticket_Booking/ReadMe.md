# Ticket Booking App (IRCTC-like)

## Overview

Build a railway ticket booking application similar to IRCTC with the following features:

### Functional Requirements

1. User Login / Signup
2. Search trains from Source → Destination
3. View available seats

---

## Low-Level Design (LLD)

### 1. Entities

#### User

| Field | Type |
|---------|------|
| name | String |
| hashedPassword | String (encrypted) |
| history | List<Ticket> |
| userId | UUID |

#### Ticket

| Field | Type |
|---------|------|
| ticketId | String |
| userId | String |
| source | String |
| destination | String |
| dateTime | DateTime |

#### Train

| Field | Type |
|---------|------|
| trainId | String |
| trainNo | String |
| arrivalTime | Time |
| departureTime | Time |
| availableSeats | List<Boolean> |

---

### 2. Services

#### Booking Service

##### Methods

```java
loginUser(User user)
signup()
fetchBooking()
cancelBooking()
```

#### Train Service

##### Methods

```java
bookTicket(String source, String destination)
availableSeats()
```

---

## High-Level Flow

1. User signs up or logs in.
2. User searches for trains between source and destination.
3. System fetches matching trains.
4. User checks seat availability.
5. User books a ticket.
6. Ticket is stored in booking history.
7. User can view or cancel bookings.
```