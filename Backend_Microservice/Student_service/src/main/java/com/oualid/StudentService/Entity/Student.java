package com.oualid.StudentService.Entity;


import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.annotations.UuidGenerator;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "students")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Student {

    @Id
    @GeneratedValue
    @UuidGenerator
    @Column(name = "id")
    private UUID id ;

    @Column(name = "cnie")
    private String cnie ;

    @Column(name = "firstname")
    private String firstname ;

    @Column(name = "lastname")
    private  String lastname ;

    @Column(name = "email")
    private  String email ;



    @CreationTimestamp
    @Column(name = "created_at")
    private LocalDate CreatedAt ;

    @UpdateTimestamp
    @Column(name = "Updated_at")
    private  LocalDate UpdatedAt ;




}
