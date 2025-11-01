package com.smartalert.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
public class UserAlertStatus {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private Long alertId;
    private boolean readFlag;
    private boolean snoozed;
    private LocalDateTime snoozedUntil;
}
