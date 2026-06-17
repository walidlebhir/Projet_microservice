package com.oualid.EnrollmentService.ClientRequestApi;


import com.oualid.EnrollmentService.Models.StudentModel;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.UUID;

@FeignClient(name =  "STUDENTSERVICE")
public interface StudentRestRequest {

    @CircuitBreaker(name="studentService" , fallbackMethod = "fallbackStudent")
    @GetMapping("/api/get/student/{cnie}")
    public StudentModel getStudentByCnie(@PathVariable String cnie );

    @CircuitBreaker(name="studentService" , fallbackMethod = "fallbackStudentID")
    @GetMapping("/api/show/student/{id}")
    public StudentModel getStudentById(@PathVariable("id") UUID id );


    // defaultMathode
    default  StudentModel fallbackStudent(String cnie, Throwable ex){
        StudentModel student = new StudentModel() ;
        student.setCnie(cnie);
        student.setStatus("SERVICE_DOWN");
        return  student ;
    }

    default  StudentModel fallbackStudentID(UUID id, Throwable ex){
        StudentModel student = new StudentModel() ;
        student.setCnie(null);
        student.setId(id);
        student.setStatus("SERVICE_DOWN");
        return  student ;
    }


}
