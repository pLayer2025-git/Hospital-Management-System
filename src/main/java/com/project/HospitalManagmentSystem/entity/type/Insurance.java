package com.project.HospitalManagmentSystem.entity.type;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
@Getter
@Setter
public class Insurance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false,unique = true,length = 50)
    private String policyNumber;
    @Column(nullable = false,length = 100)
    private String provider;
    @Column(nullable = false)
    private LocalDate validUntil;
    @CreationTimestamp
    private LocalDateTime createdAt;
     @OneToOne(mappedBy = "insurance")
     @ToString.Exclude//very imp,it forces insurance table to exclude parent id coloumn in its table
     private Patient patient;//inverse side
}
