package com.project.HospitalManagmentSystem.entity.type;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.HashSet;
import java.util.Set;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
@ToString
public class Departments {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 50)
    private String name;

    @OneToOne
    @JoinColumn(name = "headDoctor_id")
    private Doctor doctor;

    @ManyToMany
    @ToString.Exclude
    private Set<Doctor> doctors=new HashSet<>();
}
