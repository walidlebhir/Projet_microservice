package com.oualid.EnrollmentService.Services;

import com.oualid.EnrollmentService.ClientRequestApi.StudentRestRequest;
import com.oualid.EnrollmentService.DTO.EnrollementRequest;
import com.oualid.EnrollmentService.Entity.Enrollment;
import com.oualid.EnrollmentService.Exceptions.ResourceNotFoundException;
import com.oualid.EnrollmentService.Exceptions.ServiceDownException;
import com.oualid.EnrollmentService.Models.StudentModel;
import com.oualid.EnrollmentService.Repository.EnrollementRepository;
import org.springframework.cloud.client.loadbalancer.RetryableStatusCodeException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class EnrollementService {

    private EnrollementRepository enrollmenetrepository ;
    private StudentRestRequest studentrestrequest ;

    public EnrollementService(EnrollementRepository enrollementrepo , StudentRestRequest studentrequestrest){
        this.studentrestrequest = studentrequestrest ;
        this.enrollmenetrepository = enrollementrepo ;
    }

    /**
     * student Entrer leur cnie apres verifie dans service student
     * verifie nombre etudiant dans cette curs si les condition verifie il enroller cette student
     */


    public Enrollment CreateNewEnrollement(EnrollementRequest dataEnrole){

        // recuperation de user
        StudentModel student_requestApi = this.studentrestrequest.getStudentByCnie(dataEnrole.cnie());
        if(student_requestApi == null){
            throw new ResourceNotFoundException("user not found ") ;
        }

        if("SERVICE_DOWN".equals(student_requestApi.getStatus())){
            throw new ServiceDownException("service student is down ") ;

        }

        UUID courseId = dataEnrole.id_cours();
        UUID studentId = student_requestApi.getId();

        // Verifier doublon : meme etudiant + meme cours
        if (this.enrollmenetrepository.findByStudentIdAndCourseId(studentId, courseId).isPresent()) {
            throw new RuntimeException("Vous etes deja inscrit a ce cours");
        }

        // Verifier limite : max 3 etudiants par cours
        long countCour = this.enrollmenetrepository.countByCourseId(courseId);
        if(countCour >= 3 ){
            throw  new RuntimeException("Ce cours a atteint le nombre maximum d'etudiants (3)");
        }

        Enrollment NewEnrollment = Enrollment.builder()
                .courseId(courseId)
                .studentId(studentId)
                .build();

        this.enrollmenetrepository.save(NewEnrollment);
        return  NewEnrollment ;

    }

    public List<Enrollment> getEnrollementSTudent(String cne){

        try{
            StudentModel studentRequest = this.studentrestrequest.getStudentByCnie(cne) ;

            if(studentRequest == null){
                throw new ResourceNotFoundException("studnet dont existe ");
            }

            if("SERVICE_DOWN".equals(studentRequest.getStatus())){
                throw new ServiceDownException("service student is down ") ;
            }

            List<Enrollment> erollementdataStudent = this.enrollmenetrepository.findByStudentId(studentRequest.getId());
            // Ajouter student
            for(Enrollment objetEnrollement : erollementdataStudent){
                objetEnrollement.setStudentmodel(studentRequest);
            }

            return  erollementdataStudent ;

        }catch(Exception e){
            // dbeug
            System.out.println("Problemme dans le service ") ;
            throw  new RuntimeException("probleme dans le service ");

        }
    }

    public List<Enrollment> getEnrollmentsByCourse(UUID courseId) {
        List<Enrollment> enrollments = this.enrollmenetrepository.findByCourseId(courseId);
        for (Enrollment enrollment : enrollments) {
            try {
                StudentModel student = this.studentrestrequest.getStudentById(enrollment.getStudentId());
                enrollment.setStudentmodel(student);
            } catch (Exception e) {
                enrollment.setStudentmodel(null);
            }
        }
        return enrollments;
    }

    public long countByCourse(UUID courseId) {
        return this.enrollmenetrepository.countByCourseId(courseId);
    }

    public ResponseEntity<String> deleteEnrollement(
            Long id_enrolmment ){

        try{

            Enrollment enrolement =
                    this.enrollmenetrepository
                            .findById(id_enrolmment)
                            .orElseThrow(() ->
                                    new ResourceNotFoundException(
                                            "Enrollment n'existe pas"));

            LocalDateTime createdAt =
                    enrolement.getCreatedAt();

            // Verifier delai de 24h pour suppression
            if (createdAt != null) {
                LocalDateTime now = LocalDateTime.now();
                Duration duration = Duration.between(createdAt, now);
                if (duration.toHours() >= 24) {
                    return ResponseEntity
                            .status(HttpStatus.BAD_REQUEST)
                            .body("Suppression autorisee seulement dans les 24h suivant l'inscription");
                }
            }

            this.enrollmenetrepository
                    .deleteById(id_enrolmment);

            return ResponseEntity.ok(
                    "Enrollment deleted successfully");

        }catch(Exception e){

            e.printStackTrace();

            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(e.getMessage());
        }
    }



}
