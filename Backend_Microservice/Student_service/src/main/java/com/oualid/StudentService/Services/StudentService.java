package com.oualid.StudentService.Services;


import com.oualid.StudentService.DTO.CreateStudentRequest;
import com.oualid.StudentService.DTO.UpdateStudentRequest;
import com.oualid.StudentService.Entity.Student;
import com.oualid.StudentService.Exceptions.ResourceNotFoundException;
import com.oualid.StudentService.Exceptions.ServerErreurException;
import com.oualid.StudentService.Repository.StudentRepository;
import org.apache.catalina.LifecycleState;
import org.apache.catalina.User;
import org.springframework.boot.autoconfigure.liquibase.LiquibaseProperties;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.io.NotActiveException;
import java.util.List;
import java.util.UUID;

@Service
public class StudentService {
    // injcetion repository :

    private StudentRepository studentrepo ;
    public StudentService(StudentRepository studentrepository ){
        this.studentrepo = studentrepository ;
    }

    /**
     * Add student
     * update student
     * delete student
     * show student
     * getALL student
     */

    public Student CreateNewStudent(CreateStudentRequest studentdto){
        try{

            Student NewStudent = Student.builder()
                    .cnie(studentdto.cnie())
                    .firstname(studentdto.firstname())
                    .lastname(studentdto.lastname())
                    .email(studentdto.email())
                    .build();
            this.studentrepo.save(NewStudent) ;
            return  NewStudent ;
        }catch(Exception e){
            throw new ServerErreurException("problemme dans le service ") ;

        }
    }

    public Student UpdateStudent(UpdateStudentRequest studentupdateDto , UUID id_student){
        try{
            Student studentUpdate = this.studentrepo.findById(id_student).orElse(null);
            if(studentUpdate == null){
                throw new ResourceNotFoundException("student not found") ;
            }

            studentUpdate.setCnie(studentupdateDto.cnie());
            studentUpdate.setFirstname(studentupdateDto.firstname());
            studentUpdate.setLastname(studentupdateDto.lastname());
            studentUpdate.setEmail(studentupdateDto.email());

            this.studentrepo.save(studentUpdate) ;
            return  studentUpdate ;

        }catch(Exception e ){
            throw  new ServerErreurException("problemme dans le service ");

        }
    }


    public Student showStudent(UUID id_student ){
        try{
            Student student = this.studentrepo.findById(id_student).orElse(null) ;
            if(student == null){
                throw new ResourceNotFoundException("studnet not found ") ;
            }
            return  student ;
        }catch(Exception e){
            throw  new ServerErreurException("Problemme dans le service ") ;
        }
    }

    public List<Student> getALLstudnet(){
        try{
            List<Student> DataStudents = this.studentrepo.findAll() ;
            return  DataStudents ;
        }catch(Exception e){
            throw  new ServerErreurException("Problemme dans le service ") ;
        }
    }

    public ResponseEntity<String> deleteStudentById(UUID id_student ){
        try{
           this.studentrepo.deleteById(id_student);
           ResponseEntity<String> response =  ResponseEntity.status(HttpStatus.CREATED).body("studnet delete with succes ");
           return  response ;
        }catch(Exception e){
            throw  new ServerErreurException("Problemme dans le service ") ;
        }
    }

    public Student SearchStudentByCNIE(String cnie){
        try{
            Student student_search = this.studentrepo.findByCnie(cnie);
            if(student_search == null){
                throw new ResourceNotFoundException("this student dont existe") ;

            }
            return  student_search ;
        }catch(Exception e){
            // debug
            System.out.println("Problemme dans le service "+e.getMessage());
            throw  new ServerErreurException("Problemme dans le service ");

        }
    }


}
