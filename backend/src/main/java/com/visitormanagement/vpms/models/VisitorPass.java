package com.visitormanagement.vpms.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Entity
@Table(name = "visitor_passes")
@Getter
@Setter
public class VisitorPass {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String visitorName;
    private String visitorPhone;
    private String purpose;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private EPassStatus status;

    private String uniqueId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "requested_by_id")
    private User requestedBy;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "approved_by_id")
    private User approvedBy;

    private LocalDateTime requestedAt;
    private LocalDateTime approvedAt;
    private LocalDateTime checkInTime;
    private LocalDateTime checkOutTime;
    private LocalDateTime validUntil;
}
