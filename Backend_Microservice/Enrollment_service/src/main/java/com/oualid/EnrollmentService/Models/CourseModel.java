package com.oualid.EnrollmentService.Models;

import lombok.*;

import javax.xml.transform.sax.SAXResult;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CourseModel {

    private UUID id ;
    private String titre ;
    private  String description ;
    private  int credit ;

}
