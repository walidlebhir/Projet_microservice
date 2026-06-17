package com.oualid.CourseServce.Services;

import com.oualid.CourseServce.DTO.CreateCourRequest;
import com.oualid.CourseServce.DTO.UpdateRequestCours;
import com.oualid.CourseServce.Entity.Course;
import com.oualid.CourseServce.Exception.BadRequestException;
import com.oualid.CourseServce.Exception.ResourceNotFoundException;
import com.oualid.CourseServce.Repository.CourseRepository;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.io.NotActiveException;
import java.util.List;
import java.util.UUID;


@Service
public class CourseService {

    private CourseRepository courerepository ;

    public  CourseService(CourseRepository courseRepo ){
        this.courerepository = courseRepo ;
    }

    /**
     *  creation course
     *  modefie cours
     *  delete course
     *  show course
     */

    public Course CreateNewCourse(CreateCourRequest datacourse_create )  {

        try{
            // mapping
            Course cours = Course.builder()
                    .titre(datacourse_create.titre())
                    .description(datacourse_create.description())
                    .credit(datacourse_create.credit())
                    .build();
            this.courerepository.save(cours) ;
            return  cours ;
        }catch (Exception e){
            // dbeug
            System.out.println("Problemme dans le service "+e.getMessage());
            throw new BadRequestException("bad request service") ;
        }

    }

    public Course UpdateCours(UpdateRequestCours dataupdatecourse , UUID id_cours) {
        try{
            Course course_update = this.courerepository.findById(id_cours).orElse(null) ;
            course_update.setTitre(dataupdatecourse.titre());
            course_update.setDescription(dataupdatecourse.description());
            course_update.setCredit(dataupdatecourse.credit());
            this.courerepository.save(course_update) ;
            return  course_update;
        }catch (Exception e){
            // debug
            System.out.println("Problemme dans le service "+e.getMessage());
            throw new ResourceNotFoundException("this cour not existe ") ;


        }
    }

    public Course ShowCourse(UUID id_course ){
        try{
            Course cours = this.courerepository.findById(id_course).orElse(null) ;
            return  cours;

        }catch (Exception e){
            // debug
            System.out.println("Problemme dans le service "+e.getMessage());
            throw new ResourceNotFoundException("this cours dont existe ") ;
        }
    }

    public List<Course> getALlcourse(){
        try{
            List<Course> dataCours = this.courerepository.findAll() ;
            return  dataCours;

        }catch (Exception e){
            // debug
            System.out.println("Problemme dans le service "+e.getMessage());
            throw new ResourceNotFoundException("this cours dont existe ") ;
        }
    }

    public ResponseEntity<String> DeleteCourse(UUID id_cours ){
        try{
            this.courerepository.deleteById(id_cours);
            return  ResponseEntity.status(HttpStatus.CREATED).body("cours is deleted with succes ") ;


        }catch (Exception e){
            // debug
            System.out.println("Problemme dans le service "+e.getMessage());
            throw new ResourceNotFoundException("this cours dont existe ") ;
        }
    }

}
