package com.oualid.CourseServce.Entity;


import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CollectionIdJavaType;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.annotations.UuidGenerator;

import java.time.LocalDateTime;
import java.util.Locale;
import java.util.UUID;

@Entity
@Table(name = "courses")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Course {

    @Id
    @GeneratedValue
    @UuidGenerator
    @Column(name = "id")
    private UUID id ;

    @Column(name = "titre")
    private String titre ;

    @Column(name = "description")
    private String description ;

    @Column(name = "credit")
    private  int credit ;


    @CreationTimestamp
    @Column(name = "CreatedAt")
    private LocalDateTime CreatedAt ;

    @UpdateTimestamp
    @Column(name = "UpdatedAt")
    private LocalDateTime UpdatedAt ;




}
