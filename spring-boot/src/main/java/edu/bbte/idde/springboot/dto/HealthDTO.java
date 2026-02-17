package edu.bbte.idde.springboot.dto;

import java.time.LocalDateTime;

// Health check DTO 
public class HealthDTO {

    public enum Status {
        UP, DOWN, MAINTENANCE
    }

    private LocalDateTime timestamp;
    private Status status;

    public HealthDTO() {
    }

    public HealthDTO(LocalDateTime timestamp, Status status) {
        this.timestamp = timestamp;
        this.status = status;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }
}
