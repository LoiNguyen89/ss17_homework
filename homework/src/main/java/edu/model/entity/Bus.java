package edu.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "bus")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Bus {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "license_plate", nullable = false, unique = true)
    private String licensePlate;

    @Column(name = "capacity", nullable = false)
    private Integer capacity;


    @Column(name = "type_seat", nullable = false)
    private TypeSeat seat;
}

