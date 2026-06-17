package com.oualid.StudentService.Controllers;

import com.oualid.StudentService.DTO.CreateStudentRequest;
import com.oualid.StudentService.DTO.UpdateStudentRequest;
import com.oualid.StudentService.Entity.Student;
import com.oualid.StudentService.Services.StudentService;
import jdk.dynalink.linker.LinkerServices;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api")
public class StudentRestController {

    private StudentService studentservice ;
    public StudentRestController(StudentService studnetservice ){
        this.studentservice = studnetservice ;
    }


    @PostMapping("/create/student")
    public Student CreateNewStudnet(@RequestBody  CreateStudentRequest dataRequestStudent ){
        return this.studentservice.CreateNewStudent(dataRequestStudent) ;
    }

    @PatchMapping("/update/student/{id}")
    public Student UpdateInfoSTudent(@PathVariable UUID id , @RequestBody UpdateStudentRequest dataupdateStudent ){
        return  this.studentservice.UpdateStudent(dataupdateStudent, id) ;

    }


    @GetMapping("/show/student/{id}")
    public Student ShowStudent(@PathVariable UUID id ){
        return  this.studentservice.showStudent(id) ;
    }

    @GetMapping("/getall/student")
    public List<Student> getALlStudents(){
        return  this.studentservice.getALLstudnet();

    }

    @DeleteMapping("/delet/stdent/{id_student}")
    public ResponseEntity<String> deleteStudent(@PathVariable UUID id_student){
        return  this.studentservice.deleteStudentById(id_student) ;
    }


    // search student by cnie :
    @GetMapping("/get/student/{cnie}")
    public Student SearchSTudentBYCNIE(@PathVariable String cnie){
        return  this.studentservice.SearchStudentByCNIE(cnie);

    }
}
