package com.oualid.EnrollmentService.Controllers;


import com.oualid.EnrollmentService.DTO.EnrollementRequest;
import com.oualid.EnrollmentService.Entity.Enrollment;
import com.oualid.EnrollmentService.Services.EnrollementService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api")
public class EnrollementController {

    private final EnrollementService enrollmentservice ;

    public EnrollementController(
            EnrollementService enrollementservice
    ){
        this.enrollmentservice = enrollementservice ;
    }


    @PostMapping("/create/new/enrollment")
    public Enrollment CreateNewEnrollmenet(@RequestBody  EnrollementRequest datarequest){
        return  this.enrollmentservice.CreateNewEnrollement(datarequest);

    }

    @GetMapping("/serch/enrollement/student/{cne}")
    public List<Enrollment> getEnrollementSTudent(@PathVariable String cne){
        return  this.enrollmentservice.getEnrollementSTudent(cne);
    }

    @GetMapping("/course/{courseId}/enrollments")
    public List<Enrollment> getEnrollmentsByCourse(@PathVariable UUID courseId){
        return this.enrollmentservice.getEnrollmentsByCourse(courseId);
    }

    @GetMapping("/count/course/{courseId}")
    public long countByCourse(@PathVariable UUID courseId){
        return this.enrollmentservice.countByCourse(courseId);
    }

    @DeleteMapping("/delet/enrolement/{id}")
    public ResponseEntity<String> deleteEnrolment(@PathVariable Long id){
        return  this.enrollmentservice.deleteEnrollement(id) ;
    }
}
