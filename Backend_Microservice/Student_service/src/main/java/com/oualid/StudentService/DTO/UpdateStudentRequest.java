package com.oualid.StudentService.DTO;

public record UpdateStudentRequest(
        String cnie ,
        String firstname ,
        String lastname ,
        String email
) {
}
