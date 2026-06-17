package com.oualid.EnrollmentService.Entity;


import com.oualid.EnrollmentService.Models.CourseModel;
import com.oualid.EnrollmentService.Models.StudentModel;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "enrollment")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Enrollment {

    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id ;

    @Column(name = "studentid")
    private  UUID studentId ;

    @Transient
    private  StudentModel studentmodel ;

    @Column(name = "courseId")
    private  UUID courseId ;

    @Transient
    private CourseModel cours ;



    @CreationTimestamp
    @Column(name = "createdat")
    private LocalDateTime CreatedAt ;

    @UpdateTimestamp
    @Column(name = "updatedat")
    private  LocalDateTime UpdatedAt ;





}
