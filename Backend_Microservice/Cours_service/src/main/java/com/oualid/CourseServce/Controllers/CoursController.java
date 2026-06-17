package com.oualid.CourseServce.Controllers;


import com.oualid.CourseServce.DTO.CreateCourRequest;
import com.oualid.CourseServce.DTO.UpdateRequestCours;
import com.oualid.CourseServce.Entity.Course;
import com.oualid.CourseServce.Services.CourseService;
import org.apache.catalina.LifecycleState;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api")
public class CoursController {

    private CourseService courservice ;

    public  CoursController(CourseService courservice ){
        this.courservice = courservice ;
    }

    @PostMapping("/create/cours")
    public Course CreteNewCours(@RequestBody  CreateCourRequest datacreateRequest ){
        return  this.courservice.CreateNewCourse(datacreateRequest) ;
    }

    @PatchMapping("/update/cours/{id}")
    public  Course UpdateCourse(@PathVariable UUID id , @RequestBody UpdateRequestCours dataupdate){
        return  this.courservice.UpdateCours(dataupdate , id ) ;

    }

    @GetMapping("/show/course/{id}")
    public  Course ShowCourse(@PathVariable UUID id ){
        return  this.courservice.ShowCourse(id) ;
    }

    @GetMapping("/get/all/cours")
    public List<Course> getAllCours(){
        return  this.courservice.getALlcourse() ;
    }

    @DeleteMapping("/delete/course/{id}")
    public ResponseEntity<String> deleteCours(@PathVariable UUID id ){
        return  this.courservice.DeleteCourse(id) ;
    }


}
