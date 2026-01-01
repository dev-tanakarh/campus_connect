package com.devtanaka.campus_connect.model.entities;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "rooms")
@Getter
@Setter
public class Room {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "host_id", nullable = false)
    private User host;

    @Column(nullable = false)
    private BigDecimal price;

    @Column(name = "room_capacity", nullable = false)
    private Integer roomCapacity;

    @Column(nullable = false)
    private List<String> amenities;

    @OneToMany(mappedBy = "room", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Image> images;

    @Column(name = "date_posted", nullable = false)
    private LocalDate datePosted;
    
    protected void onCreate() {
        this.datePosted = LocalDate.now();
    }

    protected void onUpdate() {
        this.datePosted = LocalDate.now();
    }

}