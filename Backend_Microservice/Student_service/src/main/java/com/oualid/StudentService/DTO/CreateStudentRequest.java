package com.oualid.StudentService.DTO;

public record CreateStudentRequest(
        String cnie ,
        String firstname ,
        String lastname ,
        String email
) {
}
