package com.oualid.EnrollmentService.ClientRequestApi;


import com.oualid.EnrollmentService.Models.CourseModel;
import com.oualid.EnrollmentService.Models.StudentModel;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.UUID;

@FeignClient(name =  "COURSESERVICE")
public interface CoursRequest {


    @CircuitBreaker(name="coursservice" , fallbackMethod = "fallbackCours")
    @GetMapping("/show/course/{id}")

    public CourseModel getCoursById(@PathVariable UUID id );


    default CourseModel fallbackCours(UUID id , Throwable ex){

        CourseModel course = CourseModel.builder()
                .titre(null)
                .description(null)
                .id(id)
                .credit(0)
                .build();
        return  course ;
    }


}
