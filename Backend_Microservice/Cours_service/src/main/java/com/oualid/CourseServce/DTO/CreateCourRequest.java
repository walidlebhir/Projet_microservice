package com.oualid.CourseServce.DTO;

public record CreateCourRequest(
        String titre ,
        String description ,
        int credit
) {
}
