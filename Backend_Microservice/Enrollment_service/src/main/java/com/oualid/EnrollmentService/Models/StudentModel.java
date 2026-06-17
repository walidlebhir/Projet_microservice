package com.oualid.EnrollmentService.Models;

import lombok.*;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class StudentModel {

    private UUID id ;
    private  String cnie ;
    private  String firstname ;
    private  String lastname ;
    private  String email ;


    private String status ;

}
