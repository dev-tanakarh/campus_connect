package com.devtanaka.campus_connect.model.entities;

import java.time.LocalDate;

import com.devtanaka.campus_connect.enums.InquiryStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "inquiries")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Inquiry {
//	Inquiry(id, message, guest_id, room_id, dateSent)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String message;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "guest_id", nullable = false)
    private User guest;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "room_id", nullable = false)
    private Room room;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private InquiryStatus status;

    @Column(nullable = false, name = "inquiry_date")
    private LocalDate inquiryDate;

    @PrePersist
    public void prePersist() {
        this.inquiryDate = LocalDate.now();
        this.status = InquiryStatus.PENDING;
    }

    
}
