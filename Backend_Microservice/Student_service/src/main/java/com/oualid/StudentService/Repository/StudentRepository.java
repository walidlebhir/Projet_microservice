package com.oualid.StudentService.Repository;

import com.oualid.StudentService.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface StudentRepository extends JpaRepository<Student , UUID> {
    Student findByCnie(String cnie);
}
