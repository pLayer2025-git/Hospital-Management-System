package com.project.HospitalManagmentSystem.entity.type;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class Doctor {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Long id;
   @Column(nullable = false,length = 50)
   private String name;
   @Column(nullable = false,length = 50)
   private String specialization;
   @Column(nullable = false,unique = true,length = 50)
   private String email;
   @CreationTimestamp
   private LocalDateTime createdAt;

   @OneToMany(mappedBy = "doctor")
   @ToString.Exclude
   private Set<Appointments> appointments=new HashSet<>();//imp since it is one to many else error will come

   @OneToOne(mappedBy = "doctor")
   @ToString.Exclude
   private Departments department;





}
