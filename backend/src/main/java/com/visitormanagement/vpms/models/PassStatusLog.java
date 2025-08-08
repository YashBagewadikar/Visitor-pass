package com.visitormanagement.vpms.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Entity
@Table(name = "pass_status_logs")
@Getter
@Setter
public class PassStatusLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pass_id", nullable = false)
    private VisitorPass visitorPass;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private EPassStatus previousStatus;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private EPassStatus newStatus;

    private LocalDateTime timestamp;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "changed_by_id")
    private User changedBy;

    @Column(columnDefinition = "TEXT")
    private String notes;
}
